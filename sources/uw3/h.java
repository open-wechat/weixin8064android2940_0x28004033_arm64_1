package uw3;

import com.tencent.mapsdk.internal.rv;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.net.URLDecoder;
import java.security.NoSuchAlgorithmException;
import java.util.LinkedList;
import java.util.List;
import rg0.j1;

/* loaded from: classes4.dex */
public class h {
    public static h I = null;

    /* renamed from: J */
    public static String f376464J = "";
    public final LinkedList G;
    public StringBuffer H;

    /* renamed from: a */
    public long f376465a = 0;

    /* renamed from: b */
    public long f376466b = 0;

    /* renamed from: c */
    public String f376467c = "";

    /* renamed from: d */
    public int f376468d = 0;

    /* renamed from: e */
    public int f376469e = 0;

    /* renamed from: f */
    public String f376470f = "";

    /* renamed from: g */
    public long f376471g = 0;

    /* renamed from: h */
    public long f376472h = 0;

    /* renamed from: i */
    public String f376473i = "";

    /* renamed from: j */
    public long f376474j = 0;

    /* renamed from: k */
    public long f376475k = 0;

    /* renamed from: l */
    public String f376476l = "";

    /* renamed from: m */
    public String f376477m = "";

    /* renamed from: n */
    public String f376478n = "";

    /* renamed from: o */
    public String f376479o = "";

    /* renamed from: p */
    public String f376480p = "";

    /* renamed from: q */
    public String f376481q = "";

    /* renamed from: r */
    public String f376482r = "";

    /* renamed from: s */
    public String f376483s = "";

    /* renamed from: t */
    public String f376484t = "";

    /* renamed from: u */
    public String f376485u = "";

    /* renamed from: v */
    public String f376486v = "";

    /* renamed from: w */
    public String f376487w = "";

    /* renamed from: x */
    public String f376488x = "";

    /* renamed from: y */
    public String f376489y = "";

    /* renamed from: z */
    public String f376490z = "";
    public String A = "";
    public String B = "";
    public String C = "";
    public int D = -1;
    public String E = "";
    public final List F = new LinkedList();

    public h() {
        new LinkedList();
        this.G = new LinkedList();
        this.H = new StringBuffer();
    }

    public static h a() throws NoSuchAlgorithmException {
        SnsMethodCalculate.markStartTimeMs("createNewYearSnsCtrlV2", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
        j1.i();
        if (!j1.b().m()) {
            h hVar = new h();
            SnsMethodCalculate.markEndTimeMs("createNewYearSnsCtrlV2", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
            return hVar;
        }
        String strG = rj.k.g((x8.K0(null) ? "" : null).getBytes());
        if (I == null || !strG.equals(f376464J)) {
            m2.j("MicroMsg.NewYearSnsCtrlV2", "create newYearSnsCtrl", null);
            I = new h();
            try {
                x8.K0("");
                I.b(URLDecoder.decode("", rv.f32703b), false);
                f376464J = strG;
            } catch (Exception e16) {
                m2.e("MicroMsg.NewYearSnsCtrlV2", "createctrl error " + e16.getMessage(), null);
            }
        }
        h hVar2 = I;
        SnsMethodCalculate.markEndTimeMs("createNewYearSnsCtrlV2", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
        return hVar2;
    }

    public static boolean c() {
        SnsMethodCalculate.markStartTimeMs("isOpenLuckyV2", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
        j1.i();
        boolean zBooleanValue = ((Boolean) j1.u().d().m(y2.USERINFO_NEWYEAR_2016_HONGBAO_SNS_CTRLLUCKYOPEN_BOOLEAN_SYNC, Boolean.TRUE)).booleanValue();
        SnsMethodCalculate.markEndTimeMs("isOpenLuckyV2", "com.tencent.mm.plugin.sns.lucky.model.NewYearSnsCtrlV2");
        return zBooleanValue;
    }

    /* JADX WARN: Removed duplicated region for block: B:164:0x00da  */
    /* JADX WARN: Removed duplicated region for block: B:285:0x0561  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(java.lang.String r20, boolean r21) {
        /*
            Method dump skipped, instructions count: 1402
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uw3.h.b(java.lang.String, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:58:0x0071  */
    /* JADX WARN: Removed duplicated region for block: B:64:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x00b7  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void d() {
        /*
            Method dump skipped, instructions count: 307
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: uw3.h.d():void");
    }
}
