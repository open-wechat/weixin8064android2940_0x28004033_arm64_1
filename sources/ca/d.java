package ca;

/* loaded from: classes12.dex */
public class d implements h4.d {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ e f21105a;

    public d(e eVar) {
        this.f21105a = eVar;
    }

    @Override // h4.d
    public void onTouchExplorationStateChanged(boolean z16) {
        this.f21105a.setClickableOrFocusableBasedOnAccessibility(z16);
    }
}
