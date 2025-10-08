package dy3;

import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.autogen.events.FavoriteOperationEvent;
import com.tencent.mm.plugin.sns.model.f6;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.s5;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.storage.g1;
import com.tencent.mm.plugin.sns.storage.r2;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import dl.ba;
import dl.d4;
import gl.m;
import java.util.LinkedList;
import java.util.Map;
import mh4.f2;
import nt0.w1;
import pw3.x0;
import wq4.bm0;
import wq4.jl0;
import wq4.lm0;
import wq4.q64;
import wq4.q84;
import wq4.tl0;
import wq4.ux6;
import wq4.zk0;

/* loaded from: classes4.dex */
public abstract class a {
    public static boolean a(DoFavoriteEvent doFavoriteEvent, SnsInfo snsInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (doFavoriteEvent == null || x8.K0(str)) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or media id is null", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (snsInfo == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        q84 q84VarD = s5.d(snsInfo, str);
        if (q84VarD == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, mediaObj is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        String str2 = String.format("%s#%s", x0.t0(snsInfo.field_snsId), str);
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        zk0 zk0Var = new zk0();
        m2.j("MicroMsg.Sns.GetFavDataSource", "fav sns image, from %s", snsInfo.getUserName());
        bm0Var.e(snsInfo.getUserName());
        bm0Var.j(w1.s());
        bm0Var.g(2);
        bm0Var.c(snsInfo.getCreateTime() * 1000);
        bm0Var.d(snsInfo.getSnsId() + "");
        bm0Var.i(str2);
        zk0Var.j0(str2);
        zk0Var.V = i1.l(q84VarD);
        if (snsInfo.getTimeLine() != null) {
            zk0Var.c0(snsInfo.getTimeLine().canvasInfo);
            if (!x8.K0(snsInfo.getTimeLine().canvasInfo)) {
                Map mapC = da.c(snsInfo.getTimeLine().canvasInfo, m.COL_ADXML, null);
                if (mapC.size() > 0) {
                    String str3 = (String) mapC.get(".adxml.adCanvasInfo.shareTitle");
                    if (str3 == null) {
                        str3 = "";
                    }
                    zk0Var.R0(str3);
                    String str4 = (String) mapC.get(".adxml.adCanvasInfo.shareDesc");
                    zk0Var.p0(str4 != null ? str4 : "");
                }
            }
        }
        h(zk0Var, snsInfo);
        String str5 = f6.d(l4.ga(), q84VarD.f408099d) + x0.W(q84VarD);
        if (!w6.k(zk0Var.V) && snsInfo.getUserName().endsWith(l4.lb())) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, mediaObj is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (w6.k(str5)) {
            zk0Var.W = str5;
        } else {
            zk0Var.B0(true);
            zk0Var.s0(q84VarD.f408104i);
            lm0 lm0Var = new lm0();
            lm0Var.p(q84VarD.f408104i);
            tl0Var.s(lm0Var);
        }
        zk0Var.k0(2);
        tl0Var.f410838f.add(zk0Var);
        tl0Var.o(bm0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212557a = tl0Var;
        d4Var.f212559c = 2;
        SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return true;
    }

    public static boolean b(DoFavoriteEvent doFavoriteEvent, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (doFavoriteEvent == null || r2.f(str) || i16 < 0) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or position errro", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (l4.Fd()) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cau;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        q84 q84VarC = s5.c(snsInfoJ1, i16);
        if (q84VarC != null) {
            boolean zA = a(doFavoriteEvent, snsInfoJ1, q84VarC.f408099d);
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return zA;
        }
        m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, media obj is null", null);
        doFavoriteEvent.f51437g.f212568l = R.string.cad;
        SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return false;
    }

    public static boolean c(DoFavoriteEvent doFavoriteEvent, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        SnsMethodCalculate.markStartTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        boolean zG = false;
        if (doFavoriteEvent == null || !r2.h(str2) || str == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or url is null", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        } else {
            boolean zFd = l4.Fd();
            d4 d4Var = doFavoriteEvent.f51437g;
            if (zFd) {
                m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
                d4Var.f212568l = R.string.cau;
                SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            } else {
                SnsInfo snsInfoB = g1.b(str2);
                if (snsInfoB == null) {
                    m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
                    d4Var.f212568l = R.string.cad;
                    SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                } else if (snsInfoB.getTimeLine().ContentObj == null || snsInfoB.getTimeLine().ContentObj.f408747e != 26) {
                    q84 q84VarC = s5.c(snsInfoB, 0);
                    String str3 = String.format("%s#%s", x0.t0(snsInfoB.field_snsId), q84VarC != null ? q84VarC.f408099d : "0");
                    tl0 tl0Var = new tl0();
                    bm0 bm0Var = new bm0();
                    m2.j("MicroMsg.Sns.GetFavDataSource", "fav sns url, from %s", snsInfoB.getUserName());
                    bm0Var.e(snsInfoB.getUserName());
                    bm0Var.j(w1.s());
                    bm0Var.g(2);
                    bm0Var.c(snsInfoB.getCreateTime() * 1000);
                    bm0Var.d(snsInfoB.getSnsId() + "");
                    bm0Var.i(str3);
                    bm0Var.f(str);
                    zk0 zk0Var = new zk0();
                    zk0Var.j0(str3);
                    zG = true;
                    if (q84VarC != null) {
                        String str4 = f6.d(l4.ga(), q84VarC.f408099d) + x0.W(q84VarC);
                        if (w6.k(str4)) {
                            zk0Var.W = str4;
                        } else {
                            zk0Var.B0(true);
                            zk0Var.s0(q84VarC.f408104i);
                            lm0 lm0Var = new lm0();
                            lm0Var.p(q84VarC.f408104i);
                            tl0Var.s(lm0Var);
                        }
                    } else {
                        zk0Var.B0(true);
                    }
                    zk0Var.k0(5);
                    TimeLineObject timeLine = snsInfoB.getTimeLine();
                    zk0Var.R0(timeLine.ContentObj.f408748f);
                    zk0Var.p0(timeLine.ContentObj.f408746d);
                    zk0Var.c0(timeLine.canvasInfo);
                    if (!x8.K0(timeLine.canvasInfo)) {
                        Map mapC = da.c(timeLine.canvasInfo, m.COL_ADXML, null);
                        if (mapC.size() > 0) {
                            String str5 = (String) mapC.get(".adxml.adCanvasInfo.shareTitle");
                            if (str5 == null) {
                                str5 = "";
                            }
                            zk0Var.R0(str5);
                            String str6 = (String) mapC.get(".adxml.adCanvasInfo.shareDesc");
                            zk0Var.p0(str6 != null ? str6 : "");
                        }
                    }
                    i(zk0Var, timeLine);
                    zk0Var.A0(true);
                    tl0Var.f410838f.add(zk0Var);
                    lm0 lm0Var2 = new lm0();
                    lm0Var2.f404228q = timeLine.contentattr;
                    lm0Var2.f404229r = true;
                    lm0Var2.r(zk0Var.f416077d);
                    ux6 ux6Var = timeLine.webSearchInfo;
                    if (ux6Var != null && !x8.K0(ux6Var.f412057d)) {
                        f2 f2Var = new f2();
                        ux6 ux6Var2 = timeLine.webSearchInfo;
                        f2Var.f305129b = ux6Var2.f412057d;
                        f2Var.f305130c = ux6Var2.f412058e;
                        f2Var.f305131d = ux6Var2.f412059f;
                        f2Var.f305132e = ux6Var2.f412060g;
                        f2Var.f305133f = ux6Var2.f412061h;
                        f2Var.f305134g = ux6Var2.f412063m;
                        f2Var.f305135h = ux6Var2.f412064n;
                        f2Var.f305136i = ux6Var2.f412065o;
                        f2Var.f305137j = ux6Var2.f412066p;
                        f2Var.f305138k = ux6Var2.f412067q;
                        f2Var.f305139l = ux6Var2.f412068r;
                        f2Var.f305140m = ux6Var2.f412069s;
                        f2Var.f305141n = ux6Var2.f412070t;
                        f2Var.f305142o = ux6Var2.f412062i;
                        f2Var.f305143p = ux6Var2.f412071u;
                        f2Var.f305144q = ux6Var2.f412072v;
                        f2Var.f305145r = ux6Var2.f412073w;
                        f2Var.f305146s = ux6Var2.f412074x;
                        f2Var.f305147t = ux6Var2.f412075y;
                        f2Var.f305148u = ux6Var2.f412076z;
                        StringBuilder sb6 = new StringBuilder();
                        f2Var.c(sb6, null, null, null, 0, 0);
                        lm0Var2.s(sb6.toString());
                    }
                    tl0Var.s(lm0Var2);
                    SnsMethodCalculate.markStartTimeMs("fillMpMsgItem", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                    q64 q64Var = timeLine.ContentObj.f408753n;
                    if (q64Var == null || q64Var.f408056d == -1) {
                        SnsMethodCalculate.markEndTimeMs("fillMpMsgItem", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                    } else {
                        jl0 jl0Var = new jl0();
                        tl0Var.j(jl0Var);
                        jl0Var.f402504e = timeLine.ContentObj.f408753n.f408057e;
                        jl0Var.f402503d = q64Var.f408056d;
                        jl0Var.f402517u = q64Var.f408066q;
                        jl0Var.f402507h = q64Var.f408061i;
                        jl0Var.f402508i = q64Var.f408062m;
                        jl0Var.f402512p = q64Var.f408064o;
                        jl0Var.f402509m = q64Var.f408063n;
                        jl0Var.f402505f = q64Var.f408059g;
                        jl0Var.f402506g = q64Var.f408060h;
                        jl0Var.f402510n = timeLine.publicUserName;
                        jl0Var.f402511o = timeLine.sourceNickName;
                        jl0Var.f402514r = q64Var.f408065p;
                        lm0Var2.j(q64Var.f408058f);
                        SnsMethodCalculate.markEndTimeMs("fillMpMsgItem", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                    }
                    tl0Var.o(bm0Var);
                    d4Var.f212557a = tl0Var;
                    d4Var.f212561e = timeLine.ContentObj.f408748f;
                    d4Var.f212559c = 5;
                    SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                } else {
                    zG = g(doFavoriteEvent, str2);
                    SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
                }
            }
        }
        SnsMethodCalculate.markEndTimeMs("fillEventInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return zG;
    }

    public static boolean d(DoFavoriteEvent doFavoriteEvent, SnsInfo snsInfo, String str) {
        SnsMethodCalculate.markStartTimeMs("fillEventInfoImg", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (doFavoriteEvent == null || str == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or position errro", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventInfoImg", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (l4.Fd()) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cau;
            SnsMethodCalculate.markEndTimeMs("fillEventInfoImg", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (snsInfo != null) {
            boolean zA = a(doFavoriteEvent, snsInfo, str);
            SnsMethodCalculate.markEndTimeMs("fillEventInfoImg", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return zA;
        }
        m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
        doFavoriteEvent.f51437g.f212568l = R.string.cad;
        SnsMethodCalculate.markEndTimeMs("fillEventInfoImg", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:138:0x0110  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean e(com.tencent.mm.autogen.events.DoFavoriteEvent r18, com.tencent.mm.plugin.sns.storage.SnsInfo r19) {
        /*
            Method dump skipped, instructions count: 735
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dy3.a.e(com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.plugin.sns.storage.SnsInfo):boolean");
    }

    public static boolean f(DoFavoriteEvent doFavoriteEvent, String str, CharSequence charSequence) {
        SnsMethodCalculate.markStartTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (doFavoriteEvent == null || r2.f(str) || charSequence == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or text is null", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (l4.Fd()) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cau;
            SnsMethodCalculate.markEndTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        SnsInfo snsInfoJ1 = l4.ic().J1(str);
        if (snsInfoJ1 == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        long j16 = snsInfoJ1.field_snsId;
        if (0 == j16) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo.field_snsId is 0", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cab;
            SnsMethodCalculate.markEndTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        String str2 = String.format("%s#0", x0.t0(j16));
        tl0 tl0Var = new tl0();
        bm0 bm0Var = new bm0();
        m2.j("MicroMsg.Sns.GetFavDataSource", "fav sns text, from %s", snsInfoJ1.getUserName());
        bm0Var.e(snsInfoJ1.getUserName());
        bm0Var.j(w1.s());
        bm0Var.g(2);
        bm0Var.c(snsInfoJ1.getCreateTime() * 1000);
        bm0Var.d(snsInfoJ1.getSnsId() + "");
        bm0Var.i(str2);
        tl0Var.o(bm0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        d4Var.f212557a = tl0Var;
        d4Var.f212561e = charSequence.toString();
        doFavoriteEvent.f51437g.f212559c = 1;
        SnsMethodCalculate.markEndTimeMs("fillEventInfoText", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return true;
    }

    public static boolean g(DoFavoriteEvent doFavoriteEvent, String str) {
        LinkedList linkedList;
        SnsMethodCalculate.markStartTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (doFavoriteEvent == null || !r2.h(str)) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, event is null or snsId error or url is null", null);
            if (doFavoriteEvent != null) {
                doFavoriteEvent.f51437g.f212568l = R.string.cac;
            }
            SnsMethodCalculate.markEndTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        if (l4.Fd()) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, sns core is invalid", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cau;
            SnsMethodCalculate.markEndTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        SnsInfo snsInfoB = g1.b(str);
        if (snsInfoB == null) {
            m2.s("MicroMsg.Sns.GetFavDataSource", "fill favorite event fail, snsInfo is null", null);
            doFavoriteEvent.f51437g.f212568l = R.string.cad;
            SnsMethodCalculate.markEndTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        q84 q84VarC = s5.c(snsInfoB, 0);
        String str2 = String.format("%s#%s", x0.t0(snsInfoB.field_snsId), q84VarC != null ? q84VarC.f408099d : "0");
        bm0 bm0Var = new bm0();
        TimeLineObject timeLine = snsInfoB.getTimeLine();
        if (timeLine == null) {
            m2.j("MicroMsg.Sns.GetFavDataSource", "fav NoteLink, tlObj is null , return", null);
            SnsMethodCalculate.markEndTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
            return false;
        }
        m2.j("MicroMsg.Sns.GetFavDataSource", "fav NoteLink, from %s", snsInfoB.getUserName());
        bm0Var.e(snsInfoB.getUserName());
        bm0Var.j(w1.s());
        bm0Var.g(2);
        bm0Var.c(snsInfoB.getCreateTime() * 1000);
        bm0Var.d(snsInfoB.getSnsId() + "");
        bm0Var.i(str2);
        FavoriteOperationEvent favoriteOperationEvent = new FavoriteOperationEvent();
        ba baVar = favoriteOperationEvent.f51591g;
        baVar.f212390a = 30;
        baVar.f212402m = 4;
        baVar.f212392c = timeLine.ContentObj.f408752m;
        favoriteOperationEvent.e();
        baVar.f212393d.o(bm0Var);
        d4 d4Var = doFavoriteEvent.f51437g;
        tl0 tl0Var = baVar.f212393d;
        d4Var.f212557a = tl0Var;
        if (tl0Var != null && (linkedList = tl0Var.f410838f) != null) {
            for (int i16 = 0; i16 < linkedList.size(); i16++) {
                zk0 zk0Var = (zk0) linkedList.get(i16);
                if (zk0Var != null) {
                    zk0Var.A0(true);
                    zk0Var.B0(true);
                }
            }
        }
        String str3 = timeLine.ContentObj.f408748f;
        d4 d4Var2 = doFavoriteEvent.f51437g;
        d4Var2.f212561e = str3;
        d4Var2.f212559c = 18;
        SnsMethodCalculate.markEndTimeMs("fillEventNoteLinkInfo", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        return true;
    }

    public static void h(zk0 zk0Var, SnsInfo snsInfo) {
        SnsMethodCalculate.markStartTimeMs("fillFavData", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (zk0Var != null && snsInfo != null) {
            i(zk0Var, snsInfo.getTimeLine());
        }
        SnsMethodCalculate.markEndTimeMs("fillFavData", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
    }

    public static void i(zk0 zk0Var, TimeLineObject timeLineObject) {
        SnsMethodCalculate.markStartTimeMs("fillFavData", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
        if (zk0Var != null && timeLineObject != null && !x8.K0(timeLineObject.statExtStr)) {
            zk0Var.K0(timeLineObject.statExtStr);
        }
        SnsMethodCalculate.markEndTimeMs("fillFavData", "com.tencent.mm.plugin.sns.transmit.GetFavDataSource");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x018b  */
    /* JADX WARN: Removed duplicated region for block: B:94:0x0134  */
    /* JADX WARN: Removed duplicated region for block: B:97:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x015d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static boolean j(com.tencent.mm.autogen.events.DoFavoriteEvent r16, com.tencent.mm.plugin.sns.storage.SnsInfo r17, wq4.q84 r18, com.tencent.mm.protocal.protobuf.TimeLineObject r19, wq4.rh4 r20, java.lang.String r21) {
        /*
            Method dump skipped, instructions count: 424
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dy3.a.j(com.tencent.mm.autogen.events.DoFavoriteEvent, com.tencent.mm.plugin.sns.storage.SnsInfo, wq4.q84, com.tencent.mm.protocal.protobuf.TimeLineObject, wq4.rh4, java.lang.String):boolean");
    }
}
