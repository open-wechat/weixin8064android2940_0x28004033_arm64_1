package oe2;

import android.content.Context;
import android.text.TextUtils;
import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.plugin.finder.storage.f40;
import wq4.q04;
import wq4.v72;
import xm2.e5;

/* loaded from: classes2.dex */
public final class p4 extends s4 {

    /* renamed from: e */
    public final q04 f319079e;

    /* renamed from: f */
    public final f40 f319080f;

    /* renamed from: g */
    public final String f319081g;

    /* renamed from: h */
    public final int f319082h;

    /* renamed from: i */
    public final int f319083i;

    /* renamed from: m */
    public final boolean f319084m;

    /* renamed from: n */
    public final v72 f319085n;

    /* renamed from: o */
    public String f319086o;

    public p4(q04 mediaObj, f40 type, String str, int i16, int i17, String username, boolean z16, v72 v72Var, int i18, kotlin.jvm.internal.i iVar) {
        if ((i18 & 8) != 0) {
            if (e5.f424882a.e()) {
                i16 = 3;
            } else {
                ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
                i16 = mu0.r.ga(4) ? 2 : 1;
            }
        }
        i17 = (i18 & 16) != 0 ? 0 : i17;
        if ((i18 & 32) != 0) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            username = np2.c.e(context);
        }
        z16 = (i18 & 64) != 0 ? false : z16;
        v72Var = (i18 & 128) != 0 ? null : v72Var;
        kotlin.jvm.internal.o.g(mediaObj, "mediaObj");
        kotlin.jvm.internal.o.g(type, "type");
        kotlin.jvm.internal.o.g(username, "username");
        this.f319079e = mediaObj;
        this.f319080f = type;
        this.f319081g = str;
        this.f319082h = i16;
        this.f319083i = i17;
        this.f319084m = z16;
        this.f319085n = v72Var;
    }

    @Override // oe2.q3
    public String M() {
        String string = this.f319079e.getString(1);
        return string == null ? "" : string;
    }

    @Override // oe2.s4
    public int b() {
        return this.f319082h;
    }

    @Override // oe2.s4
    public int c() {
        return this.f319083i;
    }

    @Override // oe2.s4
    public boolean d() {
        return this.f319084m;
    }

    @Override // oe2.s4
    public q04 e() {
        return this.f319079e;
    }

    @Override // oe2.s4
    public v72 f() {
        return this.f319085n;
    }

    @Override // oe2.s4
    public String g() {
        String str = this.f319081g;
        if (!TextUtils.isEmpty(str)) {
            kotlin.jvm.internal.o.d(str);
            return str;
        }
        com.tencent.mm.sdk.platformtools.m2.e("FinderVideoLoadData", "invalid specFormat:" + str, null);
        f40 f40Var = f40.f119621e;
        return "xV99";
    }

    @Override // oe2.q3
    public f40 getMediaType() {
        return this.f319080f;
    }

    @Override // oe2.q3
    public String getPath() {
        j9 j9Var = j9.f96800a;
        return j9.f96806g + m();
    }

    @Override // oe2.q3
    public String getUrl() {
        String string = this.f319079e.getString(0);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String h() {
        String string = this.f319079e.getString(17);
        return string == null ? "" : string;
    }

    @Override // oe2.q3
    public String i() {
        String string = this.f319079e.getString(18);
        return string == null ? "" : string;
    }

    public final String j() {
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96806g);
        sb6.append('_');
        sb6.append(k());
        return sb6.toString();
    }

    public final String k() {
        return m() + "_storage";
    }

    @Override // oe2.q3
    public String l() {
        String string = this.f319079e.getString(19);
        return string == null ? "" : string;
    }

    @Override // sj0.c
    public String m() {
        String str = this.f319086o;
        if (str != null) {
            return str;
        }
        j9 j9Var = j9.f96800a;
        String strG = g();
        q04 q04Var = this.f319079e;
        String strL = j9Var.l(strG, q04Var.getString(9), q04Var.getString(0));
        this.f319086o = strL;
        return strL;
    }

    public String toString() {
        StringBuilder sb6 = new StringBuilder();
        q04 q04Var = this.f319079e;
        sb6.append(q04Var.getString(9));
        sb6.append(" url=");
        sb6.append(q04Var.getString(0));
        return sb6.toString();
    }
}
