package rl;

import com.tencent.mm.ipcinvoker.r;
import com.tencent.wechat.iam.biz.q;
import kotlin.jvm.internal.o;

/* loaded from: classes8.dex */
public final class k implements q {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r f346820a;

    public k(r rVar) {
        this.f346820a = rVar;
    }

    @Override // com.tencent.wechat.iam.biz.q
    public final void a(com.tencent.wechat.mm.biz.b acctResp, boolean z16) {
        o.g(acctResp, "acctResp");
        ue.e.e(new j(z16, acctResp, this.f346820a));
    }
}
