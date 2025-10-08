package com.tencent.mm.plugin.vlog.parallel;

import android.media.MediaFormat;
import android.text.TextUtils;
import com.tencent.mm.mediaplus.ParallelMuxerJni;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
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
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f165758a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final TAVKitParallelHardwareMuxer$SightVideoJNIMediaMuxerFactory f165759b;

    /* JADX WARN: Type inference failed for: r0v2, types: [com.tencent.mm.plugin.vlog.parallel.TAVKitParallelHardwareMuxer$SightVideoJNIMediaMuxerFactory] */
    static {
        w0.aa();
        d0.n("mediaplus");
        f165759b = new MediaMuxerFactory.MediaMuxerCreator() { // from class: com.tencent.mm.plugin.vlog.parallel.TAVKitParallelHardwareMuxer$SightVideoJNIMediaMuxerFactory
            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public IMediaMuxer createMediaMuxer(String path, int format) {
                o.g(path, "path");
                return new c(path, format);
            }

            @Override // com.tencent.tav.decoder.muxer.MediaMuxerFactory.MediaMuxerCreator
            public int parallelMux(List<? extends IMediaMuxer> muxers) {
                Object next;
                Object next2;
                Object next3;
                Object next4;
                int i16;
                boolean z16;
                int i17;
                float f16;
                int i18;
                Iterator it;
                b bVarB;
                if (muxers == null || !(n0.V(muxers) instanceof c)) {
                    return -1;
                }
                f fVar = f.f165758a;
                m2.j("MicroMsg.TAVKitParallelMuxer", "parallelMuxImp size:" + muxers.size(), null);
                Iterator<T> it5 = muxers.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    }
                    next = it5.next();
                    if (((c) next).b() != null) {
                        break;
                    }
                }
                c cVar = (c) next;
                ExportConfig exportConfig = cVar != null ? cVar.f165745c : null;
                Iterator<T> it6 = muxers.iterator();
                while (true) {
                    if (!it6.hasNext()) {
                        next2 = null;
                        break;
                    }
                    next2 = it6.next();
                    b bVarA = ((c) next2).a();
                    if ((bVarA != null ? bVarA.f165734c : null) != null) {
                        break;
                    }
                }
                c cVar2 = (c) next2;
                b bVarA2 = cVar2 != null ? cVar2.a() : null;
                Iterator<T> it7 = muxers.iterator();
                while (true) {
                    if (!it7.hasNext()) {
                        next3 = null;
                        break;
                    }
                    next3 = it7.next();
                    b bVarB2 = ((c) next3).b();
                    if ((bVarB2 != null ? bVarB2.f165734c : null) != null) {
                        break;
                    }
                }
                c cVar3 = (c) next3;
                b bVarB3 = cVar3 != null ? cVar3.b() : null;
                MediaFormat mediaFormat = bVarA2 != null ? bVarA2.f165734c : null;
                MediaFormat mediaFormat2 = bVarB3 != null ? bVarB3.f165734c : null;
                int iA = fVar.a(mediaFormat, "sample-rate", 0);
                int iA2 = fVar.a(mediaFormat, "channel-count", 0);
                int iA3 = fVar.a(mediaFormat2, "frame-rate", 0);
                int iA4 = fVar.a(mediaFormat2, FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, 0);
                float fA = fVar.a(mediaFormat2, "frame-rate", 0);
                float f17 = bVarB3 != null ? (bVarB3.f165735d * 1000.0f) / bVarB3.f165736e : 30.0f;
                m2.j("MicroMsg.TAVKitParallelMuxer", "audioSampleRate:" + iA + " \naudioChannelCount:" + iA2 + " \nmediaFormatFps:" + iA3 + " \nvideoBitrate:" + iA4 + "\nduration:$0\ncountFps:" + f17 + "\nconfigToSoftEncode:", null);
                StringBuilder sb6 = new StringBuilder("exportConfig: \naudioSampleRate:");
                sb6.append(exportConfig != null ? Integer.valueOf(exportConfig.getAudioSampleRateHz()) : null);
                sb6.append("\naudioChannelCount:");
                sb6.append(exportConfig != null ? Integer.valueOf(exportConfig.getAudioChannelCount()) : null);
                sb6.append("\nvideoBitrate:");
                sb6.append(exportConfig != null ? Integer.valueOf(exportConfig.getVideoBitRate()) : null);
                m2.j("MicroMsg.TAVKitParallelMuxer", sb6.toString(), null);
                if (iA <= 0 && exportConfig != null) {
                    exportConfig.getAudioSampleRateHz();
                }
                if (iA2 <= 0) {
                    iA2 = exportConfig != null ? exportConfig.getAudioChannelCount() : 0;
                }
                ArrayList arrayList = new ArrayList();
                n0.D0(muxers, new e());
                if (fA < 1.0f) {
                    fA = f17;
                }
                Iterator<T> it8 = muxers.iterator();
                while (true) {
                    if (!it8.hasNext()) {
                        next4 = null;
                        break;
                    }
                    next4 = it8.next();
                    if (((c) next4).b() != null) {
                        break;
                    }
                }
                c cVar4 = (c) next4;
                r4.G().C("device_make_b_frame", (cVar4 == null || (bVarB = cVar4.b()) == null || bVarB.f165742k <= 30) ? false : true);
                ParallelMuxerJni parallelMuxerJni = new ParallelMuxerJni();
                parallelMuxerJni.e();
                Iterator it9 = muxers.iterator();
                String str = "";
                long j16 = 0;
                while (it9.hasNext()) {
                    c cVar5 = (c) it9.next();
                    b bVarB4 = cVar5.b();
                    if (bVarB4 != null) {
                        String str2 = bVarB4.f165737f;
                        i18 = iA2;
                        long jL = w6.l(str2);
                        StringBuilder sb7 = new StringBuilder("muxer[");
                        it = it9;
                        sb7.append(cVar5.f165749g);
                        sb7.append("] write video,path:");
                        sb7.append(str2);
                        sb7.append(" size:");
                        sb7.append(jL);
                        m2.j("MicroMsg.TAVKitParallelMuxer", sb7.toString(), null);
                        if (jL <= 0) {
                            m2.e("MicroMsg.TAVKitParallelMuxer", "mux error,empty video file.index:" + cVar5.f165749g + " info:" + cVar5.f165750h, null);
                            i16 = 0;
                            i17 = 0;
                            break;
                        }
                        long[] jArrR0 = n0.R0(bVarB4.f165739h);
                        ArrayList arrayList2 = bVarB4.f165738g;
                        long[] jArrR02 = n0.R0(arrayList2);
                        parallelMuxerJni.c(jArrR0, fA);
                        parallelMuxerJni.b(jArrR02, fA);
                        arrayList.add(str2);
                        long j17 = bVarB4.f165735d + j16;
                        StringBuilder sb8 = new StringBuilder("muxer[");
                        f16 = fA;
                        sb8.append(cVar5.hashCode());
                        sb8.append("] size:");
                        sb8.append(arrayList2.size());
                        sb8.append(" pts-size:");
                        sb8.append(jArrR0.length);
                        sb8.append(" dts-size:");
                        sb8.append(jArrR02.length);
                        sb8.append(" frame-size:");
                        sb8.append(bVarB4.f165735d);
                        sb8.append(" total:");
                        sb8.append(j17);
                        m2.j("MicroMsg.TAVKitParallelMuxer", sb8.toString(), null);
                        j16 = j17;
                    } else {
                        f16 = fA;
                        i18 = iA2;
                        it = it9;
                    }
                    b bVarA3 = cVar5.a();
                    if (bVarA3 != null) {
                        String str3 = bVarA3.f165737f;
                        long jL2 = w6.l(str3);
                        m2.j("MicroMsg.TAVKitParallelMuxer", "muxer[" + cVar5.f165749g + "] write audio,path:" + str3 + " size:" + jL2, null);
                        if (jL2 <= 0) {
                            m2.e("MicroMsg.TAVKitParallelMuxer", "mux error,empty audio file.index:" + cVar5.f165749g + " info:" + cVar5.f165750h, null);
                            i16 = 0;
                            i17 = 0;
                            break;
                        }
                        parallelMuxerJni.a(n0.R0(bVarA3.f165739h));
                        str = str3;
                    }
                    iA2 = i18;
                    it9 = it;
                    fA = f16;
                }
                float f18 = fA;
                if (iA2 <= 0 || TextUtils.isEmpty(str)) {
                    i16 = 0;
                    z16 = true;
                } else {
                    i16 = 0;
                    z16 = false;
                }
                int iF = parallelMuxerJni.f((String[]) arrayList.toArray(new String[i16]), str, ((c) n0.V(muxers)).f165743a, j16, f18, z16);
                parallelMuxerJni.g();
                Iterator it10 = arrayList.iterator();
                while (it10.hasNext()) {
                    String str4 = (String) it10.next();
                    if (w6.k(str4)) {
                        w6.h(str4);
                    }
                }
                if (w6.k(str)) {
                    w6.h(str);
                }
                m2.j("MicroMsg.TAVKitParallelMuxer", "stop ret:" + iF, null);
                i17 = iF == 0 ? 1 : i16;
                if (i17 != 0) {
                    return i16;
                }
                return -1;
            }
        };
    }

    public final int a(MediaFormat mediaFormat, String str, int i16) {
        return (mediaFormat != null && mediaFormat.containsKey(str)) ? mediaFormat.getInteger(str) : i16;
    }
}
