package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes13.dex */
public final class b {

    /* renamed from: l */
    public static final a f165731l = new a(null);

    /* renamed from: a */
    public final boolean f165732a;

    /* renamed from: b */
    public final int f165733b;

    /* renamed from: c */
    public final MediaFormat f165734c;

    /* renamed from: d */
    public int f165735d;

    /* renamed from: e */
    public int f165736e;

    /* renamed from: f */
    public final String f165737f;

    /* renamed from: g */
    public final ArrayList f165738g;

    /* renamed from: h */
    public final ArrayList f165739h;

    /* renamed from: i */
    public final String f165740i;

    /* renamed from: j */
    public WritableByteChannel f165741j;

    /* renamed from: k */
    public int f165742k;

    public b(boolean z16, int i16, MediaFormat mediaFormat, int i17, int i18, String localSavePath, ArrayList pendingMediaDts, ArrayList pendingMediaPts, int i19, i iVar) {
        i17 = (i19 & 8) != 0 ? 0 : i17;
        i18 = (i19 & 16) != 0 ? 0 : i18;
        pendingMediaDts = (i19 & 64) != 0 ? new ArrayList() : pendingMediaDts;
        pendingMediaPts = (i19 & 128) != 0 ? new ArrayList() : pendingMediaPts;
        o.g(mediaFormat, "mediaFormat");
        o.g(localSavePath, "localSavePath");
        o.g(pendingMediaDts, "pendingMediaDts");
        o.g(pendingMediaPts, "pendingMediaPts");
        this.f165732a = z16;
        this.f165733b = i16;
        this.f165734c = mediaFormat;
        this.f165735d = i17;
        this.f165736e = i18;
        this.f165737f = localSavePath;
        this.f165738g = pendingMediaDts;
        this.f165739h = pendingMediaPts;
        this.f165740i = "MicroMsg.ParallelMuxTrackInfo";
    }

    public final void a(ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo) throws IOException {
        MediaFormat mediaFormat = this.f165734c;
        o.g(byteBuf, "byteBuf");
        o.g(bufferInfo, "bufferInfo");
        this.f165735d++;
        int iB = fi5.d.b(bufferInfo.presentationTimeUs / 1000.0f);
        if (iB > this.f165736e) {
            this.f165736e = iB;
        }
        WritableByteChannel writableByteChannel = this.f165741j;
        String str = this.f165740i;
        if (writableByteChannel == null) {
            String str2 = this.f165737f;
            this.f165741j = w6.M(z7.a(str2), null, false);
            m2.j(str, "create localSavePath:".concat(str2), null);
        }
        try {
            boolean z16 = byteBuf.remaining() <= 0 || byteBuf.get(byteBuf.position()) != -1;
            boolean z17 = this.f165732a;
            if (!z17 && z16) {
                byte[] aACADTSHeaderData = SightVideoJNI.getAACADTSHeaderData(byteBuf.limit(), bufferInfo.presentationTimeUs, mediaFormat.containsKey("aac-profile") ? mediaFormat.getInteger("aac-profile") : 2, mediaFormat.containsKey("sample-rate") ? mediaFormat.getInteger("sample-rate") : 4, mediaFormat.containsKey("channel-count") ? mediaFormat.getInteger("channel-count") : 1);
                WritableByteChannel writableByteChannel2 = this.f165741j;
                if (writableByteChannel2 != null) {
                    writableByteChannel2.write(ByteBuffer.wrap(aACADTSHeaderData));
                }
            }
            if (z17 && bufferInfo.presentationTimeUs < ((Number) n0.g0(this.f165738g)).longValue()) {
                this.f165742k++;
            }
            WritableByteChannel writableByteChannel3 = this.f165741j;
            if (writableByteChannel3 != null) {
                writableByteChannel3.write(byteBuf);
            }
        } catch (Exception e16) {
            m2.n(str, e16, "", new Object[0]);
        }
        long j16 = bufferInfo.presentationTimeUs;
        ArrayList arrayList = this.f165739h;
        if (j16 != 0 || arrayList.size() <= 0) {
            arrayList.add(Long.valueOf(bufferInfo.presentationTimeUs));
            return;
        }
        m2.e(str, "happen error ,bufferInfo size:" + bufferInfo.size, null);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        return this.f165732a == bVar.f165732a && this.f165733b == bVar.f165733b && o.b(this.f165734c, bVar.f165734c) && this.f165735d == bVar.f165735d && this.f165736e == bVar.f165736e && o.b(this.f165737f, bVar.f165737f) && o.b(this.f165738g, bVar.f165738g) && o.b(this.f165739h, bVar.f165739h);
    }

    public int hashCode() {
        return (((((((((((((Boolean.hashCode(this.f165732a) * 31) + Integer.hashCode(this.f165733b)) * 31) + this.f165734c.hashCode()) * 31) + Integer.hashCode(this.f165735d)) * 31) + Integer.hashCode(this.f165736e)) * 31) + this.f165737f.hashCode()) * 31) + this.f165738g.hashCode()) * 31) + this.f165739h.hashCode();
    }

    public String toString() {
        return "ParallelMuxTrackInfo(isVideoTrack=" + this.f165732a + ", trackId=" + this.f165733b + ", mediaFormat=" + this.f165734c + ", frameCount=" + this.f165735d + ", trackDuration=" + this.f165736e + ", localSavePath=" + this.f165737f + ", pendingMediaDts=" + this.f165738g + ", pendingMediaPts=" + this.f165739h + ')';
    }
}
