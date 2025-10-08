package androidx.fragment.app;

import java.util.ArrayList;

/* loaded from: classes12.dex */
public class r1 implements q1 {

    /* renamed from: a, reason: collision with root package name */
    public final String f7138a;

    /* renamed from: b, reason: collision with root package name */
    public final int f7139b;

    /* renamed from: c, reason: collision with root package name */
    public final int f7140c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FragmentManager f7141d;

    public r1(FragmentManager fragmentManager, String str, int i16, int i17) {
        this.f7141d = fragmentManager;
        this.f7138a = str;
        this.f7139b = i16;
        this.f7140c = i17;
    }

    @Override // androidx.fragment.app.q1
    public boolean a(ArrayList arrayList, ArrayList arrayList2) {
        Fragment fragment = this.f7141d.mPrimaryNav;
        if (fragment == null || this.f7139b >= 0 || this.f7138a != null || !fragment.getChildFragmentManager().popBackStackImmediate()) {
            return this.f7141d.popBackStackState(arrayList, arrayList2, this.f7138a, this.f7139b, this.f7140c);
        }
        return false;
    }
}
