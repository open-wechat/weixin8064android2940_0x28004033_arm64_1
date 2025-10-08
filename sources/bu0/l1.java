package bu0;

import wq4.rp4;
import wq4.sp4;

/* loaded from: classes4.dex */
public final class l1 extends com.tencent.mm.ipcinvoker.wx_extension.c {

    /* renamed from: d, reason: collision with root package name */
    public final String f17888d;

    /* renamed from: e, reason: collision with root package name */
    public final String f17889e;

    /* renamed from: f, reason: collision with root package name */
    public final int f17890f;

    public l1() {
        super(new rp4(), new sp4());
        this.f17888d = "MicroMsg.CgiOpenLiteAppByBusiness";
        this.f17889e = "/cgi-bin/mmbiz-bin/openliteapp_bybusiness";
        this.f17890f = 25641;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public int a() {
        return this.f17890f;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String b() {
        return this.f17888d;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.c
    public String c() {
        return this.f17889e;
    }
}
