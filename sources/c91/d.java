package c91;

import wq4.ox;
import wq4.px;

/* loaded from: classes8.dex */
public final class d extends c {

    /* renamed from: d */
    public final String f21017d;

    /* renamed from: e */
    public final String f21018e;

    /* renamed from: f */
    public final String f21019f;

    /* renamed from: g */
    public final String f21020g;

    /* renamed from: h */
    public final int f21021h;

    public d(String str) {
        super(new ox(), new px());
        this.f21017d = str;
        this.f21018e = "MicroMsg.WALaunchCgiCheckDemoInfo";
        this.f21019f = "";
        this.f21020g = "/cgi-bin/mmbiz-bin/wxaapp/checkdemoinfo";
        this.f21021h = 1124;
        ((ox) this.f64420a).f406864d = str;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f21021h;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f21018e;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f21020g;
    }

    @Override // c91.c
    public String f() {
        return this.f21017d;
    }

    @Override // c91.c
    public String g() {
        return this.f21019f;
    }
}
