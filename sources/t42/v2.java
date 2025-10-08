package t42;

import android.view.View;
import android.view.ViewGroup;

/* loaded from: classes2.dex */
public final class v2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ z2 f361307d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ float f361308e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f361309f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f361310g;

    public v2(z2 z2Var, float f16, View view, View view2) {
        this.f361307d = z2Var;
        this.f361308e = f16;
        this.f361309f = view;
        this.f361310g = view2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        z2 z2Var = this.f361307d;
        String str = z2Var.f361395v;
        StringBuilder sb6 = new StringBuilder("height=");
        sb6.append(this.f361308e);
        sb6.append(", after 1=");
        ViewGroup viewGroup = z2Var.f361396w;
        sb6.append(viewGroup != null ? Float.valueOf(viewGroup.getTranslationY()) : null);
        sb6.append(" 2=");
        View view = this.f361309f;
        sb6.append(view != null ? Float.valueOf(view.getTranslationY()) : null);
        sb6.append(" 3=");
        View view2 = this.f361310g;
        sb6.append(view2 != null ? Float.valueOf(view2.getTranslationY()) : null);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        ViewGroup viewGroup2 = z2Var.f361396w;
        if (viewGroup2 != null) {
            viewGroup2.setVisibility(8);
        }
        ViewGroup viewGroup3 = z2Var.f361396w;
        if (viewGroup3 != null) {
            viewGroup3.setTranslationY(0.0f);
        }
        if (view != null) {
            view.setTranslationY(0.0f);
        }
        if (view2 == null) {
            return;
        }
        view2.setTranslationY(0.0f);
    }
}
