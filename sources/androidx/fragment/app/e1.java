package androidx.fragment.app;

import android.content.Context;

/* loaded from: classes12.dex */
public class e1 extends u0 {

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f6985b;

    public e1(FragmentManager fragmentManager) {
        this.f6985b = fragmentManager;
    }

    @Override // androidx.fragment.app.u0
    public Fragment a(ClassLoader classLoader, String str) {
        FragmentManager fragmentManager = this.f6985b;
        v0 host = fragmentManager.getHost();
        Context context = fragmentManager.getHost().f7169e;
        host.getClass();
        return Fragment.instantiate(context, str, null);
    }
}
