package co0;

import bg.p;
import bv4.n0;
import com.tencent.maas.moviecomposing.Timeline;
import com.tencent.maas.moviecomposing.VocalAdjustmentParams;
import com.tencent.maas.moviecomposing.VocalEnhancementProcessor;
import com.tencent.maas.moviecomposing.segments.ClipSegment;
import com.tencent.maas.moviecomposing.segments.NarrationSegment;
import com.tencent.maas.moviecomposing.segments.Segment;
import com.tencent.mm.mj_publisher.finder.movie_composing.audio.services.AudioChannels3aConfig;
import com.tencent.mm.mj_publisher.finder.movie_composing.audio.services.MJAudioChannels3aInterface;
import com.tencent.mm.repairer.config.mjpublisher.movie_composing.RepairerConfigMovieComposingNarrationDenoiseType;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.r6;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import com.tencent.youtu.sdkkitframework.common.StateEvent;
import ho0.k;
import ho0.r0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import js0.m0;
import js0.m7;
import js0.o7;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import oh5.l;
import ph5.c0;
import ph5.c1;
import pq0.q;
import zj0.h0;
import zj0.l0;

/* loaded from: classes6.dex */
public final class i {

    /* renamed from: a */
    public final k f25543a;

    /* renamed from: b */
    public final r0 f25544b;

    /* renamed from: c */
    public final c f25545c;

    /* renamed from: d */
    public final oh5.g f25546d;

    /* renamed from: e */
    public final ConcurrentHashMap f25547e;

    /* renamed from: f */
    public final g f25548f;

    /* renamed from: g */
    public final int f25549g;

    /* renamed from: h */
    public final io0.a f25550h;

    public i(k audioRecognitionService, r0 waveformService, c audioRecordListener) {
        Object objM311constructorimpl;
        boolean zBooleanValue;
        r6 r6VarB;
        i iVar = this;
        o.g(audioRecognitionService, "audioRecognitionService");
        o.g(waveformService, "waveformService");
        o.g(audioRecordListener, "audioRecordListener");
        iVar.f25543a = audioRecognitionService;
        iVar.f25544b = waveformService;
        iVar.f25545c = audioRecordListener;
        iVar.f25546d = oh5.h.a(h.f25542d);
        iVar.f25547e = new ConcurrentHashMap();
        iVar.f25548f = new g(iVar);
        m0 m0Var = (m0) ((h0) n0.c(h0.class));
        m0Var.getClass();
        int iTa = !h0.na(m0Var, false, 1, null) ? 0 : ((oy1.e) ((e0) n0.c(e0.class))).Ta(new RepairerConfigMovieComposingNarrationDenoiseType());
        iVar.f25549g = iTa;
        io0.a aVar = new io0.a();
        do0.c[] cVarArr = do0.c.f215119d;
        if (iTa == 2) {
            if (aVar.f271467a != null) {
                m2.e("AudioDenoise3AHelper", "create3aInterface: processInterface == null", null);
                zBooleanValue = true;
            } else {
                try {
                    Result.Companion companion = Result.INSTANCE;
                    m2.j("AudioDenoise3AHelper", "create3aInterface: ", null);
                    r6VarB = aVar.b();
                } catch (Throwable th6) {
                    Result.Companion companion2 = Result.INSTANCE;
                    objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
                }
                if (r6VarB == null) {
                    ((o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_setup_voip_3a_denoise", c1.j(new l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa()), new l("state", StateEvent.ProcessResult.FAILED), new l(TPReportKeys.PlayerStep.PLAYER_REASON, "can not find valid voip model, file does not exist")));
                } else {
                    m2.j("AudioDenoise3AHelper", "create3aInterface: modesFile " + r6VarB.o(), null);
                    MJAudioChannels3aInterface mJAudioChannels3aInterface = new MJAudioChannels3aInterface();
                    int modelBinFilePath = mJAudioChannels3aInterface.setModelBinFilePath(r6VarB.o(), r6VarB.o().length());
                    m2.j("AudioDenoise3AHelper", "create3aInterface: modeResult " + modelBinFilePath, null);
                    if (modelBinFilePath != 22) {
                        aVar.a();
                        ((o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_setup_voip_3a_denoise", c1.j(new l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa()), new l("state", StateEvent.ProcessResult.FAILED), new l(TPReportKeys.PlayerStep.PLAYER_REASON, "can not find valid voip model, setModelBinFilePath failed for modeResult:" + modelBinFilePath)));
                    } else {
                        boolean zInit = mJAudioChannels3aInterface.init();
                        m2.j("AudioDenoise3AHelper", "create3aInterface: initResult " + zInit, null);
                        if (zInit) {
                            int config = mJAudioChannels3aInterface.setConfig(new AudioChannels3aConfig());
                            m2.j("AudioDenoise3AHelper", "create3aInterface: configResult " + config, null);
                            if (config != 0) {
                                aVar.a();
                                ((o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_setup_voip_3a_denoise", c1.j(new l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa()), new l("state", StateEvent.ProcessResult.FAILED), new l(TPReportKeys.PlayerStep.PLAYER_REASON, "config failed, configResult:" + config)));
                            } else {
                                aVar.f271467a = mJAudioChannels3aInterface;
                                m2.j("AudioDenoise3AHelper", "create3aInterface: success", null);
                                ((o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_setup_voip_3a_denoise", c1.j(new l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa()), new l("state", "successful")));
                                objM311constructorimpl = Result.m311constructorimpl(Boolean.TRUE);
                                Throwable thM314exceptionOrNullimpl = Result.m314exceptionOrNullimpl(objM311constructorimpl);
                                if (thM314exceptionOrNullimpl != null) {
                                    m2.e("AudioDenoise3AHelper", "create3aInterface: failed ", thM314exceptionOrNullimpl);
                                }
                                zBooleanValue = ((Boolean) (Result.m317isFailureimpl(objM311constructorimpl) ? Boolean.FALSE : objM311constructorimpl)).booleanValue();
                            }
                        } else {
                            aVar.a();
                            ((o7) ((zj0.m0) n0.c(zj0.m0.class))).ma("mj_setup_voip_3a_denoise", c1.j(new l("mj_publisher_session_id", ((m7) ((l0) n0.c(l0.class))).sa()), new l("state", StateEvent.ProcessResult.FAILED), new l(TPReportKeys.PlayerStep.PLAYER_REASON, "init failed, initResult:" + zInit)));
                        }
                    }
                }
                zBooleanValue = false;
            }
            if (zBooleanValue) {
                iVar = this;
            } else {
                do0.c[] cVarArr2 = do0.c.f215119d;
                iVar = this;
                iVar.f25549g = 1;
            }
        }
        iVar.f25550h = aVar;
        m2.j("MJAudioManager", "init: denoiseType " + iVar.f25549g + ' ', null);
        go0.c.e().f254756r = new a(iVar);
        go0.c.e().f254757s = new b(iVar);
    }

    public final go0.k a() {
        return (go0.k) this.f25546d.getValue();
    }

    public final void b(List narrationSegmentViewModels) {
        int i16;
        o.g(narrationSegmentViewModels, "narrationSegmentViewModels");
        ConcurrentHashMap concurrentHashMap = this.f25547e;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        Iterator it = concurrentHashMap.entrySet().iterator();
        while (true) {
            i16 = 0;
            if (!it.hasNext()) {
                break;
            }
            Map.Entry entry = (Map.Entry) it.next();
            if (!narrationSegmentViewModels.isEmpty()) {
                Iterator it5 = narrationSegmentViewModels.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        break;
                    }
                    Segment segment = ((q) it5.next()).f329847a;
                    o.e(segment, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.NarrationSegment");
                    if (o.b(((NarrationSegment) segment).Q1(), ((do0.b) entry.getValue()).f215116b)) {
                        i16 = 1;
                        break;
                    }
                }
            }
            if (i16 != 0) {
                linkedHashMap.put(entry.getKey(), entry.getValue());
            }
        }
        concurrentHashMap.clear();
        concurrentHashMap.putAll(linkedHashMap);
        ArrayList arrayList = new ArrayList();
        HashMap map = new HashMap();
        Collection<do0.b> collectionValues = concurrentHashMap.values();
        o.f(collectionValues, "<get-values>(...)");
        for (do0.b bVar : collectionValues) {
            if (bVar.f215116b != null && bVar.f215118d != null) {
                arrayList.add(bVar);
            }
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it6 = arrayList.iterator();
        while (it6.hasNext()) {
            VocalAdjustmentParams vocalAdjustmentParams = ((do0.b) it6.next()).f215118d;
            if (vocalAdjustmentParams != null) {
                arrayList2.add(vocalAdjustmentParams);
            }
        }
        float[] fArrA = VocalEnhancementProcessor.a(arrayList2);
        Iterator it7 = arrayList.iterator();
        while (it7.hasNext()) {
            Object next = it7.next();
            int i17 = i16 + 1;
            if (i16 < 0) {
                c0.p();
                throw null;
            }
            do0.b bVar2 = (do0.b) next;
            String str = bVar2.f215116b;
            if (str != null && bVar2.f215118d != null) {
                map.put(str, Float.valueOf(fArrA[i16]));
            }
            i16 = i17;
        }
        Iterator it8 = narrationSegmentViewModels.iterator();
        while (it8.hasNext()) {
            q qVar = (q) it8.next();
            Segment segment2 = qVar.f329847a;
            o.e(segment2, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.NarrationSegment");
            String strQ1 = ((NarrationSegment) segment2).Q1();
            o.f(strQ1, "getOriginNarrationFilePath(...)");
            Float f16 = (Float) map.get(strQ1);
            if (f16 != null) {
                Object obj = qVar.f329847a;
                o.e(obj, "null cannot be cast to non-null type com.tencent.maas.moviecomposing.segments.VocalAdjustable");
                float fFloatValue = f16.floatValue();
                ClipSegment clipSegment = (ClipSegment) ((p) obj);
                Timeline timelineD = clipSegment.D();
                if (timelineD != null) {
                    ClipSegment.F0(clipSegment, fFloatValue, timelineD);
                }
            }
        }
    }
}
