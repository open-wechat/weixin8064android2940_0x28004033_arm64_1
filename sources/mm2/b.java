package mm2;

import android.os.SystemClock;
import android.text.TextUtils;
import bv4.m;
import com.tencent.mm.autogen.events.FeedPostProgressEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.vlog.model.b0;
import com.tencent.mm.plugin.vlog.model.z;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMediaReportInfo;
import com.tencent.mm.protocal.protobuf.FinderMediaReportObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import d80.f2;
import dl.ha;
import e80.x0;
import e80.y0;
import f12.o2;
import f12.t2;
import fk2.y4;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.UUID;
import jb0.a0;
import jb0.u;
import jb0.v;
import js0.m7;
import kotlin.jvm.internal.e0;
import kotlin.jvm.internal.o;
import lm2.g;
import nt0.kc;
import oh5.l;
import ph5.c0;
import ph5.n0;
import wq4.b40;
import wq4.c40;
import wq4.h24;
import wq4.q04;
import wq4.u72;
import wq4.vt2;
import wq4.wa6;
import wq4.za6;
import zj0.l0;

/* loaded from: classes13.dex */
public abstract class b extends km2.e {

    /* renamed from: h, reason: collision with root package name */
    public final FinderItem f305890h;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f305891i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(FinderItem finderObj, String taskId) {
        super(taskId);
        o.g(finderObj, "finderObj");
        o.g(taskId, "taskId");
        this.f305890h = finderObj;
    }

    @Override // lm2.g
    public int a() {
        return 2;
    }

    @Override // lm2.m
    public void d(g nextStage) {
        o.g(nextStage, "nextStage");
        m().a().d(this.f305890h.isLongVideo());
    }

    @Override // lm2.m
    public void e(g nextStage) {
        o.g(nextStage, "nextStage");
    }

    @Override // lm2.m
    public void f(g nextStage) {
        o.g(nextStage, "nextStage");
        m().a().d(this.f305890h.isLongVideo());
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // km2.e
    public g j() throws IOException, IllegalArgumentException {
        l lVar;
        g gVarO;
        float fFloatValue;
        int iIntValue;
        FinderMediaReportInfo finderMediaReportInfo;
        List list;
        boolean z16;
        q04 q04Var;
        String str;
        float f16;
        b40 b40Var;
        Object next;
        FinderMediaReportObject finderMediaReportObject;
        FinderMediaReportInfo target;
        LinkedList<wa6> linkedList;
        String str2;
        b40 b40Var2;
        LinkedList linkedList2;
        LinkedList linkedList3;
        LinkedList linkedList4;
        vt2 video_tmpl_info;
        za6 za6Var;
        String strP = p();
        StringBuilder sb6 = new StringBuilder("start localId:");
        sb6.append(this.f305890h.getLocalId());
        sb6.append(" checkSum:");
        FinderObjectDesc objectDesc = this.f305890h.getFeedObject().getObjectDesc();
        Object[] objArr = null;
        sb6.append((objectDesc == null || (video_tmpl_info = objectDesc.getVideo_tmpl_info()) == null || (za6Var = video_tmpl_info.f412835w) == null) ? null : za6Var.f415905i);
        m2.j(strP, sb6.toString(), null);
        l().alive();
        t();
        int i16 = 0;
        int i17 = 1;
        if (((Number) a20.f118939a.i0().p()).intValue() == 1) {
            m2.j(p(), "debug failed", null);
            gVarO = o(false, false);
        } else {
            FinderItem finderItem = this.f305890h;
            FinderFeedReportObject finderFeedReportObject = finderItem.field_reportObject;
            if (finderFeedReportObject != null) {
                finderFeedReportObject.setPostStage(finderItem.isLongVideo() ? 2 : 6);
            }
            List listL = qm2.e.f338087a.l(this.f305890h.getMediaList());
            ArrayList arrayList = (ArrayList) listL;
            if (arrayList.isEmpty()) {
                m2.j(p(), "nothing need to be processed", null);
                u(1.0f);
                gVarO = o(true, false);
            } else {
                m2.j(p(), "process media count " + arrayList.size(), null);
                m().a().a(this.f305890h.isLongVideo());
                q();
                boolean zIsLongVideo = this.f305890h.isLongVideo();
                Iterator it = arrayList.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        lVar = new l(Boolean.TRUE, Boolean.FALSE);
                        break;
                    }
                    Object next2 = it.next();
                    int i19 = i18 + 1;
                    if (i18 < 0) {
                        c0.p();
                        throw null;
                    }
                    q04 q04Var2 = (q04) next2;
                    h24 h24Var = (h24) q04Var2.getCustom(14);
                    if ((h24Var != null ? h24Var.getInteger(7) : i16) > a20.f118939a.j1()) {
                        Boolean bool = Boolean.FALSE;
                        lVar = new l(bool, bool);
                        break;
                    }
                    h24 h24Var2 = (h24) q04Var2.getCustom(14);
                    if (h24Var2 != null) {
                        h24 h24Var3 = (h24) q04Var2.getCustom(14);
                        h24Var2.set(7, Integer.valueOf((h24Var3 != null ? h24Var3.getInteger(7) : i16) + i17));
                    }
                    boolean z17 = x8.f182599a;
                    long jElapsedRealtime = SystemClock.elapsedRealtime();
                    qm2.e eVar = qm2.e.f338087a;
                    String strK = eVar.k(q04Var2, String.valueOf(this.f305890h.m130getCreateTime()));
                    c40 c40Var = (c40) q04Var2.getCustom(21);
                    wa6 wa6Var = (c40Var == null || (linkedList4 = c40Var.f396126d) == null) ? objArr : (wa6) n0.X(linkedList4);
                    boolean zF = eVar.f(this.f305890h, wa6Var != 0 ? wa6Var.f413244d : objArr);
                    boolean zQ = eVar.q(q04Var2);
                    String strP2 = p();
                    StringBuilder sb7 = new StringBuilder("[processMediaList] index:");
                    sb7.append(i18);
                    sb7.append(" trackSize:");
                    c40 c40Var2 = (c40) q04Var2.getCustom(21);
                    sb7.append((c40Var2 == null || (linkedList3 = c40Var2.f396126d) == null) ? objArr : Integer.valueOf(linkedList3.size()));
                    sb7.append(" editSize:");
                    c40 c40Var3 = (c40) q04Var2.getCustom(21);
                    sb7.append((c40Var3 == null || (b40Var2 = c40Var3.f396133n) == null || (linkedList2 = b40Var2.f395297e) == null) ? objArr : Integer.valueOf(linkedList2.size()));
                    sb7.append(" videoIsNoEffect:");
                    sb7.append(zQ);
                    sb7.append(" needCalcCheckSum:");
                    sb7.append(zF);
                    m2.j(strP2, sb7.toString(), objArr);
                    if (zQ) {
                        l lVarO = eVar.o(q04Var2, zIsLongVideo, strK, m().c());
                        iIntValue = ((Number) lVarO.f319907d).intValue();
                        fFloatValue = ((Number) lVarO.f319908e).floatValue();
                    } else {
                        fFloatValue = 0.0f;
                        iIntValue = 2;
                    }
                    FinderMediaReportObject finderMediaReportObject2 = new FinderMediaReportObject();
                    finderMediaReportObject2.setMediaType(q04Var2.getInteger(2));
                    finderMediaReportObject2.setMultiMediaInfo(new LinkedList<>());
                    c40 c40Var4 = (c40) q04Var2.getCustom(21);
                    if (c40Var4 != null && (linkedList = c40Var4.f396126d) != null) {
                        for (wa6 wa6Var2 : linkedList) {
                            FinderMediaReportInfo finderMediaReportInfo2 = new FinderMediaReportInfo();
                            float f17 = fFloatValue;
                            Iterator it5 = it;
                            finderMediaReportInfo2.setFileSize((int) w6.l(wa6Var2.f413244d));
                            y0 y0VarI = qm2.e.f338087a.i();
                            String path = wa6Var2.f413244d;
                            o.f(path, "path");
                            x0 x0VarAa = ((f2) y0VarI).aa(path);
                            if (x0VarAa != null) {
                                finderMediaReportInfo2.setWidth(x0VarAa.f219710a);
                                finderMediaReportInfo2.setHeight(x0VarAa.f219711b);
                                finderMediaReportInfo2.setVideoBitrate(x0VarAa.f219714e);
                                str2 = strK;
                                finderMediaReportInfo2.setVideoDuration((int) x0VarAa.f219713d);
                                finderMediaReportInfo2.setAudioBitrate(x0VarAa.f219717h);
                                finderMediaReportInfo2.setFps((int) x0VarAa.f219712c);
                            } else {
                                str2 = strK;
                            }
                            finderMediaReportObject2.getMultiMediaInfo().add(finderMediaReportInfo2);
                            strK = str2;
                            it = it5;
                            fFloatValue = f17;
                        }
                    }
                    float f18 = fFloatValue;
                    Iterator it6 = it;
                    String str3 = strK;
                    LinkedList<FinderMediaReportInfo> multiMediaInfo = finderMediaReportObject2.getMultiMediaInfo();
                    if (multiMediaInfo == null || (finderMediaReportInfo = (FinderMediaReportInfo) n0.X(multiMediaInfo)) == null) {
                        finderMediaReportInfo = new FinderMediaReportInfo();
                    }
                    finderMediaReportObject2.setOrigin(finderMediaReportInfo);
                    if (iIntValue == 3) {
                        list = listL;
                        z16 = zIsLongVideo;
                        q04Var = q04Var2;
                        str = str3;
                        c40 c40Var5 = (c40) q04Var.getCustom(21);
                        if ((c40Var5 == null || (b40Var = c40Var5.f396133n) == null || !b40Var.f395298f) ? false : true) {
                            ((o2) ((v) bv4.n0.c(v.class))).Ia(str);
                        }
                        f16 = f18;
                    } else {
                        if (this.f305891i) {
                            m2.j(p(), "run canceled " + n(), null);
                            ((m7) ((l0) bv4.n0.c(l0.class))).Sa("cancel", zIsLongVideo, false, SystemClock.elapsedRealtime() - jElapsedRealtime, str3);
                            lVar = new l(Boolean.FALSE, Boolean.TRUE);
                            break;
                        }
                        e0 e0Var = new e0();
                        qm2.e eVar2 = qm2.e.f338087a;
                        qm2.o oVarR = eVar2.r(q04Var2, zIsLongVideo, str3, getClass().getSimpleName(), false, new a(e0Var, this, i18, listL));
                        k(oVarR.f338114b, this.f305890h);
                        int i26 = oVarR.f338116d;
                        float f19 = oVarR.f338115c;
                        long jElapsedRealtime2 = SystemClock.elapsedRealtime() - jElapsedRealtime;
                        if (i26 == -4) {
                            list = listL;
                            m().b().a();
                            FinderFeedReportObject finderFeedReportObject2 = this.f305890h.field_reportObject;
                            if (finderFeedReportObject2 != null) {
                                finderFeedReportObject2.setLongVideoSizeInvalid(1);
                            }
                        } else if (i26 != 0) {
                            list = listL;
                        } else {
                            c40 compositionInfo = oVarR.f338113a;
                            o.g(compositionInfo, "compositionInfo");
                            if (TextUtils.isEmpty(compositionInfo.f396130h)) {
                                list = listL;
                                if (compositionInfo.f396126d.size() > 1 || compositionInfo.f396133n.f395297e.size() > 0 || compositionInfo.f396133n.f395298f) {
                                }
                            } else {
                                list = listL;
                            }
                            FinderFeedReportObject finderFeedReportObject3 = this.f305890h.field_reportObject;
                            Integer numValueOf = finderFeedReportObject3 != null ? Integer.valueOf(finderFeedReportObject3.getEnterScene()) : null;
                            if (!((numValueOf != null && numValueOf.intValue() == 16) || (numValueOf != null && numValueOf.intValue() == 27))) {
                                ((o2) ((v) bv4.n0.c(v.class))).Ia(str3);
                            }
                        }
                        finderMediaReportObject2.setZipTime(oVarR.f338118f);
                        finderMediaReportObject2.setZipRetCode(oVarR.f338117e);
                        finderMediaReportObject2.setRemuxTime((int) jElapsedRealtime2);
                        finderMediaReportObject2.setRemuxRetCode(i26);
                        FinderFeedReportObject finderFeedReportObject4 = this.f305890h.field_reportObject;
                        if (finderFeedReportObject4 != null) {
                            finderFeedReportObject4.setMpError(i26);
                        }
                        s();
                        if (i26 < 0) {
                            boolean z18 = zIsLongVideo;
                            km2.e.i(this, "andr_Video_Compress_Fail", this.f305890h, 0, null, 12, null);
                            m().c().a(z18);
                            String string = q04Var2.getString(9);
                            if (string == null) {
                                string = UUID.randomUUID().toString();
                            }
                            o.d(string);
                            ((t2) ((a0) bv4.n0.c(a0.class))).aa(string);
                            eVar2.s("fail", z18, false, jElapsedRealtime2, str3);
                            Boolean bool2 = Boolean.FALSE;
                            lVar = new l(bool2, bool2);
                        } else {
                            z16 = zIsLongVideo;
                            q04Var = q04Var2;
                            str = str3;
                            m().c().d(jElapsedRealtime2, z16);
                            f16 = f19;
                        }
                    }
                    if (this.f305891i) {
                        m2.j(p(), "run2 canceled " + n(), null);
                        qm2.e.f338087a.s("cancel", z16, false, SystemClock.elapsedRealtime() - jElapsedRealtime, str);
                        lVar = new l(Boolean.FALSE, Boolean.TRUE);
                        break;
                    }
                    qm2.e eVar3 = qm2.e.f338087a;
                    eVar3.s("finish", z16, iIntValue == 3, SystemClock.elapsedRealtime() - jElapsedRealtime, str);
                    u((i18 + 1.0f) / arrayList.size());
                    if (zF) {
                        eVar3.c(this.f305890h, str);
                    }
                    FinderFeedReportObject finderFeedReportObject5 = this.f305890h.field_reportObject;
                    if (finderFeedReportObject5 != null) {
                        finderFeedReportObject5.setRemuxEndTime(kc.c());
                        finderFeedReportObject5.setRemuxType(iIntValue);
                    }
                    FinderItem finderItem2 = this.f305890h;
                    o.g(finderItem2, "finderItem");
                    LinkedList<q04> mediaList = finderItem2.getMediaList();
                    Iterator<T> it7 = mediaList.iterator();
                    while (true) {
                        if (!it7.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it7.next();
                        if (o.b(q04Var.getString(9), ((q04) next).getString(9))) {
                            break;
                        }
                    }
                    q04 q04Var3 = (q04) next;
                    if (q04Var3 != null) {
                        qm2.e eVar4 = qm2.e.f338087a;
                        eVar4.v(q04Var, str, q04Var3, f16, z16);
                        q04Var3.set(68, finderMediaReportObject2);
                        FinderMediaReportObject finderMediaReportObject3 = (FinderMediaReportObject) q04Var3.getCustom(68);
                        if (finderMediaReportObject3 != null) {
                            finderMediaReportObject3.setTarget(new FinderMediaReportInfo());
                        }
                        FinderMediaReportObject finderMediaReportObject4 = (FinderMediaReportObject) q04Var3.getCustom(68);
                        FinderMediaReportInfo target2 = finderMediaReportObject4 != null ? finderMediaReportObject4.getTarget() : null;
                        if (target2 != null) {
                            target2.setFileSize(q04Var3.getInteger(7));
                        }
                        FinderMediaReportObject finderMediaReportObject5 = (FinderMediaReportObject) q04Var3.getCustom(68);
                        if (finderMediaReportObject5 != null) {
                            FinderMediaReportObject finderMediaReportObject6 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            finderMediaReportObject5.setVideoFinalSize((finderMediaReportObject6 == null || (target = finderMediaReportObject6.getTarget()) == null) ? 0 : target.getFileSize());
                        }
                        FinderMediaReportObject finderMediaReportObject7 = (FinderMediaReportObject) q04Var3.getCustom(68);
                        if ((finderMediaReportObject7 != null ? finderMediaReportObject7.getCodecInfo() : null) == null && (finderMediaReportObject = (FinderMediaReportObject) q04Var3.getCustom(68)) != null) {
                            finderMediaReportObject.setCodecInfo((u72) q04Var3.getCustom(22));
                        }
                        x0 x0VarAa2 = ((f2) eVar4.i()).aa(str);
                        if (x0VarAa2 != null) {
                            long j16 = x0VarAa2.f219713d;
                            q04Var3.set(3, Integer.valueOf(fi5.d.b(j16 / 1000.0f)));
                            FinderMediaReportObject finderMediaReportObject8 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target3 = finderMediaReportObject8 != null ? finderMediaReportObject8.getTarget() : null;
                            if (target3 != null) {
                                target3.setVideoDuration((int) j16);
                            }
                            FinderMediaReportObject finderMediaReportObject9 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target4 = finderMediaReportObject9 != null ? finderMediaReportObject9.getTarget() : null;
                            if (target4 != null) {
                                target4.setWidth(x0VarAa2.f219710a);
                            }
                            FinderMediaReportObject finderMediaReportObject10 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target5 = finderMediaReportObject10 != null ? finderMediaReportObject10.getTarget() : null;
                            if (target5 != null) {
                                target5.setHeight(x0VarAa2.f219711b);
                            }
                            FinderMediaReportObject finderMediaReportObject11 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target6 = finderMediaReportObject11 != null ? finderMediaReportObject11.getTarget() : null;
                            if (target6 != null) {
                                target6.setVideoBitrate(x0VarAa2.f219714e);
                            }
                            FinderMediaReportObject finderMediaReportObject12 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target7 = finderMediaReportObject12 != null ? finderMediaReportObject12.getTarget() : null;
                            if (target7 != null) {
                                target7.setAudioBitrate(x0VarAa2.f219717h);
                            }
                            FinderMediaReportObject finderMediaReportObject13 = (FinderMediaReportObject) q04Var3.getCustom(68);
                            FinderMediaReportInfo target8 = finderMediaReportObject13 != null ? finderMediaReportObject13.getTarget() : null;
                            if (target8 != null) {
                                target8.setFps((int) x0VarAa2.f219712c);
                            }
                        }
                        m mVarC = bv4.n0.c(u.class);
                        o.f(mVarC, "getService(...)");
                        ib0.m mVar = (ib0.m) ((u) mVarC);
                        mVar.aa(str, f16, z16);
                        mVar.fa();
                        finderItem2.setMediaList(mediaList);
                    }
                    zIsLongVideo = z16;
                    i18 = i19;
                    it = it6;
                    listL = list;
                    objArr = null;
                    i16 = 0;
                    i17 = 1;
                }
                r();
                if (!((Boolean) lVar.f319907d).booleanValue()) {
                    gVarO = o(false, ((Boolean) lVar.f319908e).booleanValue());
                } else if (this.f305891i) {
                    m2.j(p(), "run3 canceled " + n(), null);
                    km2.e.i(this, "andr_Video_Compress_Fail", this.f305890h, 0, null, 12, null);
                    gVarO = o(false, true);
                } else {
                    ((ib0.m) ((u) bv4.n0.c(u.class))).getClass();
                    b0.f165476a.b();
                    gVarO = o(true, false);
                }
            }
        }
        l().dead();
        return gVarO;
    }

    public void k(z result, FinderItem finderObj) {
        o.g(result, "result");
        o.g(finderObj, "finderObj");
    }

    public abstract IListener l();

    public abstract y4 m();

    public long n() {
        return this.f305890h.getLocalId();
    }

    public abstract g o(boolean z16, boolean z17);

    public abstract String p();

    public void q() {
        km2.e.i(this, "andr_Video_Compress_Begin", this.f305890h, 0, null, 12, null);
    }

    public void r() {
        km2.e.i(this, "andr_Video_Compress_Suc", this.f305890h, 0, null, 12, null);
    }

    public abstract void s();

    public abstract void t();

    public final void u(float f16) {
        if (f16 > 1.0f) {
            f16 = 1.0f;
        }
        int i16 = (int) (45 * f16);
        m2.j(p(), "feed " + n() + " updateProgress  " + f16 + ", " + i16, null);
        FinderItem finderItem = this.f305890h;
        if (finderItem.getPostInfo().getInteger(4) < i16) {
            finderItem.getPostInfo().set(4, Integer.valueOf(i16));
            s();
        }
        FeedPostProgressEvent feedPostProgressEvent = new FeedPostProgressEvent();
        long jN = n();
        ha haVar = feedPostProgressEvent.f51597g;
        haVar.f213014a = jN;
        haVar.f213015b = finderItem.getPostInfo().getInteger(4);
        feedPostProgressEvent.e();
    }
}
