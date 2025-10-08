package c91;

import com.tencent.mm.plugin.appbrand.app.h9;
import com.tencent.mm.plugin.appbrand.config.p;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.sdk.platformtools.m2;
import h21.j4;
import h21.p3;
import wq4.t07;
import wq4.v07;

/* loaded from: classes8.dex */
public final class f extends c {

    /* renamed from: d */
    public final String f21025d;

    /* renamed from: e */
    public final String f21026e;

    /* renamed from: f */
    public final String f21027f;

    /* renamed from: g */
    public final int f21028g;

    /* renamed from: h */
    public final String f21029h;

    public f(String str, String str2, boolean z16, j4 j4Var) {
        g gVarF;
        super(new t07(), new v07());
        this.f21025d = str;
        this.f21026e = str2;
        this.f21027f = "MicroMsg.WALaunchCgiWxaAttrSync";
        this.f21028g = 1151;
        this.f21029h = "/cgi-bin/mmbiz-bin/wxaattr/wxaattrsync";
        t07 t07Var = (t07) this.f64420a;
        t07Var.f410372d = str;
        t07Var.f410374f = str2;
        if (z16) {
            gVarF = null;
        } else {
            if (str == null || str.length() == 0) {
                if (str2 == null || str2.length() == 0) {
                    throw new IllegalArgumentException("both username & appId is empty");
                }
                gVarF = p.f(str2);
            } else {
                gVarF = p3.r1(h9.Pa().G1(str, "syncVersion"));
            }
        }
        t07Var.f410373e = gVarF;
        if (j4Var != null) {
            ((t07) this.f64420a).f410375g = j4Var.c();
            ((t07) this.f64420a).f410376h = j4Var.b();
            ((t07) this.f64420a).f410377i = j4Var.a();
        }
        StringBuilder sb6 = new StringBuilder("<init> hash:");
        sb6.append(hashCode());
        sb6.append(", username:");
        sb6.append(str);
        sb6.append(", appId:");
        sb6.append(str2);
        sb6.append(", cleanUpdate:");
        sb6.append(z16);
        sb6.append(", instanceId:");
        String str3 = ((t07) this.f64420a).f410375g;
        sb6.append(str3 == null ? "" : str3);
        sb6.append(", scene:");
        sb6.append(((t07) this.f64420a).f410376h);
        sb6.append(", source:");
        sb6.append(ht0.a.a(((t07) this.f64420a).f410377i));
        m2.j("MicroMsg.WALaunchCgiWxaAttrSync", sb6.toString(), null);
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f21028g;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f21027f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f21029h;
    }

    @Override // c91.c
    public String f() {
        return this.f21026e;
    }

    @Override // c91.c
    public String g() {
        return this.f21025d;
    }
}
