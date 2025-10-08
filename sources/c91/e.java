package c91;

import wq4.df5;
import wq4.u17;
import wq4.v17;
import wq4.w17;

/* loaded from: classes8.dex */
public final class e extends c {

    /* renamed from: d */
    public final String f21022d;

    /* renamed from: e */
    public final String f21023e;

    /* renamed from: f */
    public final int f21024f;

    public e() {
        super(new u17(), new v17());
        this.f21022d = "MicroMsg.WALaunchCgiGetWxaJsApi";
        this.f21023e = "/cgi-bin/mmbiz-bin/wxaattr/wxajsapiinfo";
        this.f21024f = 3827;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f21024f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f21022d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f21023e;
    }

    @Override // c91.c
    public String f() {
        df5 df5Var = this.f64420a;
        if (((u17) df5Var).f411233d.size() == 1) {
            return ((w17) ((u17) df5Var).f411233d.getFirst()).f413079d;
        }
        return null;
    }

    @Override // c91.c
    public String g() {
        return null;
    }
}
