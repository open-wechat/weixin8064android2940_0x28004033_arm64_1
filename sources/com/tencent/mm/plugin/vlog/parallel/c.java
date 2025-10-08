package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaCodec;
import android.media.MediaFormat;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.coremedia.CMTime;
import com.tencent.tav.coremedia.CMTimeRange;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.channels.WritableByteChannel;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes13.dex */
public final class c implements IMediaMuxer {

    /* renamed from: a, reason: collision with root package name */
    public final String f165743a;

    /* renamed from: b, reason: collision with root package name */
    public final String f165744b;

    /* renamed from: c, reason: collision with root package name */
    public ExportConfig f165745c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f165746d;

    /* renamed from: e, reason: collision with root package name */
    public volatile boolean f165747e;

    /* renamed from: f, reason: collision with root package name */
    public final ArrayList f165748f;

    /* renamed from: g, reason: collision with root package name */
    public int f165749g;

    /* renamed from: h, reason: collision with root package name */
    public CMTimeRange f165750h;

    /* renamed from: i, reason: collision with root package name */
    public int f165751i;

    /* renamed from: j, reason: collision with root package name */
    public int f165752j;

    /* renamed from: k, reason: collision with root package name */
    public final ArrayList f165753k;

    public c(String path, int i16) {
        o.g(path, "path");
        this.f165743a = path;
        this.f165744b = "MicroMsg.ParallelVideoJniMuxer[" + hashCode() + ']';
        this.f165748f = new ArrayList();
        this.f165749g = -1;
        this.f165753k = new ArrayList();
    }

    public final b a() {
        Object next;
        Iterator it = this.f165748f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (!((b) next).f165732a) {
                break;
            }
        }
        return (b) next;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int addTrack(MediaFormat format) {
        o.g(format, "format");
        m2.j(this.f165744b, "[" + hashCode() + "]add track " + format.getString("mime"), null);
        b bVarA = b.f165731l.a(format, String.valueOf(hashCode()));
        this.f165748f.add(bVarA);
        return bVarA.f165733b;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int audioTrackIndex() {
        b bVarA = a();
        if (bVarA != null) {
            return bVarA.f165733b;
        }
        return -1;
    }

    public final b b() {
        Object next;
        Iterator it = this.f165748f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((b) next).f165732a) {
                break;
            }
        }
        return (b) next;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void clearResource() {
        for (b bVar : this.f165748f) {
            w6.h(bVar.f165737f);
            m2.j(this.f165744b, "clearResource:" + bVar.f165737f, null);
        }
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public ExportConfig getExportConfig() {
        return this.f165745c;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean ignoreHeader() {
        return false;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean isMuxerStarted() {
        return this.f165746d;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void prepareParallelSegmentInfo(int i16, CMTimeRange cMTimeRange, CMTimeRange cMTimeRange2) {
        this.f165749g = i16;
        this.f165750h = cMTimeRange;
        m2.j(this.f165744b, "index:" + i16 + " segmentRange:" + cMTimeRange + " allRange:" + cMTimeRange2, null);
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void release() {
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void setExportConfig(ExportConfig exportConfig) {
        o.g(exportConfig, "exportConfig");
        this.f165745c = exportConfig;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void start() {
        this.f165746d = true;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public boolean stop(boolean z16) throws IOException {
        if (!this.f165747e) {
            m2.j(this.f165744b, "muxer[" + hashCode() + "][" + this.f165749g + "] stop  timeCount:" + this.f165751i + "  dataCount:" + this.f165752j, null);
            Iterator it = this.f165748f.iterator();
            while (it.hasNext()) {
                b bVar = (b) it.next();
                bVar.getClass();
                try {
                    WritableByteChannel writableByteChannel = bVar.f165741j;
                    if (writableByteChannel != null) {
                        writableByteChannel.close();
                    }
                } catch (Exception unused) {
                }
            }
            this.f165747e = true;
            this.f165746d = false;
        }
        return true;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public int videoTrackIndex() {
        b bVarB = b();
        if (bVarB != null) {
            return bVarB.f165733b;
        }
        return -1;
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void writeSampleData(int i16, ByteBuffer byteBuf, MediaCodec.BufferInfo bufferInfo) throws IOException {
        Object next;
        o.g(byteBuf, "byteBuf");
        o.g(bufferInfo, "bufferInfo");
        if (this.f165747e) {
            m2.j(this.f165744b, "writeSampleData error,has finished", null);
            return;
        }
        Iterator it = this.f165748f.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (((b) next).f165733b == i16) {
                    break;
                }
            }
        }
        b bVar = (b) next;
        if (bVar != null) {
            if (bVar.f165732a && bufferInfo.presentationTimeUs == 0) {
                m2.e(this.f165744b, "[" + hashCode() + "]writeSampleData pts track id:" + i16 + "  timeUs:" + bufferInfo.presentationTimeUs, null);
            }
            bVar.a(byteBuf, bufferInfo);
            this.f165752j++;
        }
    }

    @Override // com.tencent.tav.decoder.muxer.IMediaMuxer
    public void writeSampleDataTime(boolean z16, CMTime sampleTime) {
        ArrayList arrayList;
        ArrayList arrayList2;
        ArrayList arrayList3;
        o.g(sampleTime, "sampleTime");
        if (this.f165747e) {
            m2.j(this.f165744b, "writeSampleDataTime error,has finished", null);
            return;
        }
        this.f165751i++;
        if (z16) {
            if (b() == null) {
                this.f165753k.add(Long.valueOf(sampleTime.getTimeUs()));
                return;
            }
            if (!this.f165753k.isEmpty()) {
                m2.j(this.f165744b, "videoTrack cache dts size:" + this.f165753k.size(), null);
                b bVarB = b();
                if (bVarB != null && (arrayList3 = bVarB.f165738g) != null) {
                    arrayList3.addAll(this.f165753k);
                }
                this.f165753k.clear();
            }
            b bVarB2 = b();
            if (bVarB2 == null || (arrayList = bVarB2.f165738g) == null) {
                return;
            }
            if (arrayList.size() <= 2 || sampleTime.getTimeUs() > ((Number) n0.g0(arrayList)).longValue()) {
                arrayList.add(Long.valueOf(sampleTime.getTimeUs()));
            } else {
                long jLongValue = ((Number) n0.g0(arrayList)).longValue();
                long jLongValue2 = ((Number) arrayList.get(1)).longValue();
                Object obj = arrayList.get(2);
                o.f(obj, "get(...)");
                long jLongValue3 = jLongValue + (jLongValue2 - ((Number) obj).longValue());
                m2.e(this.f165744b, "writeSampleDataTime error timeus:" + sampleTime.getTimeUs(), null);
                arrayList.add(Long.valueOf(jLongValue3));
            }
            sampleTime.getTimeUs();
            arrayList.size();
            b bVarB3 = b();
            if (bVarB3 == null || (arrayList2 = bVarB3.f165738g) == null) {
                return;
            }
            arrayList2.size();
        }
    }
}
