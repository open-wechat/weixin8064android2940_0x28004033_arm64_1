package uj1;

import rj1.z0;

/* loaded from: classes9.dex */
public final class j implements com.tencent.wechat.iam.biz.s {

    /* renamed from: a, reason: collision with root package name */
    public static final j f373407a = new j();

    @Override // com.tencent.wechat.iam.biz.s
    public final void a(com.tencent.wechat.mm.biz.b bVar) {
        String str = bVar.f203049e;
        if (str == null || str.length() == 0) {
            return;
        }
        xj1.a aVar = new xj1.a();
        String biz = bVar.f203049e;
        kotlin.jvm.internal.o.f(biz, "biz");
        aVar.field_openid = zj1.l.a(biz);
        aVar.field_headImgUrl = bVar.f203052h;
        aVar.field_nickname = zj1.l.b(bVar.f203051g);
        z0.da().G0(aVar);
    }
}
