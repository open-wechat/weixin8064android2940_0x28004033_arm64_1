package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaFormat;
import android.text.TextUtils;
import com.tencent.mm.mediaplus.ParallelMuxerJni;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import com.tencent.tav.core.ExportConfig;
import com.tencent.tav.decoder.muxer.IMediaMuxer;
import com.tencent.tav.decoder.muxer.MediaMuxerFactory;
import eo.d0;
import fj1.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes13.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public static final h f165760a = new h();

    /* renamed from: b, reason: collision with root package name */
    public static final TAVKitParallelSoftEncodeMuxer$SightVideoJNIMediaMuxerFactory f165761b;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.vlog.parallel.TAVKitParallelSoftEncodeMuxer$SightVideoJNIMediaMuxerFactory] */
    static {
        w0.aa();
        d0.n("mediaplus");
        f165761b = new MediaMuxerFactory.MediaMuxerCreator() { // from class: com.tencent.mm.plugin.vlog.parallel.TAVKitParallelSoftEncodeMuxer$SightVideoJNIMediaMuxerFactory
            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public IMediaMuxer createMediaMuxer(String path, int format) {
                o.g(path, "path");
                return new d(path, format);
            }

            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public int parallelMux(List<? extends IMediaMuxer> muxers) {
                Object next;
                Object next2;
                long j16;
                int i16;
                if (muxers == null) {
                    return -1;
                }
                h hVar = h.f165760a;
                Object[] objArr = null;
                m2.j("MicroMsg.TAVKitParallelSoftEncodeMuxer", "parallelMuxImp size:" + muxers.size(), null);
                ExportConfig exportConfig = ((d) n0.V(muxers)).getExportConfig();
                Iterator<T> it = muxers.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it.next();
                    if (((d) next).getAudioFormat() != null) {
                        break;
                    }
                }
                d dVar = (d) next;
                MediaFormat audioFormat = dVar != null ? dVar.getAudioFormat() : null;
                Iterator<T> it5 = muxers.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it5.next();
                    if (((d) next2).getVideoFormat() != null) {
                        break;
                    }
                }
                d dVar2 = (d) next2;
                MediaFormat videoFormat = dVar2 != null ? dVar2.getVideoFormat() : null;
                int integer = (audioFormat != null && audioFormat.containsKey("channel-count")) ? audioFormat.getInteger("channel-count") : 0;
                int integer2 = (videoFormat != null && videoFormat.containsKey("frame-rate")) ? videoFormat.getInteger("frame-rate") : 0;
                if (integer2 < 1) {
                    integer2 = 30;
                }
                int audioChannelCount = exportConfig != null ? exportConfig.getAudioChannelCount() : 0;
                if (integer < 0) {
                    integer = audioChannelCount;
                }
                ArrayList arrayList = new ArrayList();
                ArrayList arrayList2 = new ArrayList();
                n0.D0(muxers, new g());
                ParallelMuxerJni parallelMuxerJni = new ParallelMuxerJni();
                parallelMuxerJni.e();
                Iterator<T> it6 = muxers.iterator();
                String str = "";
                long videoFrameCount = 0;
                while (it6.hasNext()) {
                    d dVar3 = (d) it6.next();
                    com.tencent.mm.plugin.sight.base.h sightEncode = dVar3.getSightEncode();
                    String muxerTempVideoPath = SightVideoJNI.getMuxerTempVideoPath(sightEncode != null ? sightEncode.f152663a : 0);
                    MediaFormat videoFormat2 = dVar3.getVideoFormat();
                    h hVar2 = h.f165760a;
                    if (videoFormat2 != null && w6.k(muxerTempVideoPath)) {
                        com.tencent.mm.plugin.sight.base.h sightEncode2 = dVar3.getSightEncode();
                        int i17 = sightEncode2 != null ? sightEncode2.f152663a : -1;
                        arrayList2.add(Integer.valueOf(i17));
                        o.d(muxerTempVideoPath);
                        arrayList.add(muxerTempVideoPath);
                        videoFrameCount += dVar3.getVideoFrameCount();
                        long[] softEncodeDtsArray = SightVideoJNI.getSoftEncodeDtsArray(i17);
                        o.f(softEncodeDtsArray, "getSoftEncodeDtsArray(...)");
                        float f16 = integer2;
                        parallelMuxerJni.b(softEncodeDtsArray, f16);
                        long[] softEncodePtsArray = SightVideoJNI.getSoftEncodePtsArray(i17);
                        o.f(softEncodePtsArray, "getSoftEncodePtsArray(...)");
                        parallelMuxerJni.d(softEncodePtsArray, dVar3.getVideoFrameCount(), f16);
                    } else if (dVar3.getVideoFormat() != null && !w6.k(muxerTempVideoPath)) {
                        m2.e("MicroMsg.TAVKitParallelSoftEncodeMuxer", "mux error,empty video file index:" + dVar3.getIndex() + " path:" + muxerTempVideoPath, objArr);
                        hVar2.a(parallelMuxerJni, muxers);
                        return -2;
                    }
                    b bVar = dVar3.f165757d;
                    if (bVar != null) {
                        String str2 = bVar.f165737f;
                        i16 = integer;
                        long jL = w6.l(str2);
                        j16 = videoFrameCount;
                        m2.j("MicroMsg.TAVKitParallelSoftEncodeMuxer", "muxer[" + dVar3.getIndex() + "] write audio,path:" + str2 + " size:" + jL, null);
                        if (jL <= 0) {
                            m2.e("MicroMsg.TAVKitParallelSoftEncodeMuxer", "mux error,empty audio file.index:" + dVar3.getIndex(), null);
                            hVar2.a(parallelMuxerJni, muxers);
                            return -3;
                        }
                        parallelMuxerJni.a(n0.R0(bVar.f165739h));
                        str = str2;
                    } else {
                        j16 = videoFrameCount;
                        i16 = integer;
                    }
                    integer = i16;
                    videoFrameCount = j16;
                    objArr = null;
                }
                int i18 = integer;
                boolean z16 = i18 <= 0 || TextUtils.isEmpty(str);
                m2.j("MicroMsg.TAVKitParallelSoftEncodeMuxer", "parallelMuxImp before start,videoFrameCount:" + videoFrameCount + " audioChannelCount " + i18 + " mute:" + z16, null);
                int iF = parallelMuxerJni.f((String[]) arrayList.toArray(new String[0]), str, ((d) n0.V(muxers)).f165754a, videoFrameCount, (float) integer2, z16);
                hVar.a(parallelMuxerJni, muxers);
                Iterator it7 = arrayList.iterator();
                while (it7.hasNext()) {
                    String str3 = (String) it7.next();
                    if (w6.k(str3)) {
                        w6.h(str3);
                    }
                }
                if (w6.k(str)) {
                    w6.h(str);
                }
                m2.j("MicroMsg.TAVKitParallelSoftEncodeMuxer", "stop ret:" + iF, null);
                return iF;
            }
        };
    }

    public final void a(ParallelMuxerJni parallelMuxerJni, List list) {
        parallelMuxerJni.g();
        Iterator it = list.iterator();
        while (it.hasNext()) {
            d dVar = (d) it.next();
            dVar.release();
            dVar.clearResource();
        }
    }
}
