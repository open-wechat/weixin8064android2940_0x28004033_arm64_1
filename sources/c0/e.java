package c0;

import j1.d5;

/* loaded from: classes12.dex */
public final class e extends androidx.activity.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ d5 f18929a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(d5 d5Var, boolean z16) {
        super(z16);
        this.f18929a = d5Var;
    }

    @Override // androidx.activity.g
    public void handleOnBackPressed() {
        ((di5.a) this.f18929a.getValue()).invoke();
    }
}
