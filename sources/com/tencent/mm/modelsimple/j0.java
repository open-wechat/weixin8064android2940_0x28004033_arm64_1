package com.tencent.mm.modelsimple;

import android.net.Uri;
import android.os.Bundle;
import android.os.SystemClock;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import org.json.JSONArray;
import org.json.JSONObject;
import wq4.nh5;
import wq4.oh5;
import wq4.rz2;
import wq4.sz2;
import wq4.z70;

/* loaded from: classes6.dex */
public class j0 extends com.tencent.mm.modelbase.n1 implements com.tencent.mm.network.l0, q20.k {

    /* renamed from: m */
    public static boolean f67208m = true;

    /* renamed from: d */
    public com.tencent.mm.modelbase.u0 f67209d;

    /* renamed from: e */
    public final com.tencent.mm.modelbase.o f67210e;

    /* renamed from: f */
    public final long f67211f;

    /* renamed from: g */
    public final long f67212g;

    /* renamed from: h */
    public final Bundle f67213h;

    /* renamed from: i */
    public Object f67214i;

    public j0(int i16, int i17) {
        this.f67211f = SystemClock.elapsedRealtime();
        this.f67212g = System.currentTimeMillis();
        this.f67213h = new Bundle();
        com.tencent.mm.modelbase.o oVarC = i0.c(h0.GetA8Key);
        i0.a(oVarC);
        this.f67210e = oVarC;
        rz2 rz2Var = (rz2) oVarC.f66620a.f66594a;
        rz2Var.f409403d = 3;
        rz2Var.f409411o = 5;
        rz2Var.f409410n = i16;
        rz2Var.f409421y = i17;
        int i18 = rz2Var.f409404e.f405658d;
    }

    public static JSONObject K() throws Throwable {
        try {
            String strB = a3.q() ? com.tencent.mm.pluginsdk.res.downloader.checkresupdate.p.c().b(200, 1) : r4.H("mmkv.wallet").getString("MMKV_KEY_GETA8KEY_CONFIG_FILE", "");
            if (x8.K0(strB) || !w6.k(strB)) {
                m2.s("MicroMsg.NetSceneGetA8Key", "getPayConfigJson error, filePath:%s not exits", strB);
            } else {
                String strN = w6.N(strB);
                if (!x8.K0(strN)) {
                    if (a3.q()) {
                        r4.H("mmkv.wallet").putString("MMKV_KEY_GETA8KEY_CONFIG_FILE", strB);
                    }
                    return new JSONObject(strN);
                }
                m2.s("MicroMsg.NetSceneGetA8Key", "getPayConfigJson error, content is null", strB);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.NetSceneGetA8Key", e16, "getPayConfigJson", new Object[0]);
        }
        return null;
    }

    public static boolean L(Uri uri, JSONArray jSONArray) {
        String str = uri.getHost() + uri.getPath();
        if (jSONArray != null) {
            for (int i16 = 0; i16 < jSONArray.length(); i16++) {
                String strOptString = jSONArray.optString(i16);
                if (str.startsWith(strOptString)) {
                    m2.j("MicroMsg.NetSceneGetA8Key", "url:%s is startsWith prefix:%s", str, strOptString);
                    return true;
                }
            }
        } else {
            m2.s("MicroMsg.NetSceneGetA8Key", "prefixes is null", null);
        }
        m2.j("MicroMsg.NetSceneGetA8Key", "url:%s is not match", str);
        return false;
    }

    public byte[] M() {
        nh5 nh5Var = ((sz2) this.f67210e.f66621b.f66604a).A;
        if (nh5Var == null) {
            return new byte[0];
        }
        try {
            return yy0.j1.d(nh5Var);
        } catch (Exception unused) {
            return new byte[0];
        }
    }

    public int N() {
        return ((sz2) this.f67210e.f66621b.f66604a).f410300f;
    }

    public int O() {
        return ((sz2) this.f67210e.f66621b.f66604a).BaseResponse.f403044d;
    }

    public String P() {
        return ((sz2) this.f67210e.f66621b.f66604a).f410302h;
    }

    public int Q() {
        return ((rz2) this.f67210e.f66620a.f66594a).f409421y;
    }

    public long R() {
        z70 z70Var = ((sz2) this.f67210e.f66621b.f66604a).f410312u;
        if (z70Var != null) {
            return z70Var.f415777d;
        }
        return -1L;
    }

    public String S() {
        return ((sz2) this.f67210e.f66621b.f66604a).f410298d;
    }

    public String T() {
        oh5 oh5Var = ((rz2) this.f67210e.f66620a.f66594a).f409408i;
        if (oh5Var != null) {
            return oh5Var.f406577d;
        }
        return null;
    }

    public String U() {
        return ((sz2) this.f67210e.f66621b.f66604a).f410306o;
    }

    @Override // com.tencent.mm.modelbase.n1
    public int doScene(com.tencent.mm.network.s sVar, com.tencent.mm.modelbase.u0 u0Var) {
        this.f67209d = u0Var;
        T();
        Q();
        return dispatch(sVar, this.f67210e, this);
    }

    @Override // com.tencent.mm.modelbase.n1
    public int getType() {
        return 233;
    }

    @Override // com.tencent.mm.network.l0
    public void onGYNetEnd(int i16, int i17, int i18, String str, com.tencent.mm.network.v0 v0Var, byte[] bArr) {
        S();
        String str2 = ((sz2) this.f67210e.f66621b.f66604a).f410299e;
        Q();
        x8.l(M());
        long j16 = this.f67212g;
        Bundle bundle = this.f67213h;
        bundle.putLong("CgiSpeedOutSideStructStartTimeStamp", j16);
        bundle.putLong("CgiSpeedOutSideStructEndTimeStamp", System.currentTimeMillis());
        bundle.putLong("CgiSpeedOutSideStructCostTime", SystemClock.elapsedRealtime() - this.f67211f);
        bundle.putInt("CgiSpeedOutSideStructCgiNo", 233);
        bundle.putInt("CgiSpeedOutSideStructRet", i18);
        this.f67209d.onSceneEnd(i17, i18, str, this);
    }

    public j0(String str, int i16) {
        this.f67211f = SystemClock.elapsedRealtime();
        this.f67212g = System.currentTimeMillis();
        this.f67213h = new Bundle();
        this.f67210e = i0.b(str, i16);
    }

    public j0(String str, String str2, String str3, int i16) {
        h0 h0Var = h0.MpGetA8Key;
        this.f67211f = SystemClock.elapsedRealtime();
        this.f67212g = System.currentTimeMillis();
        this.f67213h = new Bundle();
        com.tencent.mm.modelbase.o oVarC = i0.c(h0Var);
        this.f67210e = oVarC;
        rz2 rz2Var = (rz2) oVarC.f66620a.f66594a;
        rz2Var.f409403d = 1;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        rz2Var.f409405f = oh5Var;
        oh5 oh5Var2 = new oh5();
        oh5Var2.f406577d = str2;
        oh5Var2.f406578e = true;
        rz2Var.f409406g = oh5Var2;
        oh5 oh5Var3 = new oh5();
        oh5Var3.f406577d = str3;
        oh5Var3.f406578e = true;
        rz2Var.f409407h = oh5Var3;
        rz2Var.f409421y = i16;
    }

    public j0(String str, String str2, int i16, int i17, int i18, byte[] bArr) {
        this(str, i17);
        rz2 rz2Var = (rz2) this.f67210e.f66620a.f66594a;
        rz2Var.f409403d = 2;
        oh5 oh5Var = new oh5();
        oh5Var.f406577d = str;
        oh5Var.f406578e = true;
        rz2Var.f409408i = oh5Var;
        rz2Var.f409411o = i16;
        rz2Var.f409412p = str2;
        rz2Var.f409415s = i17;
        rz2Var.f409421y = i18;
        nh5 nh5Var = new nh5();
        nh5Var.d(bArr);
        rz2Var.B = nh5Var;
        x8.l(bArr);
    }
}
