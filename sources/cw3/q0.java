package cw3;

import com.tencent.mm.plugin.sns.model.d6;
import com.tencent.mm.plugin.sns.model.i1;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.model.x7;
import com.tencent.mm.plugin.sns.storage.a2;
import com.tencent.mm.plugin.sns.storage.m2;
import com.tencent.mm.plugin.sns.storage.z1;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import q90.r4;
import r90.m4;
import rg0.j1;

/* loaded from: classes4.dex */
public abstract class q0 {
    public static d0 a() {
        return ((r4) ((m4) bv4.n0.c(m4.class))).aa();
    }

    public static j0 b() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getISnsServer", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getISnsServer", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        d6 d6VarJc = l4.Jc();
        SnsMethodCalculate.markEndTimeMs("getISnsServer", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return d6VarJc;
    }

    public static f0 c() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsExtLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsExtLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        z1 z1VarHc = l4.hc();
        SnsMethodCalculate.markEndTimeMs("getSnsExtLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return z1VarHc;
    }

    public static g0 d() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsImageLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsImageLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        i1 i1VarNa = l4.Na();
        SnsMethodCalculate.markEndTimeMs("getSnsImageLoader", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return i1VarNa;
    }

    public static h0 e() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsInfoStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsInfoStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        a2 a2VarIc = l4.ic();
        SnsMethodCalculate.markEndTimeMs("getSnsInfoStg", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return a2VarIc;
    }

    public static m0 f() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsTagManager", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsTagManager", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        m2 m2VarMc = l4.Mc();
        SnsMethodCalculate.markEndTimeMs("getSnsTagManager", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return m2VarMc;
    }

    public static n0 g() {
        ((r4) ((m4) bv4.n0.c(m4.class))).getClass();
        SnsMethodCalculate.markStartTimeMs("getSnsUploadMgr", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        if (!j1.b().m()) {
            SnsMethodCalculate.markEndTimeMs("getSnsUploadMgr", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
            return null;
        }
        x7 x7VarVc = l4.Vc();
        SnsMethodCalculate.markEndTimeMs("getSnsUploadMgr", "com.tencent.mm.feature.sns.SnsFactoryFeatureService");
        return x7VarVc;
    }
}
