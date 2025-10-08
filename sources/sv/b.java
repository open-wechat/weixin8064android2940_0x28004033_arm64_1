package sv;

import android.content.Context;

/* loaded from: classes8.dex */
public final class b implements com.tencent.wechat.iam.biz.q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ xj.j f359262a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ h f359263b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f359264c;

    public b(xj.j jVar, h hVar, Context context) {
        this.f359262a = jVar;
        this.f359263b = hVar;
        this.f359264c = context;
    }

    @Override // com.tencent.wechat.iam.biz.q
    public final void a(com.tencent.wechat.mm.biz.b acctResp, boolean z16) {
        kotlin.jvm.internal.o.g(acctResp, "acctResp");
        ue.e.e(new a(z16, acctResp, this.f359262a, this.f359263b, this.f359264c));
    }
}
