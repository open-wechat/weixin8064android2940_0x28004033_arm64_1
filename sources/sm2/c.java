package sm2;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.SystemClock;
import android.util.Size;
import bv4.n0;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FeedDeleteEvent;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvMediaProcessStage$feedDeleteListener$1;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.sight.base.AdaptiveAdjustBitrate;
import com.tencent.mm.plugin.vlog.model.f0;
import com.tencent.mm.plugin.vlog.model.h1;
import com.tencent.mm.plugin.vlog.model.i1;
import com.tencent.mm.plugin.vlog.model.k0;
import com.tencent.mm.plugin.vlog.model.l0;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.vfs.w6;
import d80.f2;
import dl.ea;
import dl.ha;
import dl2.s;
import dl2.t;
import e80.x0;
import e80.y0;
import f12.o2;
import im2.q;
import iw1.d0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import jb0.a0;
import jb0.v;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import nt0.kc;
import oe2.l1;
import oe2.p4;
import ph5.c0;
import sm2.c;
import wq4.b40;
import wq4.c40;
import wq4.d40;
import wq4.f72;
import wq4.h24;
import wq4.k72;
import wq4.u72;

/* loaded from: classes13.dex */
public final class c extends km2.e {

    /* renamed from: h */
    public final FinderItem f357450h;

    /* renamed from: i */
    public f0 f357451i;

    /* renamed from: m */
    public final MvMediaProcessStage$feedDeleteListener$1 f357452m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r0v3, types: [com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvMediaProcessStage$feedDeleteListener$1] */
    public c(FinderItem mainFinderObj) {
        super(String.valueOf(mainFinderObj.getLocalId()));
        kotlin.jvm.internal.o.g(mainFinderObj, "mainFinderObj");
        this.f357450h = mainFinderObj;
        final b0 b0Var = b0.f50648d;
        this.f357452m = new IListener<FeedDeleteEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.upload.postlogic.mvstage.MvMediaProcessStage$feedDeleteListener$1
            {
                this.__eventId = -108499199;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FeedDeleteEvent event = (FeedDeleteEvent) iEvent;
                o.g(event, "event");
                ea eaVar = event.f51594g;
                long j16 = eaVar.f212691b;
                if (j16 == 0) {
                    return false;
                }
                c cVar = this.f122709d;
                if (j16 != cVar.f357450h.getLocalId()) {
                    return false;
                }
                m2.j("LogPost.MvMediaProcessStage", "feedDeleteListener localId:" + eaVar.f212691b, null);
                s sVar = t.f214868a;
                FinderItem finderItem = cVar.f357450h;
                if (sVar.k(finderItem.getLocalId())) {
                    return false;
                }
                FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
                if (finderFeedReportObject != null) {
                    finderFeedReportObject.setUploadLogicError(200);
                }
                f0 f0Var = cVar.f357451i;
                if (f0Var == null) {
                    return false;
                }
                f0.b(f0Var, null, 1, null);
                return false;
            }
        };
    }

    @Override // lm2.g
    public int a() {
        return 2;
    }

    @Override // lm2.m
    public void d(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f357450h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 20L, 1L);
            }
        }
    }

    @Override // lm2.m
    public void e(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(lm2.g nextStage) {
        kotlin.jvm.internal.o.g(nextStage, "nextStage");
        boolean zIsLongVideo = this.f357450h.isLongVideo();
        g0 g0Var = g0.INSTANCE;
        g0Var.B(1253L, 20L, 1L);
        if (zIsLongVideo) {
            if ((1253 == 1253 ? 1523L : 0L) > 0) {
                g0Var.B(1253 == 1253 ? 1523L : 0L, 20L, 1L);
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v0 */
    /* JADX WARN: Type inference failed for: r10v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r10v20 */
    /* JADX WARN: Type inference failed for: r12v0 */
    /* JADX WARN: Type inference failed for: r12v1, types: [boolean, int] */
    /* JADX WARN: Type inference failed for: r12v25 */
    /* JADX WARN: Type inference failed for: r14v0 */
    /* JADX WARN: Type inference failed for: r14v1, types: [android.graphics.BitmapFactory$Options, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r14v9 */
    /* JADX WARN: Type inference failed for: r15v2, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.q04] */
    /* JADX WARN: Type inference failed for: r3v29, types: [com.tencent.mm.protobuf.e, java.lang.Object, wq4.q04] */
    /* JADX WARN: Type inference failed for: r3v6, types: [com.tencent.mm.protobuf.e, wq4.k72] */
    /* JADX WARN: Type inference failed for: r4v5 */
    /* JADX WARN: Type inference failed for: r4v53 */
    /* JADX WARN: Type inference failed for: r4v6 */
    /* JADX WARN: Type inference failed for: r4v65 */
    /* JADX WARN: Type inference failed for: r4v66 */
    /* JADX WARN: Type inference failed for: r4v67 */
    /* JADX WARN: Type inference failed for: r7v1, types: [com.tencent.mm.plugin.finder.storage.FinderItem, gl.d4] */
    @Override // km2.e
    public lm2.g j() throws Throwable {
        LinkedList list;
        int i16;
        c cVar;
        c cVar2;
        lm2.g mVar;
        Object next;
        boolean z16;
        c cVar3;
        int i17;
        boolean z17;
        int iE;
        int i18;
        FinderMediaReportObject finderMediaReportObject;
        b40 b40Var;
        LinkedList linkedList;
        FinderMediaReportInfo target;
        LinkedList<FinderMedia> media;
        LinkedList list2;
        Object next2;
        c cVar4 = this;
        ?? r142 = 0;
        m2.j("LogPost.MvMediaProcessStage", "start localId:" + cVar4.f357450h.getLocalId(), null);
        cVar4.f357452m.alive();
        m2.j("LogPost.MvMediaProcessStage", "start localId:" + cVar4.f357450h.getLocalId(), null);
        cVar4.f357452m.alive();
        cVar4.f357450h.trackPost("mediaProcess");
        FinderFeedReportObject finderFeedReportObject = cVar4.f357450h.field_reportObject;
        if (finderFeedReportObject != null) {
            finderFeedReportObject.setPostStage(2);
        }
        ?? r122 = 1;
        if (((Number) a20.f118939a.i0().p()).intValue() == 1) {
            mVar = new n(cVar4.f357450h, 2);
        } else {
            FinderObjectDesc objectDesc = cVar4.f357450h.getFeedObject().getObjectDesc();
            f72 mvInfo = objectDesc != null ? objectDesc.getMvInfo() : null;
            if (mvInfo != null) {
                int i19 = 5;
                ?? r102 = 0;
                if (mvInfo.getInteger(6) == 1) {
                    list = mvInfo.getList(5);
                    kotlin.jvm.internal.o.f(list, "getOrdered_track_list_flex_clip(...)");
                } else {
                    list = mvInfo.getList(0);
                    kotlin.jvm.internal.o.f(list, "getOrderedTrackList(...)");
                }
                LinkedList linkedList2 = new LinkedList();
                ArrayList arrayList = new ArrayList();
                for (Object obj : list) {
                    if ((((k72) obj).getLong(2) == 0) != false) {
                        arrayList.add(obj);
                    }
                }
                linkedList2.addAll(arrayList);
                Iterator it = linkedList2.iterator();
                while (true) {
                    i16 = 3;
                    if (!it.hasNext()) {
                        break;
                    }
                    k72 k72Var = (k72) it.next();
                    Iterator it5 = cVar4.f357450h.getClipListExt().iterator();
                    while (true) {
                        if (!it5.hasNext()) {
                            next2 = null;
                            break;
                        }
                        next2 = it5.next();
                        if (kotlin.jvm.internal.o.b(((FinderItem) next2).getObjectNonceId(), k72Var.getString(3))) {
                            break;
                        }
                    }
                }
                m2.j("LogPost.MvMediaProcessStage", "processTracks size:" + linkedList2.size(), null);
                int size = linkedList2.size();
                int i26 = 0;
                cVar = cVar4;
                c cVar5 = cVar;
                for (Object obj2 : linkedList2) {
                    int i27 = i26 + 1;
                    if (i26 < 0) {
                        Throwable th6 = r142;
                        c0.p();
                        throw th6;
                    }
                    ?? r36 = (k72) obj2;
                    Iterator it6 = cVar5.f357450h.getClipListExt().iterator();
                    while (true) {
                        if (!it6.hasNext()) {
                            next = r142;
                            break;
                        }
                        next = it6.next();
                        if (kotlin.jvm.internal.o.b(((FinderItem) next).getObjectNonceId(), r36.getString(i16))) {
                            break;
                        }
                    }
                    ?? r76 = (FinderItem) next;
                    if (r76 != 0) {
                        if (((r36 == 0 || (list2 = r36.getList(11)) == null || list2.contains(Integer.valueOf((int) r122)) != r122) ? r102 : r122) != true) {
                            FinderObjectDesc objectDesc2 = r76.getFinderObject().getObjectDesc();
                            FinderMedia first = (objectDesc2 == null || (media = objectDesc2.getMedia()) == null) ? r142 : media.getFirst();
                            ?? cropInfo = r76.getCropInfo(r102);
                            if (cropInfo == 0) {
                                m2.j("LogPost.MvMediaProcessStage", "cannot get local finder media", r142);
                                mVar = new n(cVar5.f357450h, 2);
                            } else {
                                h24 h24Var = (h24) cropInfo.getCustom(14);
                                int integer = h24Var != null ? h24Var.getInteger(7) : 0;
                                a20 a20Var = a20.f118939a;
                                if (integer > a20Var.j1()) {
                                    mVar = new n(cVar5.f357450h, 2);
                                } else {
                                    if (r36 == 0 || first == null) {
                                        cVar2 = cVar;
                                        m2.j("LogPost.MvMediaProcessStage", "error cannot get mvTrack and mvMedia", null);
                                        mVar = new n(cVar5.f357450h, 2);
                                        break;
                                    }
                                    boolean z18 = x8.f182599a;
                                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                                    h24 h24Var2 = (h24) cropInfo.getCustom(14);
                                    if (h24Var2 != null) {
                                        h24 h24Var3 = (h24) cropInfo.getCustom(14);
                                        h24Var2.set(7, Integer.valueOf((h24Var3 != null ? h24Var3.getInteger(7) : 0) + r122));
                                    }
                                    s sVar = t.f214868a;
                                    sVar.n(cVar4.f357450h);
                                    String url = first.getUrl();
                                    if (url == null) {
                                        url = "";
                                    }
                                    if (w6.k(url)) {
                                        float width = first.getWidth();
                                        float height = first.getHeight();
                                        int videoDuration = first.getVideoDuration();
                                        long j16 = r36.getLong(4);
                                        long integer2 = r36.getInteger(r122) + j16;
                                        x0 x0VarDa = ((f2) ((y0) n0.c(y0.class))).da(url, true);
                                        c cVar6 = cVar;
                                        m2.j("LogPost.MvMediaProcessStage", "start process mv, size:[" + width + ',' + height + "], videoDuration:" + videoDuration + ", clipRange:[" + j16 + ',' + integer2 + "], path:" + url, null);
                                        StringBuilder sb6 = new StringBuilder("start process mv, videoInfo:");
                                        sb6.append(x0VarDa);
                                        m2.j("LogPost.MvMediaProcessStage", sb6.toString(), null);
                                        if (x0VarDa == null) {
                                            m2.j("LogPost.MvMediaProcessStage", "start process mv, fail to get origin video info", null);
                                            mVar = new n(cVar5.f357450h, 2);
                                            cVar = cVar6;
                                        } else {
                                            VideoTransPara videoTransParaF1 = a20Var.f1();
                                            m2.j("LogPost.MvMediaProcessStage", "process mv videoParams " + videoTransParaF1, null);
                                            FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
                                            finderMediaReportObject2.setMediaType(cropInfo.getInteger(2));
                                            finderMediaReportObject2.setOrigin(new FinderMediaReportInfo());
                                            finderMediaReportObject2.setMultiMediaInfo(new LinkedList<>());
                                            FinderMediaReportInfo finderMediaReportInfo = new FinderMediaReportInfo();
                                            int i28 = i26;
                                            finderMediaReportInfo.setFileSize((int) w6.l(url));
                                            finderMediaReportInfo.setWidth((int) width);
                                            finderMediaReportInfo.setHeight((int) height);
                                            finderMediaReportInfo.setVideoBitrate(x0VarDa.f219714e);
                                            finderMediaReportInfo.setVideoDuration(videoDuration);
                                            finderMediaReportInfo.setAudioBitrate(x0VarDa.f219717h);
                                            finderMediaReportInfo.setFps((int) x0VarDa.f219712c);
                                            m2.j("LogPost.MvMediaProcessStage", "put multiMediaInfo:" + finderMediaReportInfo, null);
                                            finderMediaReportObject2.getMultiMediaInfo().add(finderMediaReportInfo);
                                            String strI = j9.f96800a.i(new p4(cropInfo, f40.R, "xV99", 0, 0, null, false, null, 248, null), String.valueOf(System.currentTimeMillis()));
                                            bv4.m mVarC = n0.c(v.class);
                                            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                            l0 l0VarQg = v.Qg((v) mVarC, url, false, 2, null);
                                            k0 k0VarFa = ((o2) ((v) n0.c(v.class))).fa(ph5.b0.c(l0VarQg));
                                            h1 h1Var = (h1) k0VarFa;
                                            h1Var.s(j16, integer2);
                                            Rect rect = new Rect();
                                            int i29 = x0VarDa.f219710a;
                                            int i36 = x0VarDa.f219711b;
                                            int i37 = x0VarDa.f219715f;
                                            if (i37 == 90 || i37 == 270) {
                                                i36 = i29;
                                                i29 = i36;
                                            }
                                            ((i1) l0VarQg).f165553i.f165715d.set(0, 0, i29, i36);
                                            h1Var.u(i29, i36);
                                            rect.set(0, 0, i29, i36);
                                            h1Var.t(rect);
                                            h1Var.d(false);
                                            com.tencent.mm.plugin.vlog.model.p pVar = (com.tencent.mm.plugin.vlog.model.p) ((o2) ((v) n0.c(v.class))).aa(k0VarFa);
                                            pVar.e(strI, videoTransParaF1, new Size(i29, i36), rect, true, true);
                                            c40 c40VarF = pVar.f();
                                            d40 d40Var = c40VarF.f396131i;
                                            d40Var.f397054d = strI;
                                            ((o2) ((v) n0.c(v.class))).getClass();
                                            com.tencent.mm.plugin.vlog.model.n nVar = new com.tencent.mm.plugin.vlog.model.n();
                                            ((a0) n0.c(a0.class)).getClass();
                                            nVar.f165613c = 3;
                                            h24 h24Var4 = (h24) cropInfo.getCustom(14);
                                            nVar.f165611a = h24Var4 != null ? h24Var4.getInteger(7) : 0;
                                            if (a20Var.V0()) {
                                                nVar.h(true, videoTransParaF1);
                                            }
                                            nVar.f165621k = new a(new e0(), this, i28, size);
                                            this.f357451i = nVar;
                                            Object obj3 = new Object();
                                            kotlin.jvm.internal.c0 c0Var = new kotlin.jvm.internal.c0();
                                            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                                            f0Var.f292775d = -1;
                                            int i38 = size;
                                            float fA = f0.a(nVar, c40VarF, false, new b(f0Var, this, jElapsedRealtime, finderMediaReportObject2, strI, d40Var, videoTransParaF1, c40VarF, obj3, c0Var), 2, null);
                                            synchronized (obj3) {
                                                if (!c0Var.f292771d) {
                                                    m2.j("LogPost.MvMediaProcessStage", "wait", null);
                                                    obj3.wait();
                                                    m2.j("LogPost.MvMediaProcessStage", "notify " + f0Var.f292775d, null);
                                                }
                                            }
                                            z16 = true;
                                            x0 x0VarDa2 = ((f2) ((y0) n0.c(y0.class))).da(strI, true);
                                            m2.j("LogPost.MvMediaProcessStage", "remux finished, ret:" + f0Var.f292775d + ", videoQuality:" + fA + ", outputVideoInfo:" + x0VarDa2, null);
                                            cVar3 = this;
                                            FinderFeedReportObject finderFeedReportObject2 = cVar3.f357450h.field_reportObject;
                                            if (finderFeedReportObject2 != null) {
                                                finderFeedReportObject2.setMpError(f0Var.f292775d);
                                            }
                                            sVar.n(cVar3.f357450h);
                                            if (f0Var.f292775d < 0 || x0VarDa2 == null || x0VarDa2.f219710a < 0 || x0VarDa2.f219711b < 0 || x0VarDa2.f219713d < 0) {
                                                mVar = new n(cVar3.f357450h, 2);
                                                cVar = cVar3;
                                                break;
                                            }
                                            size = i38;
                                            cVar3.k(1.0f, i28, size);
                                            cropInfo.set(4, Float.valueOf(x0VarDa2.f219710a));
                                            i17 = 5;
                                            cropInfo.set(5, Float.valueOf(x0VarDa2.f219711b));
                                            int i39 = videoTransParaF1.f66766t;
                                            int i46 = (int) ((cropInfo.getFloat(5) / cropInfo.getFloat(4)) * i39);
                                            String strG = q.f271016a.g(strI, i39, i46, null);
                                            if (a20Var.X0()) {
                                                z17 = false;
                                                iE = AdaptiveAdjustBitrate.e(40, 0, i39, i46, 0.8f);
                                            } else {
                                                z17 = false;
                                                iE = 0;
                                            }
                                            m2.j("LogPost.MvMediaProcessStage", "qipengfeng, audio quality level: " + (a20Var.X0() ? AdaptiveAdjustBitrate.a(strI, videoTransParaF1.f66760n, videoTransParaF1.f66761o, videoTransParaF1.f66762p, ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(d0.clicfg_audio_quality_analysis_switch, z17 ? 1 : 0) == 1 ? true : z17 ? 1 : 0, true) : 0.0f), null);
                                            cropInfo.set(68, finderMediaReportObject2);
                                            cropInfo.set(z17 ? 1 : 0, strI);
                                            cropInfo.set(1, strG);
                                            cropInfo.set(13, Boolean.FALSE);
                                            cropInfo.set(9, z2.a(cropInfo.getString(z17 ? 1 : 0)));
                                            cropInfo.set(46, j42.k.k(cropInfo.getString(1)));
                                            cropInfo.set(7, Integer.valueOf((int) w6.l(strI)));
                                            FinderMediaReportObject finderMediaReportObject3 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            if (finderMediaReportObject3 != null) {
                                                finderMediaReportObject3.setTarget(new FinderMediaReportInfo());
                                            }
                                            FinderMediaReportObject finderMediaReportObject4 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target2 = finderMediaReportObject4 != null ? finderMediaReportObject4.getTarget() : null;
                                            if (target2 != null) {
                                                target2.setFileSize(cropInfo.getInteger(7));
                                            }
                                            FinderMediaReportObject finderMediaReportObject5 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            if (finderMediaReportObject5 != null) {
                                                FinderMediaReportObject finderMediaReportObject6 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                                finderMediaReportObject5.setVideoFinalSize((finderMediaReportObject6 == null || (target = finderMediaReportObject6.getTarget()) == null) ? z17 ? 1 : 0 : target.getFileSize());
                                            }
                                            c40 c40Var = (c40) cropInfo.getCustom(21);
                                            if (c40Var != null) {
                                                c40Var.f396132m = z17;
                                            }
                                            if (((u72) cropInfo.getCustom(22)) == null) {
                                                cropInfo.set(22, new u72());
                                            }
                                            u72 u72Var = (u72) cropInfo.getCustom(22);
                                            if (u72Var != null) {
                                                u72Var.set(z17 ? 1 : 0, Float.valueOf(fA));
                                                u72Var.set(2, Float.valueOf(0.0f));
                                                Float fValueOf = Float.valueOf(iE);
                                                i18 = 3;
                                                u72Var.set(3, fValueOf);
                                                c40 c40Var2 = (c40) cropInfo.getCustom(21);
                                                u72Var.set(5, Boolean.valueOf(((c40Var2 == null || (b40Var = c40Var2.f396133n) == null || (linkedList = b40Var.f395297e) == null) ? z17 ? 1 : 0 : linkedList.size()) > 0 ? true : z17 ? 1 : 0));
                                                m2.j("LogPost.MvMediaProcessStage", "codec_info video_score:" + u72Var.getFloat(z17 ? 1 : 0) + ",video_cover_score:" + u72Var.getFloat(1) + ",video_audio_score:" + u72Var.getFloat(2) + ",thumb_score:" + u72Var.getFloat(3) + ",hdimg_score:" + u72Var.getFloat(4) + ",has_stickers:" + u72Var.getBoolean(5), null);
                                            } else {
                                                i18 = 3;
                                            }
                                            FinderMediaReportObject finderMediaReportObject7 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            if ((finderMediaReportObject7 != null ? finderMediaReportObject7.getCodecInfo() : null) == null && (finderMediaReportObject = (FinderMediaReportObject) cropInfo.getCustom(68)) != null) {
                                                finderMediaReportObject.setCodecInfo((u72) cropInfo.getCustom(22));
                                            }
                                            cropInfo.set(i18, Integer.valueOf(fi5.d.b(x0VarDa2.f219713d / 1000.0f)));
                                            FinderMediaReportObject finderMediaReportObject8 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target3 = finderMediaReportObject8 != null ? finderMediaReportObject8.getTarget() : null;
                                            if (target3 != null) {
                                                target3.setVideoDuration((int) x0VarDa2.f219713d);
                                            }
                                            FinderMediaReportObject finderMediaReportObject9 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target4 = finderMediaReportObject9 != null ? finderMediaReportObject9.getTarget() : null;
                                            if (target4 != null) {
                                                target4.setWidth(x0VarDa2.f219710a);
                                            }
                                            FinderMediaReportObject finderMediaReportObject10 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target5 = finderMediaReportObject10 != null ? finderMediaReportObject10.getTarget() : null;
                                            if (target5 != null) {
                                                target5.setHeight(x0VarDa2.f219711b);
                                            }
                                            FinderMediaReportObject finderMediaReportObject11 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target6 = finderMediaReportObject11 != null ? finderMediaReportObject11.getTarget() : null;
                                            if (target6 != null) {
                                                target6.setVideoBitrate(x0VarDa2.f219714e);
                                            }
                                            FinderMediaReportObject finderMediaReportObject12 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target7 = finderMediaReportObject12 != null ? finderMediaReportObject12.getTarget() : null;
                                            if (target7 != null) {
                                                target7.setAudioBitrate(x0VarDa2.f219717h);
                                            }
                                            FinderMediaReportObject finderMediaReportObject13 = (FinderMediaReportObject) cropInfo.getCustom(68);
                                            FinderMediaReportInfo target8 = finderMediaReportObject13 != null ? finderMediaReportObject13.getTarget() : null;
                                            if (target8 != null) {
                                                target8.setFps((int) x0VarDa2.f219712c);
                                            }
                                            LinkedList linkedList3 = new LinkedList();
                                            linkedList3.add(cropInfo);
                                            r76.setMediaList(linkedList3);
                                            FinderFeedReportObject finderFeedReportObject3 = r76.field_reportObject;
                                            if (finderFeedReportObject3 != null) {
                                                finderFeedReportObject3.setRemuxEndTime(kc.c());
                                                finderFeedReportObject3.setRemuxType(2);
                                            }
                                            m2.j("LogPost.MvMediaProcessStage", "processList url " + cropInfo.getString(z17 ? 1 : 0) + " thumbUrl: " + cropInfo.getString(1) + " newMd5: " + z2.a(cropInfo.getString(z17 ? 1 : 0)) + " size:" + x8.e0(w6.l(cropInfo.getString(z17 ? 1 : 0))), null);
                                            sVar.n(cVar3.f357450h);
                                            cVar = cVar3;
                                            cVar5 = cVar;
                                        }
                                    } else {
                                        m2.j("LogPost.MvMediaProcessStage", "start process mv, file not exist:".concat(url), r142);
                                        mVar = new n(cVar5.f357450h, 2);
                                    }
                                }
                            }
                            break;
                        }
                        ?? cropInfo2 = r76.getCropInfo(r102);
                        if (cropInfo2 != 0) {
                            String strE = j9.f96800a.e(new l1(cropInfo2, f40.f119621e, null, null, 12, null), String.valueOf(System.currentTimeMillis()));
                            float f16 = cropInfo2.getFloat(4);
                            float f17 = cropInfo2.getFloat(i19);
                            a20 a20Var2 = a20.f118939a;
                            float fMin = Math.min((a20Var2.N0() * 1.0f) / f16, (a20Var2.M0() * 1.0f) / f17);
                            if (fMin > 1.0f) {
                                w6.c(cropInfo2.getString(r102), strE);
                                i19 = 5;
                            } else {
                                x.z0(x.B0(x.F(cropInfo2.getString(r102), r142), fMin, fMin, r122), 100, Bitmap.CompressFormat.JPEG, strE, r102);
                                cropInfo2.set(4, Float.valueOf((int) (f16 * fMin)));
                                i19 = 5;
                                cropInfo2.set(5, Float.valueOf((int) (f17 * fMin)));
                            }
                            cropInfo2.set(r102, strE);
                            cropInfo2.set(9, z2.a(cropInfo2.getString(r102)));
                            cropInfo2.set(46, j42.k.k(cropInfo2.getString(r122)));
                            LinkedList linkedList4 = new LinkedList();
                            linkedList4.add(cropInfo2);
                            r76.setMediaList(linkedList4);
                            t.f214868a.n(cVar4.f357450h);
                        }
                        z17 = r102;
                        i17 = i19;
                        z16 = r122;
                        cVar3 = cVar4;
                        i18 = 3;
                    } else {
                        z17 = r102;
                        z16 = r122;
                        cVar3 = cVar4;
                        i18 = i16;
                        i17 = i19;
                    }
                    r122 = z16;
                    cVar4 = cVar3;
                    i19 = i17;
                    i16 = i18;
                    r102 = z17;
                    i26 = i27;
                    r142 = 0;
                }
                cVar2 = cVar;
                mVar = new m(cVar5.f357450h);
                cVar = cVar2;
                cVar.f357452m.dead();
                return mVar;
            }
            mVar = new n(cVar4.f357450h, 2);
        }
        cVar = cVar4;
        break;
        cVar.f357452m.dead();
        return mVar;
    }

    public final void k(float f16, int i16, int i17) {
        float f17 = (f16 > 1.0f ? 1.0f : f16) * ((i16 + 1.0f) / i17);
        int i18 = (int) (45 * f17);
        StringBuilder sb6 = new StringBuilder("feed ");
        FinderItem finderItem = this.f357450h;
        sb6.append(finderItem.getLocalId());
        sb6.append(" updateProgress ");
        sb6.append(f16);
        sb6.append(", ");
        sb6.append(f17);
        sb6.append(", ");
        sb6.append(i18);
        sb6.append(", index:");
        sb6.append(i16);
        sb6.append(", size:");
        sb6.append(i17);
        m2.j("LogPost.MvMediaProcessStage", sb6.toString(), null);
        if (finderItem.getPostInfo().getInteger(4) < i18) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i18));
            t.f214868a.l(finderItem);
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long localId = finderItem.getLocalId();
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = localId;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
    }
}
