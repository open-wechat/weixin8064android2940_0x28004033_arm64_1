package com.tencent.mm.plugin.luckymoney.model;

import android.util.Base64;
import com.tencent.kinda.framework.app.KindaConfigCacheStg;
import com.tencent.mm.sdk.platformtools.x8;
import java.io.IOException;
import java.nio.charset.Charset;
import org.json.JSONException;
import org.json.JSONObject;
import wq4.em3;
import wq4.fm3;
import wq4.ha5;

/* loaded from: classes10.dex */
public class y0 {

    /* renamed from: a */
    public x0 f136990a;

    /* renamed from: b */
    public m f136991b;

    /* renamed from: c */
    public m f136992c;

    public y0() {
        e();
    }

    public final x0 a() {
        if (this.f136990a == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[getConfig] mConfig == null, need init", null);
            e();
        } else {
            com.tencent.mm.sdk.platformtools.m2.j(d(), "[getConfig] has config", null);
        }
        return this.f136990a;
    }

    public String b() {
        Object objL = rg0.j1.u().d().l(356355, "");
        String str = objL instanceof String ? (String) objL : null;
        return str == null ? "" : str;
    }

    public final m c() {
        oh5.f0 f0Var;
        em3 em3Var;
        l lVar = m.f136780e;
        if (!lVar.d()) {
            if (this.f136991b == null) {
                e();
            }
            m mVar = this.f136991b;
            if (mVar == null || (em3Var = mVar.f136781a) == null) {
                f0Var = null;
            } else {
                com.tencent.mm.sdk.platformtools.m2.j(d(), "[getEnvelopSourceMac] use envelopSourceMacV1, is default source ? %s, id\uff1a%s ", Boolean.valueOf(x8.K0(em3Var.f398298f)), em3Var.f398298f);
                f0Var = oh5.f0.f319900a;
            }
            if (f0Var == null) {
                com.tencent.mm.sdk.platformtools.m2.e(d(), "[getEnvelopSourceMac] use envelopSourceMacV1, but envelopSourceMac or showSource is null ", null);
            }
            return this.f136991b;
        }
        m mVar2 = this.f136992c;
        if (mVar2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[getEnvelopSourceMac] use envelopSourceMacV2, but is null , use default", null);
            return lVar.a();
        }
        em3 em3Var2 = mVar2.f136781a;
        if (em3Var2 == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[getEnvelopSourceMac] use envelopSourceMacV2\uff1ashowSource is null, use default", null);
            return lVar.a();
        }
        com.tencent.mm.sdk.platformtools.m2.j(d(), "[getEnvelopSourceMac] use envelopSourceMacV2, is default source? %s , id:\uff1a%s , expired_time: %s", Boolean.valueOf(x8.K0(em3Var2.f398298f)), em3Var2.f398298f, Integer.valueOf(em3Var2.F));
        int i16 = em3Var2.F;
        if (i16 > 0 && i16 > z4.h() / 1000) {
            return mVar2;
        }
        mVar2.f136782b = "";
        em3Var2.f398298f = "";
        em3Var2.F = 0;
        em3Var2.f398297e = 0;
        em3Var2.f398296d = "";
        fm3 fm3Var = em3Var2.f398299g;
        boolean z16 = fm3Var != null ? fm3Var.L : false;
        com.tencent.mm.sdk.platformtools.m2.e(d(), "[getEnvelopSourceMac] use envelopSourceMacV2, but has expired, use default, useThumbUrl\uff1a" + z16, null);
        em3Var2.f398299g = lVar.b(z16);
        return mVar2;
    }

    public String d() {
        return "MicroMsg.LuckyMoneyConfigManager";
    }

    public final void e() {
        x0 x0Var = new x0();
        this.f136990a = x0Var;
        String strB = b();
        if (strB == null || strB.length() == 0) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[initData] config is null", null);
            j(x0Var);
        } else {
            try {
                Charset charsetForName = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);
                kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
                byte[] bytes = strB.getBytes(charsetForName);
                kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                x0Var.parseFrom(bytes);
                f();
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.e(d(), "[initData] parseConfig failed: %s ", e16.getLocalizedMessage());
                j(x0Var);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(d(), "[initData] maxTotalAmount: %s\u3001maxTotalNum\uff1a%s\u3001perGroupMaxValue\uff1a%s\u3001perMinValue\uff1a%s\u3001perPersonMaxValue\uff1a%s", Double.valueOf(x0Var.f136957e), Integer.valueOf(x0Var.f136956d), Double.valueOf(x0Var.f136961i), Double.valueOf(x0Var.f136962m), Double.valueOf(x0Var.f136960h));
    }

    public final void f() {
        m mVarE;
        oh5.f0 f0Var;
        oh5.f0 f0Var2;
        x0 x0Var = this.f136990a;
        if (x0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[initEnvelopSourceMac] mConfig is null", null);
            return;
        }
        l lVar = m.f136780e;
        String str = x0Var.f136969t;
        if (x8.K0(str)) {
            mVarE = null;
        } else {
            try {
                if (str == null) {
                    str = "";
                }
                mVarE = lVar.e(new JSONObject(str));
            } catch (JSONException e16) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.EnvelopSourceMac", e16, "", new Object[0]);
            }
        }
        this.f136991b = mVarE;
        if (mVarE != null) {
            em3 em3Var = mVarE.f136781a;
            f0Var = oh5.f0.f319900a;
            if (em3Var != null) {
                com.tencent.mm.sdk.platformtools.m2.j(d(), "[initEnvelopSourceMacV] has v1\uff1ainit success\uff0cis default source\uff1f %s, id\uff1a%s", Boolean.valueOf(x8.K0(em3Var.f398298f)), em3Var.f398298f);
                i13.f fVar = (i13.f) bv4.n0.c(i13.f.class);
                if (fVar != null) {
                    ((r2) fVar).Db(mVarE.f136781a);
                }
                rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_LUCKY_MONEY_ENVELOPE_HAS_SOURCE_INT_SYNC, 1);
                if (!x8.K0(x0Var.f136970u)) {
                    try {
                        com.tencent.mm.protobuf.f from = new ha5().parseFrom(Base64.decode(x0Var.f136970u, 0));
                        ha5 ha5Var = from instanceof ha5 ? (ha5) from : null;
                        em3Var.f398304o = ha5Var != null ? ha5Var.f400681u : 0;
                    } catch (IOException e17) {
                        com.tencent.mm.sdk.platformtools.m2.e(d(), "[initEnvelopSourceMacV] has v1 - coverinfo failed: %s ", e17.getLocalizedMessage());
                    }
                }
                f0Var2 = f0Var;
            } else {
                f0Var2 = null;
            }
            if (f0Var2 == null) {
                com.tencent.mm.sdk.platformtools.m2.j(d(), "[initEnvelopSourceMacV] has v1 - showSource is null , init failed", null);
            }
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.j(d(), "[initEnvelopSourceMacV] has v1 - envelopSourceMac is null ,init failed", null);
        }
        g();
    }

    /* JADX WARN: Removed duplicated region for block: B:172:0x01ef  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final com.tencent.mm.plugin.luckymoney.model.m g() {
        /*
            Method dump skipped, instructions count: 573
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.luckymoney.model.y0.g():com.tencent.mm.plugin.luckymoney.model.m");
    }

    public void h(String str) {
        rg0.j1.u().d().w(356355, str);
        rg0.j1.u().d().i(true);
    }

    public final void i(x0 x0Var) {
        if (x0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[setConfig] config is null", null);
            return;
        }
        this.f136990a = x0Var;
        com.tencent.mm.sdk.platformtools.m2.j(d(), "[setConfig] maxTotalAmount: %s\u3001maxTotalNum\uff1a%s\u3001perGroupMaxValue\uff1a%s\u3001perMinValue\uff1a%s\u3001perPersonMaxValue\uff1a%s", Double.valueOf(x0Var.f136957e), Integer.valueOf(x0Var.f136956d), Double.valueOf(x0Var.f136961i), Double.valueOf(x0Var.f136962m), Double.valueOf(x0Var.f136960h));
        f();
        try {
            byte[] byteArray = x0Var.toByteArray();
            kotlin.jvm.internal.o.f(byteArray, "toByteArray(...)");
            Charset charsetForName = Charset.forName(KindaConfigCacheStg.SAVE_CHARSET);
            kotlin.jvm.internal.o.f(charsetForName, "forName(...)");
            h(new String(byteArray, charsetForName));
        } catch (IOException e16) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "save config exception, " + e16.getLocalizedMessage(), null);
        }
    }

    public final void j(x0 x0Var) {
        oh5.f0 f0Var;
        com.tencent.mm.sdk.platformtools.m2.j(d(), "[setDefaultConfig] use default config", null);
        if (x0Var != null) {
            x0Var.f136957e = 2000.0d;
            x0Var.f136956d = 100;
            x0Var.f136961i = 200.0d;
            x0Var.f136962m = 0.01d;
            x0Var.f136960h = 200.0d;
            x0Var.A = 2000.0d;
            x0Var.f136973x = 100;
            x0Var.f136975z = 0.01d;
            x0Var.f136974y = 200.0d;
            f0Var = oh5.f0.f319900a;
        } else {
            f0Var = null;
        }
        if (f0Var == null) {
            com.tencent.mm.sdk.platformtools.m2.e(d(), "[setDefaultConfig] config is null", null);
        }
    }
}
