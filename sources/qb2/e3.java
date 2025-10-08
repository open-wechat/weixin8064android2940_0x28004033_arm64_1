package qb2;

import android.content.Context;

/* loaded from: classes3.dex */
public final class e3 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e4 f334286d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f334287e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f334288f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e3(e4 e4Var, String str, int i16) {
        super(0);
        this.f334286d = e4Var;
        this.f334287e = str;
        this.f334288f = i16;
    }

    @Override // di5.a
    public Object invoke() {
        e4 e4Var = this.f334286d;
        String str = e4Var.f334293d;
        StringBuilder sb6 = new StringBuilder("showCenterCustomizeToast ");
        String str2 = this.f334287e;
        sb6.append(str2);
        sb6.append(" context:");
        sb6.append(e4Var.J());
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        Context contextJ = e4Var.J();
        if (contextJ != null) {
            tw4.u7.f(contextJ, str2, new d3(this.f334288f));
        }
        return oh5.f0.f319900a;
    }
}
