package com.tencent.mm.plugin.sns.model;

import android.content.Context;
import android.os.SystemClock;
import android.util.Base64;
import com.tencent.midas.comm.log.util.APLogFileUtil;
import com.tencent.mm.autogen.mmdata.rpt.SnsUploadReportStruct;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.protocal.protobuf.SnsObject;
import com.tencent.mm.protocal.protobuf.TimeLineObject;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.lang.ref.WeakReference;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import wq4.cx5;
import wq4.d06;
import wq4.e74;
import wq4.gw5;
import wq4.i24;
import wq4.ix5;
import wq4.j14;
import wq4.ly5;
import wq4.mv5;
import wq4.nh5;
import wq4.oh5;
import wq4.q84;
import wq4.qr5;
import wq4.r50;
import wq4.r84;
import wq4.s12;
import wq4.s84;
import wq4.t26;
import wq4.t84;
import wq4.um2;
import wq4.ux6;
import wq4.xd0;
import wq4.xp4;

/* loaded from: classes4.dex */
public class h8 {

    /* renamed from: p */
    public static final Pattern f154458p = Pattern.compile("(\n){3,}");

    /* renamed from: a */
    public List f154459a;

    /* renamed from: b */
    public final int f154460b;

    /* renamed from: c */
    public int f154461c;

    /* renamed from: d */
    public LinkedList f154462d;

    /* renamed from: e */
    public final LinkedList f154463e;

    /* renamed from: f */
    public final TimeLineObject f154464f;

    /* renamed from: g */
    public final r84 f154465g;

    /* renamed from: h */
    public final SnsInfo f154466h;

    /* renamed from: i */
    public final SnsObject f154467i;

    /* renamed from: j */
    public final wq4.q1 f154468j;

    /* renamed from: k */
    public e74 f154469k;

    /* renamed from: l */
    public ux6 f154470l;

    /* renamed from: m */
    public int f154471m;

    /* renamed from: n */
    public String f154472n;

    /* renamed from: o */
    public final WeakReference f154473o;

    public h8(int i16, Context context) {
        TimeLineObject timeLineObjectH = tv0.y.h();
        this.f154464f = timeLineObjectH;
        r84 r84Var = new r84();
        this.f154465g = r84Var;
        SnsInfo snsInfo = new SnsInfo();
        this.f154466h = snsInfo;
        this.f154467i = null;
        SnsMethodCalculate.markStartTimeMs("createAction", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        wq4.q1 q1Var = new wq4.q1();
        q1Var.f407899m = new wq4.m1();
        q1Var.f407901o = new wq4.l7();
        q1Var.f407902p = new wq4.f8();
        SnsMethodCalculate.markEndTimeMs("createAction", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154468j = q1Var;
        new t26();
        this.f154469k = new e74();
        this.f154470l = null;
        this.f154471m = 1;
        this.f154472n = "";
        String strLb = l4.lb();
        this.f154460b = i16;
        timeLineObjectH.ContentObj.f408747e = i16;
        if (context != null) {
            this.f154473o = new WeakReference(context);
        }
        timeLineObjectH.Privated = 0;
        timeLineObjectH.UserName = strLb;
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l4.lb());
        sb6.append("");
        boolean z16 = x8.f182599a;
        sb6.append(SystemClock.elapsedRealtime());
        sb6.append(System.currentTimeMillis());
        r84Var.f408858g = rj.k.g(sb6.toString().getBytes());
        r84Var.f408855d = 0;
        r84Var.f408856e = 0;
        r84Var.f408857f = 0;
        r84Var.f408861m = 0;
        r84Var.f408862n = 0;
        r84Var.f408864p = 0;
        r84Var.f408866r = 0;
        SnsMethodCalculate.markStartTimeMs("initSnsObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsObject snsObject = new SnsObject();
        snsObject.Id = 0L;
        snsObject.CreateTime = 0;
        snsObject.LikeFlag = 0;
        snsObject.Username = l4.lb();
        snsObject.LikeUserList = new LinkedList<>();
        snsObject.LikeCount = 0;
        snsObject.LikeUserListCount = 0;
        snsObject.WithUserList = new LinkedList<>();
        snsObject.WithUserCount = 0;
        snsObject.WithUserListCount = 0;
        snsObject.CommentUserList = new LinkedList<>();
        snsObject.CommentCount = 0;
        snsObject.CommentUserListCount = 0;
        snsObject.ExtFlag = 1;
        snsObject.LikeFlag = 0;
        snsObject.NoChange = 0;
        nh5 nh5Var = new nh5();
        nh5Var.d(new byte[0]);
        snsObject.ObjectDesc = nh5Var;
        SnsMethodCalculate.markEndTimeMs("initSnsObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154467i = snsObject;
        snsInfo.setPostWaiting();
        snsInfo.setCreateTime((int) (System.currentTimeMillis() / 1000));
        snsInfo.setTypeFlag(i16);
        snsInfo.setUserName(strLb);
        snsInfo.setPravited(0);
        snsInfo.setStringSeq("0000099999999999999999999");
        snsInfo.addSourceFlag(2);
        snsInfo.setExtFlag();
        if (i16 == 1 || i16 == 2) {
            snsInfo.addSourceFlag(4);
        }
        if (i16 == 7) {
            snsInfo.removeSourceFlag(2);
        }
        LinkedList linkedList = new LinkedList();
        this.f154463e = linkedList;
        r84Var.f408865q = linkedList;
        Iterator it = linkedList.iterator();
        while (it.hasNext()) {
            long jLongValue = ((Long) it.next()).longValue();
            gw5 gw5Var = new gw5();
            gw5Var.f400346d = jLongValue;
            this.f154467i.GroupList.add(gw5Var);
        }
        this.f154467i.GroupCount = this.f154463e.size();
    }

    public h8 A(i24 i24Var) {
        SnsMethodCalculate.markStartTimeMs("setLocation", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (i24Var == null) {
            SnsMethodCalculate.markEndTimeMs("setLocation", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return this;
        }
        this.f154464f.Location = i24Var;
        SnsMethodCalculate.markEndTimeMs("setLocation", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 B(String str) {
        SnsMethodCalculate.markStartTimeMs("setObjDesc", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.ContentObj.f408746d = str;
        SnsMethodCalculate.markEndTimeMs("setObjDesc", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 C(String str) {
        SnsMethodCalculate.markStartTimeMs("setObjTitle", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.ContentObj.f408748f = str;
        SnsMethodCalculate.markEndTimeMs("setObjTitle", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 D(String str) {
        SnsMethodCalculate.markStartTimeMs("setObjUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.ContentObj.f408749g = str;
        SnsMethodCalculate.markEndTimeMs("setObjUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 E(int i16, String str) {
        SnsMethodCalculate.markStartTimeMs("setOpenSdkInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154471m = i16;
        this.f154472n = str;
        SnsMethodCalculate.markEndTimeMs("setOpenSdkInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public void F(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPostFrom", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154465g.f408864p = i16;
        SnsMethodCalculate.markEndTimeMs("setPostFrom", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public h8 G(int i16) {
        SnsMethodCalculate.markStartTimeMs("setPrivated", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154461c = i16;
        this.f154465g.f408857f = i16;
        this.f154464f.Privated = i16;
        if (i16 > 0) {
            SnsInfo snsInfo = this.f154466h;
            snsInfo.setPravited(i16);
            snsInfo.setLocalPrivate();
            snsInfo.removeSourceFlag(2);
            snsInfo.unSetExtFlag();
        }
        SnsMethodCalculate.markEndTimeMs("setPrivated", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public void H(String str) {
        SnsMethodCalculate.markStartTimeMs("setPublisherId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154465g.f408873y = str;
        SnsMethodCalculate.markEndTimeMs("setPublisherId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public h8 I(String str) {
        SnsMethodCalculate.markStartTimeMs("setSdkAppName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        TimeLineObject timeLineObject = this.f154464f;
        wq4.d8 d8Var = timeLineObject.AppInfo;
        if (d8Var == null) {
            d8Var = new wq4.d8();
        }
        d8Var.f397211f = str;
        timeLineObject.AppInfo = d8Var;
        SnsMethodCalculate.markEndTimeMs("setSdkAppName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 J(String str) {
        SnsMethodCalculate.markStartTimeMs("setSdkId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        TimeLineObject timeLineObject = this.f154464f;
        wq4.d8 d8Var = timeLineObject.AppInfo;
        if (d8Var == null) {
            d8Var = new wq4.d8();
        }
        d8Var.f397209d = str;
        timeLineObject.AppInfo = d8Var;
        SnsMethodCalculate.markEndTimeMs("setSdkId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public void K(String str) {
        SnsMethodCalculate.markStartTimeMs("setSessionId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154465g.A = str;
        SnsMethodCalculate.markEndTimeMs("setSessionId", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public void L(tv0.h hVar) {
        String strEncodeToString;
        SnsMethodCalculate.markStartTimeMs("setShareFinderLive", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (hVar != null) {
            s12 s12VarB = hVar.b();
            r50 r50Var = this.f154464f.ContentObj;
            r50Var.f408758s = s12VarB;
            SnsMethodCalculate.markStartTimeMs("genShareInfoForLive", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            try {
                qr5 qr5Var = new qr5();
                qr5Var.f408469e = 1;
                qr5Var.f408468d = s12VarB.getString(41);
                qr5Var.f408470f = ah0.v.Y(s12VarB.getString(2));
                strEncodeToString = Base64.encodeToString(qr5Var.toByteArray(), 2);
                SnsMethodCalculate.markEndTimeMs("genShareInfoForLive", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadPackHelper", e16, "genShareInfoForLive failed", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("genShareInfoForLive", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                strEncodeToString = "";
            }
            r50Var.D = strEncodeToString;
        }
        SnsMethodCalculate.markEndTimeMs("setShareFinderLive", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public void M(tv0.k kVar) {
        String strEncodeToString;
        SnsMethodCalculate.markStartTimeMs("setShareFinderObject", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (kVar != null) {
            um2 um2Var = kVar.f367127a;
            r50 r50Var = this.f154464f.ContentObj;
            r50Var.f408754o = um2Var;
            SnsMethodCalculate.markStartTimeMs("genShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            try {
                qr5 qr5Var = new qr5();
                qr5Var.f408469e = 2;
                qr5Var.f408468d = um2Var.getString(27);
                qr5Var.f408470f = ah0.v.Y(um2Var.getString(0));
                strEncodeToString = Base64.encodeToString(qr5Var.toByteArray(), 2);
                SnsMethodCalculate.markEndTimeMs("genShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            } catch (IOException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadPackHelper", e16, "genShareInfoForLive failed", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("genShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                strEncodeToString = "";
            }
            r50Var.D = strEncodeToString;
        }
        SnsMethodCalculate.markEndTimeMs("setShareFinderObject", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public h8 N(int i16) {
        SnsMethodCalculate.markStartTimeMs("setShareSources", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154465g.f408866r = i16;
        SnsMethodCalculate.markEndTimeMs("setShareSources", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public void O(String str, String str2, String str3, int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setSnsPostOperation", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        cx5 cx5Var = new cx5();
        cx5Var.f396865d = str;
        cx5Var.f396866e = str2;
        cx5Var.f396867f = str3;
        cx5Var.f396868g = i16;
        cx5Var.f396869h = i17;
        this.f154465g.f408872x = cx5Var;
        SnsMethodCalculate.markEndTimeMs("setSnsPostOperation", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public h8 P(String str) {
        SnsMethodCalculate.markStartTimeMs("setSourceNickName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f154464f.sourceNickName = str;
        SnsMethodCalculate.markEndTimeMs("setSourceNickName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 Q(String str) {
        SnsMethodCalculate.markStartTimeMs("setSourceUserName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        boolean z16 = x8.f182599a;
        if (str == null) {
            str = "";
        }
        this.f154464f.sourceUserName = str;
        SnsMethodCalculate.markEndTimeMs("setSourceUserName", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 R(String str) {
        SnsMethodCalculate.markStartTimeMs("setStaticData", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.statisticsData = str;
        this.f154468j.f407899m.f404579e = str;
        SnsMethodCalculate.markEndTimeMs("setStaticData", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 S(int i16) {
        SnsMethodCalculate.markStartTimeMs("setSyncFlag", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154465g.f408856e = i16;
        SnsMethodCalculate.markEndTimeMs("setSyncFlag", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 T(String str, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("setThirdAppMsg", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        wq4.q1 q1Var = this.f154468j;
        wq4.m1 m1Var = q1Var.f407899m;
        if (x8.K0(str)) {
            str = "";
        }
        m1Var.f404578d = str;
        wq4.m1 m1Var2 = q1Var.f407899m;
        if (x8.K0(str2)) {
            str2 = "";
        }
        m1Var2.f404580f = str2;
        wq4.m1 m1Var3 = q1Var.f407899m;
        if (x8.K0(str3)) {
            str3 = "";
        }
        m1Var3.f404581g = str3;
        SnsMethodCalculate.markEndTimeMs("setThirdAppMsg", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 U(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("setTwitterInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        r84 r84Var = this.f154465g;
        r84Var.f408868t = str;
        r84Var.f408869u = str2;
        SnsMethodCalculate.markEndTimeMs("setTwitterInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public void V(List list) throws Throwable {
        String str;
        String str2;
        s84 s84Var;
        int i16;
        int i17;
        h8 h8Var = this;
        String str3 = "setUploadList";
        String str4 = "com.tencent.mm.plugin.sns.model.UploadPackHelper";
        SnsMethodCalculate.markStartTimeMs("setUploadList", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "setUploadList: elements size=%d", Integer.valueOf(list.size()));
        h8Var.f154459a = list;
        List<pw3.u0> listO2 = l4.mc().o2(h8Var.f154459a);
        LinkedList linkedList = new LinkedList();
        if (listO2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "setUploadList: elements list null", null);
            SnsMethodCalculate.markEndTimeMs("setUploadList", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return;
        }
        int i18 = 0;
        int i19 = 0;
        for (pw3.u0 u0Var : listO2) {
            j14 j14Var = new j14();
            j14Var.f402033d = u0Var.f331570f;
            linkedList.add(j14Var);
            g6.f154420a.a(String.valueOf(j14Var.f402033d), u0Var.f331581q);
            if (u0Var.f331585u != null) {
                i19++;
            }
        }
        lp1.g.f299044a.i("SnsPublishProcess", "is_have_goods_btn", Integer.valueOf(i19));
        r84 r84Var = h8Var.f154465g;
        r84Var.f408859h = linkedList;
        Iterator it = listO2.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            TimeLineObject timeLineObject = h8Var.f154464f;
            if (!zHasNext) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "setUploadList: MediaObjList size=%d, postinfo LocalMediaId size=%d", Integer.valueOf(timeLineObject.ContentObj.f408750h.size()), Integer.valueOf(r84Var.f408859h.size()));
                SnsMethodCalculate.markEndTimeMs(str3, str4);
                return;
            }
            pw3.u0 u0Var2 = (pw3.u0) it.next();
            s84 s84Var2 = new s84();
            s84Var2.f409682e = 0.0f;
            s84Var2.f409681d = 0.0f;
            s84Var2.f409683f = 0.0f;
            int i26 = u0Var2.f331572h;
            if (i26 > 0 && (i16 = u0Var2.f331571g) > 0 && (i17 = u0Var2.f331573i) > 0) {
                s84Var2.f409682e = i26;
                s84Var2.f409681d = i16;
                s84Var2.f409683f = i17;
            }
            q84 q84VarF = tv0.y.f("Locall_path" + u0Var2.f331570f, u0Var2.f331569e, "", "", 0, 0, h8Var.f154461c, "", s84Var2, u0Var2.f331582r, u0Var2.f331585u, null, u0Var2.f331586v);
            pw3.u0 u0Var3 = u0Var2.f331583s;
            if (u0Var3 != null) {
                str = str3;
                str2 = str4;
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "livePhotoElement != null >> path: %s thumbPath: %s\uff0cfileSize: %d, height: %d, width: %d coverTimeStamps: %d", u0Var3.f331565a, u0Var3.f331577m, Integer.valueOf(u0Var3.f331573i), Integer.valueOf(u0Var3.f331572h), Integer.valueOf(u0Var3.f331571g), Long.valueOf(u0Var3.f331584t));
                q84 q84VarE = tv0.y.e();
                if (u0Var3.f331572h <= 0 || u0Var3.f331571g <= 0 || u0Var3.f331573i <= 0) {
                    s84Var = null;
                } else {
                    s84Var = new s84();
                    s84Var.f409682e = u0Var3.f331572h;
                    s84Var.f409681d = u0Var3.f331571g;
                    s84Var.f409683f = u0Var3.f331573i;
                }
                q84VarE.f408099d = "Locall_path" + u0Var3.f331570f;
                q84VarE.f408109p = s84Var;
                q84VarE.f408116s = u0Var3.f331570f;
                q84VarE.Z = u0Var3.f331584t;
                q84VarF.X = q84VarE;
            } else {
                str = str3;
                str2 = str4;
            }
            q84VarF.Y = i18;
            timeLineObject.ContentObj.f408750h.add(q84VarF);
            i18++;
            str3 = str;
            str4 = str2;
            h8Var = this;
        }
    }

    public h8 W(int i16) {
        SnsMethodCalculate.markStartTimeMs("setVisibilityLabel", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "setVisibilityLabel %d", Integer.valueOf(i16));
        SnsObject snsObject = this.f154467i;
        snsObject.ExtFlag = i16 | snsObject.ExtFlag;
        SnsMethodCalculate.markEndTimeMs("setVisibilityLabel", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 X(LinkedList linkedList) {
        SnsObject snsObject;
        SnsMethodCalculate.markStartTimeMs("setWithList", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154462d = linkedList;
        this.f154465g.f408860i = linkedList;
        Iterator it = linkedList.iterator();
        while (true) {
            boolean zHasNext = it.hasNext();
            snsObject = this.f154467i;
            if (!zHasNext) {
                break;
            }
            ly5 ly5Var = (ly5) it.next();
            mv5 mv5Var = new mv5();
            mv5Var.f405204d = ly5Var.f404517d;
            snsObject.WithUserList.add(mv5Var);
            if (j4.a()) {
                oh5 oh5Var = new oh5();
                oh5Var.c(mv5Var.f405204d);
                snsObject.WithTaList.add(oh5Var);
                snsObject.NewWithTaList.add(mv5Var);
            }
        }
        if (j4.a() && snsObject.NewWithTaListCount != this.f154462d.size()) {
            snsObject.NewWithTaListCount = this.f154462d.size();
        }
        snsObject.WithUserCount = this.f154462d.size();
        snsObject.WithUserListCount = this.f154462d.size();
        SnsMethodCalculate.markEndTimeMs("setWithList", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public boolean a(String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        String str3 = l4.ma() + rj.k.g(str.getBytes());
        h(str3);
        com.tencent.mm.vfs.w6.c(str, str3);
        q84 q84VarN = n("", 2, str3);
        if (q84VarN == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "share img o.imagePath is null!", null);
            SnsMethodCalculate.markEndTimeMs("addImageMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return false;
        }
        q84VarN.f408101f = str2;
        if (x8.K0(q84VarN.f408108o)) {
            q84VarN.f408108o = str2;
        }
        this.f154464f.ContentObj.f408750h.add(q84VarN);
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarN.f408116s;
        this.f154465g.f408859h.add(j14Var);
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return true;
    }

    public boolean b(String str, String str2, String str3, int i16, String str4) {
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarO = o("", 2, str, str2);
        q84VarO.f408101f = str3;
        if (i16 > 0) {
            q84VarO.f408122v = i16;
        }
        if (!x8.K0(str4)) {
            q84VarO.f408120u = str4;
        }
        this.f154464f.ContentObj.f408750h.add(q84VarO);
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return true;
    }

    public boolean c(byte[] bArr, String str, String str2) {
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        boolean zD = d(bArr, str, str2, -1, "");
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return zD;
    }

    public boolean d(byte[] bArr, String str, String str2, int i16, String str3) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarM = m("", 2, bArr);
        if (q84VarM == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "share img o.data is null!", null);
            SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return false;
        }
        q84VarM.f408101f = str;
        if (i16 > 0) {
            q84VarM.f408122v = i16;
        }
        if (!x8.K0(str3)) {
            q84VarM.f408120u = str3;
        }
        if (!x8.K0(str2)) {
            q84VarM.f408108o = str2;
        }
        if (!x8.K0(str)) {
            q84VarM.f408101f = str;
        }
        this.f154464f.ContentObj.f408750h.add(q84VarM);
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarM.f408116s;
        this.f154465g.f408859h.add(j14Var);
        SnsMethodCalculate.markEndTimeMs("addImageMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return true;
    }

    public boolean e(byte[] bArr, String str, String str2, String str3, int i16, String str4, String str5, String str6, String str7, String str8) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("addMVMediaObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarM = m("", 2, bArr);
        if (q84VarM == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "share music/video  appmsg.thumbData is null!", null);
            SnsMethodCalculate.markEndTimeMs("addMVMediaObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return false;
        }
        if (x8.K0(str2) && x8.K0(str3)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "share music/video url is null!", null);
            SnsMethodCalculate.markEndTimeMs("addMVMediaObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return false;
        }
        boolean zK0 = x8.K0(str);
        TimeLineObject timeLineObject = this.f154464f;
        if (!zK0) {
            timeLineObject.ContentObj.f408749g = str;
        }
        if (!x8.K0(str3)) {
            q84VarM.f408102g = str3;
            q84VarM.f408103h = 0;
        } else if (!x8.K0(str2)) {
            q84VarM.f408102g = str2;
            q84VarM.f408103h = 0;
        }
        if (!x8.K0(str2)) {
            q84VarM.f408112q = str2;
            q84VarM.f408114r = 0;
        }
        q84VarM.f408100e = i16;
        q84VarM.f408108o = str4 == null ? "" : str4;
        q84VarM.f408101f = str5 != null ? str5 : "";
        q84VarM.P = str6;
        q84VarM.Q = str7;
        timeLineObject.ContentObj.f408750h.add(q84VarM);
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarM.f408116s;
        this.f154465g.f408859h.add(j14Var);
        SnsMethodCalculate.markEndTimeMs("addMVMediaObj", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return true;
    }

    public boolean f(String str, String str2, String str3, String str4) {
        float f16;
        SnsMethodCalculate.markStartTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        kk3.d0 d0VarA = kk3.e0.f290924a.a(str);
        if (d0VarA != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "addSightObjectByPath commit video_info:" + d0VarA, null);
            f16 = ((float) d0VarA.f290914c) / 1000.0f;
        } else {
            f16 = 0.0f;
        }
        float f17 = f16;
        String str5 = l4.ma() + rj.k.g(str.getBytes());
        h(str5);
        com.tencent.mm.vfs.w6.c(str, str5);
        String str6 = l4.ma() + rj.k.g(str2.getBytes());
        com.tencent.mm.vfs.w6.c(str2, str6);
        int i16 = this.f154460b;
        SnsMethodCalculate.markStartTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarP = p("", 6, str5, str6, str4, "", "", i16);
        SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (q84VarP == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "share img o.imagePath is null!", null);
            SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return false;
        }
        q84VarP.f408101f = str3;
        if (x8.K0(q84VarP.f408108o)) {
            q84VarP.f408108o = str3;
        }
        q84VarP.R = f17;
        this.f154464f.ContentObj.f408750h.add(q84VarP);
        j14 j14Var = new j14();
        j14Var.f402033d = q84VarP.f408116s;
        this.f154465g.f408859h.add(j14Var);
        g6 g6Var = g6.f154420a;
        g6Var.a(String.valueOf(q84VarP.f408116s), g6Var.b(str));
        SnsMethodCalculate.markEndTimeMs("addSightObjectByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return true;
    }

    public void g(ix5 ix5Var) {
        SnsMethodCalculate.markStartTimeMs("addSnsReportInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        StringBuffer stringBuffer = new StringBuffer();
        StringBuilder sb6 = new StringBuilder("||index: ");
        r84 r84Var = this.f154465g;
        sb6.append(r84Var.f408874z.size());
        stringBuffer.append(sb6.toString());
        stringBuffer.append("||item poi lat " + ix5Var.f401960f + " " + ix5Var.f401961g);
        stringBuffer.append("||item pic lat " + ix5Var.f401958d + " " + ix5Var.f401959e);
        stringBuffer.append("||item exitime:" + ix5Var.f401963i + " filetime: " + ix5Var.f401964m);
        StringBuilder sb7 = new StringBuilder("||item source: ");
        sb7.append(ix5Var.f401962h);
        stringBuffer.append(sb7.toString());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "addSnsReportInfo item : " + stringBuffer.toString(), null);
        r84Var.f408874z.add(ix5Var);
        SnsMethodCalculate.markEndTimeMs("addSnsReportInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public final void h(String str) {
        SnsMethodCalculate.markStartTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        com.tencent.mm.vfs.w6.v(com.tencent.mm.vfs.w6.s(str));
        SnsMethodCalculate.markEndTimeMs("checkToCreateDir", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public int i() {
        int size;
        WeakReference weakReference;
        jx3.s sVar;
        wq4.m1 m1Var;
        androidx.lifecycle.c1 c1VarA;
        SnsMethodCalculate.markStartTimeMs("commit", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        System.currentTimeMillis();
        LinkedList linkedList = this.f154464f.ContentObj.f408750h;
        if (linkedList != null) {
            size = linkedList.size();
            for (int i16 = 0; i16 < size; i16++) {
                if (((q84) this.f154464f.ContentObj.f408750h.get(i16)) != null) {
                    boolean z16 = x8.f182599a;
                }
            }
        } else {
            size = 0;
        }
        int iF4 = l4.ic().F4(l());
        if (this.f154460b != 7) {
            synchronized (ug0.k.f372755i) {
                rg0.j1.b().c();
                if (!ug0.k.class.isAssignableFrom(pz3.g.class)) {
                    throw new IllegalArgumentException("getLiveDB modelClass must extends BaseMvvmDB");
                }
                c1VarA = new androidx.lifecycle.j1(rg0.j1.b().f345549g, new ug0.h()).a(pz3.g.class);
            }
            ((pz3.f) ((pz3.g) c1VarA).C3(pz3.f.class)).V3(iF4, kt4.b.f294020c);
        }
        int i17 = this.f154464f.ContentObj.f408747e;
        com.tencent.mm.plugin.sns.statistics.n0 n0Var = com.tencent.mm.plugin.sns.statistics.o0.f155222a;
        SnsMethodCalculate.markStartTimeMs("addSendQueue", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
        long jCurrentTimeMillis = System.currentTimeMillis();
        com.tencent.mm.plugin.sns.statistics.n0 n0Var2 = com.tencent.mm.plugin.sns.statistics.o0.f155222a;
        SnsUploadReportStruct snsUploadReportStruct = n0Var2.f155153a;
        long j16 = iF4;
        snsUploadReportStruct.f57827d = j16;
        snsUploadReportStruct.f57831h = size;
        snsUploadReportStruct.f57830g = i17;
        n0Var2.f155155c = jCurrentTimeMillis;
        snsUploadReportStruct.f57839p = jCurrentTimeMillis - n0Var2.f155154b;
        snsUploadReportStruct.f57832i = 2L;
        com.tencent.mm.plugin.sns.statistics.o0.b(n0Var2);
        SnsMethodCalculate.markEndTimeMs("addSendQueue", "com.tencent.mm.plugin.sns.statistics.SnsUploadReportManager");
        l4.gc().G0(iF4);
        Iterator it = this.f154465g.f408859h.iterator();
        int i18 = 0;
        String str = null;
        while (it.hasNext()) {
            j14 j14Var = (j14) it.next();
            com.tencent.mm.plugin.sns.storage.g2 g2VarJ1 = l4.mc().J1(j14Var.f402033d);
            try {
                t84 t84Var = (t84) new t84().parseFrom(g2VarJ1.h());
                wq4.d8 d8Var = this.f154464f.AppInfo;
                if (d8Var != null) {
                    t84Var.f410570x = d8Var.f397209d;
                }
                wq4.q1 q1Var = this.f154468j;
                if (q1Var != null && (m1Var = q1Var.f407899m) != null && !x8.K0(m1Var.f404578d)) {
                    t84Var.f410570x = this.f154468j.f407899m.f404578d;
                }
                e74 e74Var = this.f154469k;
                if (e74Var != null) {
                    e74Var.f397993f = 0;
                }
                t84Var.B = e74Var;
                int i19 = this.f154464f.ContentObj.f408747e;
                t84Var.f410571y = i19;
                if (i19 == 1 || i19 == 15 || i19 == 54) {
                    if (x8.K0(t84Var.f410570x)) {
                        e74 e74Var2 = t84Var.B;
                        if (e74Var2 == null || t84Var.f410571y != 15) {
                            t84Var.C = ((pw3.u0) this.f154459a.get(i18)).f331579o ? 1 : 2;
                        } else {
                            t84Var.C = e74Var2.f397992e ? 1 : 2;
                        }
                    } else {
                        t84Var.C = 5;
                    }
                }
                g2VarJ1.m(t84Var.toByteArray());
                l4.mc().X3(j14Var.f402033d, g2VarJ1);
                str = t84Var.f410569w;
                if (t84Var.f410571y == 54 && iF4 > 0) {
                    if (t84Var.D != null) {
                        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "localId: %d is MMSNS_OBJECT_PHOTO_EX index: %d is LivePhoto go to add Video", Integer.valueOf(iF4), Integer.valueOf(i18));
                    }
                    d7.x(com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", j16), str, i18);
                }
                i18++;
            } catch (Exception unused) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "parseFrom MediaUploadInfo error in NetSceneSnsUpload", null);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "commit sns info ret %d, typeFlag %d sightMd5 %s", Integer.valueOf(iF4), Integer.valueOf(this.f154466h.getTypeFlag()), str);
        if (iF4 > 0 && this.f154466h.getTypeFlag() == 15) {
            String strJ = com.tencent.mm.plugin.sns.storage.r2.j("sns_table_", j16);
            com.tencent.mm.sdk.platformtools.u2 u2Var = d7.f154375a;
            SnsMethodCalculate.markStartTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
            d7.x(strJ, str, 0);
            SnsMethodCalculate.markEndTimeMs("postSnsVideo", "com.tencent.mm.plugin.sns.model.SnsVideoLogic");
        }
        System.currentTimeMillis();
        SnsMethodCalculate.markStartTimeMs("handleCommitRet", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (iF4 <= 0 || (weakReference = this.f154473o) == null || weakReference.get() == null || (sVar = (jx3.s) ((y80.e) ((z80.e) bv4.n0.c(z80.e.class))).da((Context) weakReference.get(), 2, jx3.s.class)) == null) {
            SnsMethodCalculate.markEndTimeMs("handleCommitRet", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        } else {
            sVar.f284559e = iF4;
            SnsMethodCalculate.markEndTimeMs("handleCommitRet", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        int i26 = this.f154467i.ExtFlag;
        SnsMethodCalculate.markEndTimeMs("commit", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return iF4;
    }

    public void j(int i16) {
        SnsMethodCalculate.markStartTimeMs("enableSpringContent", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        r50 r50Var = this.f154464f.ContentObj;
        kx3.g gVar = kx3.g.f294502d;
        SnsMethodCalculate.markStartTimeMs("buildXmlSpringFestivalNode", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        d06 d06Var = new d06();
        d06Var.f396949f = 2025;
        d06Var.f396948e = i16;
        int i17 = kx3.g.f294505g.f397817d;
        if (i17 == 0 || i17 == 1 || i17 == 2) {
            d06Var.f396947d = kx3.g.r();
        }
        StringBuilder sb6 = new StringBuilder("buildDragon2024:");
        sb6.append(d06Var.f396947d == null);
        sb6.append(", Source:");
        sb6.append(i16);
        sb6.append(" Year:2025");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsSpringLogic", sb6.toString(), null);
        SnsMethodCalculate.markEndTimeMs("buildXmlSpringFestivalNode", "com.tencent.mm.plugin.sns.spring.SnsSpringLogic");
        r50Var.B = d06Var;
        SnsMethodCalculate.markEndTimeMs("enableSpringContent", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public int k() {
        SnsMethodCalculate.markStartTimeMs("getContentType", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markEndTimeMs("getContentType", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this.f154460b;
    }

    public SnsInfo l() {
        SnsObject snsObject = this.f154467i;
        SnsInfo snsInfo = this.f154466h;
        r84 r84Var = this.f154465g;
        SnsMethodCalculate.markStartTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        try {
            r84Var.f408863o = System.currentTimeMillis();
            r84Var.f408862n = 0;
            xp4 xp4Var = new xp4();
            xp4Var.f414542d = this.f154471m;
            xp4Var.f414543e = this.f154472n;
            r84Var.I = xp4Var;
            snsInfo.setAttrBuf(snsObject.toByteArray());
            snsInfo.setPostBuf(r84Var.toByteArray());
            snsObject.toString();
            r84Var.toString();
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadPackHelper", e16, "", new Object[0]);
        }
        TimeLineObject timeLineObject = this.f154464f;
        timeLineObject.toString();
        wq4.q1 q1Var = this.f154468j;
        if (q1Var != null) {
            timeLineObject.actionInfo = q1Var;
        }
        ux6 ux6Var = this.f154470l;
        if (ux6Var != null) {
            timeLineObject.webSearchInfo = ux6Var;
        }
        snsInfo.setTimeLine(timeLineObject);
        SnsMethodCalculate.markEndTimeMs("getSnsInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return snsInfo;
    }

    public final q84 m(String str, int i16, byte[] bArr) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("produceMediaObjByByte", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (x8.M0(bArr)) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", eo.k.c() + " attachBuf is null", null);
            SnsMethodCalculate.markEndTimeMs("produceMediaObjByByte", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l4.ma());
        sb6.append(rj.k.g((" " + System.currentTimeMillis()).getBytes()));
        String string = sb6.toString();
        com.tencent.mm.vfs.w6.v(l4.ma());
        eo.k.c();
        if (com.tencent.mm.vfs.w6.T(string, bArr, 0, bArr.length) >= 0) {
            q84 q84VarN = n(str, i16, string);
            SnsMethodCalculate.markEndTimeMs("produceMediaObjByByte", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return q84VarN;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", eo.k.c() + " writeFile error file:" + string, null);
        SnsMethodCalculate.markEndTimeMs("produceMediaObjByByte", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return null;
    }

    public final q84 n(String str, int i16, String str2) throws Throwable {
        SnsMethodCalculate.markStartTimeMs("produceMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarE = tv0.y.e();
        q84VarE.f408099d = str;
        q84VarE.f408100e = i16;
        s84 s84Var = null;
        if (com.tencent.mm.vfs.w6.l(str2) <= 0) {
            SnsMethodCalculate.markEndTimeMs("produceMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return null;
        }
        StringBuilder sb6 = new StringBuilder();
        sb6.append(l4.ma());
        sb6.append(rj.k.g((str2 + System.currentTimeMillis()).getBytes()));
        String string = sb6.toString();
        com.tencent.mm.vfs.w6.c(str2, string);
        pw3.u0 u0Var = new pw3.u0(string, 2);
        LinkedList linkedList = new LinkedList();
        linkedList.add(u0Var);
        List listO2 = l4.mc().o2(linkedList);
        if (listO2 != null) {
            LinkedList linkedList2 = (LinkedList) listO2;
            if (linkedList2.size() != 0) {
                pw3.u0 u0Var2 = (pw3.u0) linkedList2.get(0);
                if (u0Var2.f331572h > 0 && u0Var2.f331571g > 0 && u0Var2.f331573i > 0) {
                    s84Var = new s84();
                    s84Var.f409682e = u0Var2.f331572h;
                    s84Var.f409681d = u0Var2.f331571g;
                    s84Var.f409683f = u0Var2.f331573i;
                }
                q84VarE.f408099d = "Locall_path" + u0Var2.f331570f;
                q84VarE.f408109p = s84Var;
                q84VarE.f408116s = u0Var2.f331570f;
                SnsMethodCalculate.markEndTimeMs("produceMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                return q84VarE;
            }
        }
        SnsMethodCalculate.markEndTimeMs("produceMediaObjByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return null;
    }

    public final q84 o(String str, int i16, String str2, String str3) {
        SnsMethodCalculate.markStartTimeMs("produceMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarE = tv0.y.e();
        q84VarE.f408099d = str;
        q84VarE.f408100e = i16;
        q84VarE.f408102g = str2;
        q84VarE.f408103h = 0;
        q84VarE.f408104i = str3;
        q84VarE.f408106m = 0;
        q84VarE.f408118t = 1;
        SnsMethodCalculate.markEndTimeMs("produceMediaObjByUrl", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return q84VarE;
    }

    public final q84 p(String str, int i16, String str2, String str3, String str4, String str5, String str6, int i17) {
        SnsMethodCalculate.markStartTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        q84 q84VarE = tv0.y.e();
        q84VarE.f408099d = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadPackHelper", "mediaType %d  videopath %s sightmd5 %s,cdnUrl %s,cdnThumbUrl %s", Integer.valueOf(i16), str2, str4, str5, str6);
        q84VarE.f408100e = i16;
        s84 s84Var = null;
        if (com.tencent.mm.vfs.w6.l(str2) <= 0) {
            SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return null;
        }
        pw3.u0 u0Var = new pw3.u0(str2, 6);
        u0Var.f331578n = str4;
        u0Var.f331580p = i17;
        l4.mc().v2(u0Var, str2, str3, str5, str6);
        if (u0Var.f331572h > 0 && u0Var.f331571g > 0 && u0Var.f331573i > 0) {
            s84Var = new s84();
            s84Var.f409682e = u0Var.f331572h;
            s84Var.f409681d = u0Var.f331571g;
            s84Var.f409683f = u0Var.f331573i;
        }
        q84VarE.f408099d = "Locall_path" + u0Var.f331570f;
        q84VarE.f408109p = s84Var;
        q84VarE.f408116s = u0Var.f331570f;
        SnsMethodCalculate.markEndTimeMs("produceSightByPath", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return q84VarE;
    }

    public void q(String str) {
        SnsMethodCalculate.markStartTimeMs("setAppBrandUsername", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.weappInfo.f398540d = str;
        SnsMethodCalculate.markEndTimeMs("setAppBrandUsername", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
    }

    public h8 r(String str) {
        SnsMethodCalculate.markStartTimeMs("setCanvasInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        this.f154464f.canvasInfo = str;
        SnsMethodCalculate.markEndTimeMs("setCanvasInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 s(String str) {
        SnsMethodCalculate.markStartTimeMs("setContentDes", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markStartTimeMs("filterDesc", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (str == null) {
            str = "";
        }
        try {
            str = f154458p.matcher(str.trim().replace(APLogFileUtil.SEPARATOR_LINE, "\n")).replaceAll("\n\n");
            SnsMethodCalculate.markEndTimeMs("filterDesc", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        } catch (Exception unused) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.UploadPackHelper", "filter desc error ", null);
            SnsMethodCalculate.markEndTimeMs("filterDesc", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        }
        this.f154464f.ContentDesc = str;
        SnsMethodCalculate.markEndTimeMs("setContentDes", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 t(int i16, int i17) {
        SnsMethodCalculate.markStartTimeMs("setContentTypeScene", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        TimeLineObject timeLineObject = this.f154464f;
        timeLineObject.contentDescShowType = i16;
        timeLineObject.contentDescScene = i17;
        SnsMethodCalculate.markEndTimeMs("setContentTypeScene", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 u(List list, String str) {
        SnsMethodCalculate.markStartTimeMs("setEcsMediaShareFromInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        if (list != null && !list.isEmpty() && !x8.K0(str)) {
            r50 r50Var = this.f154464f.ContentObj;
            String strEncodeToString = "";
            SnsMethodCalculate.markStartTimeMs("genEcsMediaShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            try {
                qr5 qr5Var = new qr5();
                qr5Var.f408469e = 4;
                qr5Var.f408468d = str;
                if (list.isEmpty()) {
                    com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UploadPackHelper", "genEcsMediaShareInfoForFeed ecsMediaJumpInfoList is empty", null);
                    SnsMethodCalculate.markEndTimeMs("genEcsMediaShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                } else {
                    LinkedList linkedList = new LinkedList();
                    Iterator it = list.iterator();
                    while (it.hasNext()) {
                        String str2 = (String) it.next();
                        if (x8.K0(str2)) {
                            com.tencent.mm.sdk.platformtools.m2.s("MicroMsg.UploadPackHelper", "genEcsMediaShareInfoForFeed ecsMediaJumpInfo is null or empty", null);
                        } else {
                            linkedList.add(str2);
                        }
                    }
                    qr5Var.f408474m = linkedList;
                    strEncodeToString = Base64.encodeToString(qr5Var.toByteArray(), 2);
                    SnsMethodCalculate.markEndTimeMs("genEcsMediaShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadPackHelper", e16, "genEcsMediaShareInfoForFeed failed", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("genEcsMediaShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            }
            r50Var.D = strEncodeToString;
        }
        SnsMethodCalculate.markEndTimeMs("setEcsMediaShareFromInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 v(xd0 xd0Var) {
        String strEncodeToString;
        SnsMethodCalculate.markStartTimeMs("setEcsShareInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        r50 r50Var = this.f154464f.ContentObj;
        r50Var.F = xd0Var;
        if (xd0Var != null) {
            SnsMethodCalculate.markStartTimeMs("genEcsShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            try {
                qr5 qr5Var = new qr5();
                qr5Var.f408469e = 4;
                qr5Var.f408468d = xd0Var.f414222h;
                qr5Var.f408473i = x8.U(xd0Var.f414220f, 0L);
                strEncodeToString = Base64.encodeToString(qr5Var.toByteArray(), 2);
                SnsMethodCalculate.markEndTimeMs("genEcsShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.UploadPackHelper", e16, "genEcsShareInfoForFeed failed", new Object[0]);
                SnsMethodCalculate.markEndTimeMs("genEcsShareInfoForFeed", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
                strEncodeToString = "";
            }
            r50Var.D = strEncodeToString;
        }
        SnsMethodCalculate.markEndTimeMs("setEcsShareInfo", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 w(LinkedList linkedList) {
        SnsMethodCalculate.markStartTimeMs("setGroupIds", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsMethodCalculate.markEndTimeMs("setGroupIds", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 x(List list) {
        SnsMethodCalculate.markStartTimeMs("setGroupUser", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsObject snsObject = this.f154467i;
        if (list == null || list.size() == 0) {
            snsObject.ExtFlag = 1;
            SnsMethodCalculate.markEndTimeMs("setGroupUser", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
            return this;
        }
        Iterator it = list.iterator();
        LinkedList<oh5> linkedList = new LinkedList<>();
        while (it.hasNext()) {
            String str = (String) it.next();
            oh5 oh5Var = new oh5();
            oh5Var.c(str);
            linkedList.add(oh5Var);
        }
        this.f154465g.f408871w = linkedList;
        int i16 = snsObject.ExtFlag;
        if ((i16 & 2) > 0) {
            snsObject.BlackList = linkedList;
            snsObject.BlackListCount = linkedList.size();
        } else if ((i16 & 4) > 0) {
            snsObject.GroupUser = linkedList;
            snsObject.GroupUserCount = linkedList.size();
        }
        SnsMethodCalculate.markEndTimeMs("setGroupUser", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    public h8 y(int i16) {
        SnsMethodCalculate.markStartTimeMs("setIsBlackGroup", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        SnsObject snsObject = this.f154467i;
        if (i16 == 1) {
            snsObject.ExtFlag = 3;
        } else if (i16 == 0) {
            snsObject.ExtFlag = 5;
        }
        this.f154465g.f408870v = i16;
        SnsMethodCalculate.markEndTimeMs("setIsBlackGroup", "com.tencent.mm.plugin.sns.model.UploadPackHelper");
        return this;
    }

    /* JADX WARN: Removed duplicated region for block: B:76:0x0084  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0098  */
    /* JADX WARN: Removed duplicated region for block: B:86:0x00b5  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public com.tencent.mm.plugin.sns.model.h8 z(java.util.ArrayList r11) {
        /*
            r10 = this;
            java.lang.String r0 = "setLabelInfo"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.model.UploadPackHelper"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            if (r11 == 0) goto Lcc
            boolean r2 = r11.isEmpty()
            if (r2 == 0) goto L12
            goto Lcc
        L12:
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>()
            java.util.Iterator r11 = r11.iterator()
        L1b:
            boolean r3 = r11.hasNext()
            java.lang.String r4 = "MicroMsg.UploadPackHelper"
            r5 = 0
            if (r3 == 0) goto L47
            java.lang.Object r3 = r11.next()
            java.lang.String r3 = (java.lang.String) r3
            boolean r6 = com.tencent.mm.sdk.platformtools.x8.K0(r3)
            if (r6 == 0) goto L31
            goto L1b
        L31:
            int r3 = java.lang.Integer.parseInt(r3)     // Catch: java.lang.Exception -> L3d
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)     // Catch: java.lang.Exception -> L3d
            r2.add(r3)     // Catch: java.lang.Exception -> L3d
            goto L1b
        L3d:
            r3 = move-exception
            java.lang.String r6 = "setLabelInfo error"
            java.lang.Object[] r5 = new java.lang.Object[r5]
            com.tencent.mm.sdk.platformtools.m2.n(r4, r3, r6, r5)
            goto L1b
        L47:
            java.util.HashSet r11 = new java.util.HashSet
            r11.<init>(r2)
            java.util.LinkedList r2 = new java.util.LinkedList
            r2.<init>(r11)
            java.lang.String r11 = com.tencent.mm.sdk.platformtools.x8.u0(r2)
            java.lang.Object[] r11 = new java.lang.Object[]{r11}
            java.lang.String r3 = "setLabelInfo:%s"
            com.tencent.mm.sdk.platformtools.m2.j(r4, r3, r11)
            com.tencent.mm.protocal.protobuf.SnsObject r11 = r10.f154467i
            int r3 = r11.ExtFlag
            java.lang.String r4 = "checkHaveBlackContactListOrTagListByExtFlag"
            java.lang.String r6 = "com.tencent.mm.plugin.sns.data.SnsUtilExt$Companion"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r4, r6)
            r7 = r3 & 2
            r8 = 1
            if (r7 <= 0) goto L74
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r6)
        L72:
            r3 = r8
            goto L80
        L74:
            r3 = r3 & 1024(0x400, float:1.435E-42)
            if (r3 <= 0) goto L7c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r6)
            goto L72
        L7c:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r4, r6)
            r3 = r5
        L80:
            wq4.r84 r4 = r10.f154465g
            if (r3 == 0) goto L98
            int r3 = r2.size()
            r11.BlackContactTagIdListCount = r3
            r11.BlackContactTagIdList = r2
            int r11 = r2.size()
            r4.M = r11
            java.util.LinkedList r11 = r4.N
            r11.addAll(r2)
            goto Lc8
        L98:
            int r3 = r11.ExtFlag
            java.lang.String r7 = "checkHaveGroupContactListOrTagListByExtFlag"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r6)
            r9 = r3 & 4
            if (r9 <= 0) goto La8
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r6)
        La6:
            r5 = r8
            goto Lb3
        La8:
            r3 = r3 & 512(0x200, float:7.17E-43)
            if (r3 <= 0) goto Lb0
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r6)
            goto La6
        Lb0:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r6)
        Lb3:
            if (r5 == 0) goto Lc8
            int r3 = r2.size()
            r11.GroupContactTagIdListCount = r3
            r11.GroupContactTagIdList = r2
            int r11 = r2.size()
            r4.P = r11
            java.util.LinkedList r11 = r4.Q
            r11.addAll(r2)
        Lc8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        Lcc:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.model.h8.z(java.util.ArrayList):com.tencent.mm.plugin.sns.model.h8");
    }
}
