package vk2;

import wk2.b4;

/* loaded from: classes3.dex */
public final class b0 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ l1 f383717a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ b4 f383718b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f383719c;

    public b0(l1 l1Var, b4 b4Var, int i16) {
        this.f383717a = l1Var;
        this.f383718b = b4Var;
        this.f383719c = i16;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public final void a(boolean z16, String str) {
        if (z16) {
            l1 l1Var = this.f383717a;
            l1.S(l1Var, this.f383718b, this.f383719c, 2, 0, 0, new a0(l1Var), 16, null);
        }
    }
}
