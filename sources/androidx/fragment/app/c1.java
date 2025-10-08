package androidx.fragment.app;

/* loaded from: classes12.dex */
public class c1 extends androidx.activity.g {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f6945a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(FragmentManager fragmentManager, boolean z16) {
        super(z16);
        this.f6945a = fragmentManager;
    }

    @Override // androidx.activity.g
    public void handleOnBackPressed() {
        this.f6945a.handleOnBackPressed();
    }
}
