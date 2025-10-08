package am1;

import android.content.Context;
import android.view.View;
import android.view.ViewParent;

/* loaded from: classes.dex */
public final class n0 extends o55.r {

    /* renamed from: l1, reason: collision with root package name */
    public final /* synthetic */ View f4396l1;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(View view, Context context) {
        super(context);
        this.f4396l1 = view;
    }

    @Override // o55.r
    public boolean a() {
        ViewParent parent = this.f4396l1.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(false);
        }
        return super.a();
    }

    @Override // o55.r
    public boolean n(int i16, int i17) {
        ViewParent parent = this.f4396l1.getParent();
        if (parent != null) {
            parent.requestDisallowInterceptTouchEvent(true);
        }
        return super.n(i16, i17);
    }
}
