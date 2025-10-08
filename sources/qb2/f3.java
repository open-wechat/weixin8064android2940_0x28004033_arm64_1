package qb2;

import android.content.Context;

/* loaded from: classes.dex */
public final class f3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334347d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f334348e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f3(e4 e4Var, String str) {
        super(0);
        this.f334347d = e4Var;
        this.f334348e = str;
    }

    @Override // di5.a
    public Object invoke() {
        e4 e4Var = this.f334347d;
        String str = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("showCenterTextToast ");
        String str2 = this.f334348e;
        sb6.append(str2);
        sb6.append(" context:");
        sb6.append(e4Var.J());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Context contextJ = e4Var.J();
        if (contextJ != null) {
            tw4.u7.m(contextJ, str2);
        }
        return oh5.f0.f319900a;
    }
}
