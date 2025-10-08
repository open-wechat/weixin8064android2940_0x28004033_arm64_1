package androidx.fragment.app;

/* loaded from: classes12.dex */
public class z implements o0.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Fragment f7200a;

    public z(Fragment fragment) {
        this.f7200a = fragment;
    }

    @Override // o0.a
    public Object apply(Object obj) {
        Fragment fragment = this.f7200a;
        Object obj2 = fragment.mHost;
        return obj2 instanceof androidx.activity.result.i ? ((androidx.activity.result.i) obj2).getActivityResultRegistry() : fragment.requireActivity().getActivityResultRegistry();
    }
}
