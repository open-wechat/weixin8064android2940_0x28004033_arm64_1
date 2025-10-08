package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.jsapi.container.AppBrandNativeContainerView;
import java.lang.ref.WeakReference;

/* loaded from: classes8.dex */
public class x9 extends com.tencent.mm.sdk.platformtools.f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f82154h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ kd f82155i;

    /* renamed from: j, reason: collision with root package name */
    public final /* synthetic */ int f82156j;

    /* renamed from: k, reason: collision with root package name */
    public final /* synthetic */ ba f82157k;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x9(ba baVar, long j16, Boolean bool, int i16, kd kdVar, int i17) {
        super(j16, bool);
        this.f82157k = baVar;
        this.f82154h = i16;
        this.f82155i = kdVar;
        this.f82156j = i17;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        aa aaVarP;
        WeakReference weakReference;
        View view;
        ViewGroup viewGroup;
        aa aaVarP2;
        ViewGroup viewGroupN;
        ba baVar = this.f82157k;
        int i16 = baVar.f81394d;
        int i17 = this.f82154h;
        boolean z16 = false;
        if (i17 != i16 && (aaVarP = baVar.p(i17)) != null && (weakReference = aaVarP.f81353a) != null && (view = (View) weakReference.get()) != null) {
            baVar.f81399i = i17;
            int i18 = aaVarP.f81355c;
            ViewGroup viewGroupN2 = baVar.n(i18, false, false);
            if ((viewGroupN2 instanceof AppBrandNativeContainerView) && ((AppBrandNativeContainerView) viewGroupN2).f75904d && (aaVarP2 = baVar.p(i18)) != null && (viewGroupN = baVar.n(aaVarP2.f81355c, false, false)) != null) {
                View view2 = (View) weakReference.get();
                if (view2 != null) {
                    ViewGroup.LayoutParams layoutParams = view2.getLayoutParams();
                    layoutParams.width = -1;
                    layoutParams.height = -1;
                    view2.setLayoutParams(layoutParams);
                }
                baVar.f81399i = aaVarP2.f81354b;
                aaVarP = aaVarP2;
                viewGroupN2 = viewGroupN;
            }
            if (viewGroupN2 != null) {
                view = (View) aaVarP.f81353a.get();
                int iIndexOfChild = viewGroupN2.indexOfChild(view);
                View view3 = baVar.f81396f;
                if (view3 != null && (viewGroup = (ViewGroup) view3.getParent()) != null) {
                    viewGroup.removeView(view3);
                }
                viewGroupN2.addView(view3, iIndexOfChild);
                viewGroupN2.removeView(view);
            }
            baVar.f81395e = new float[]{view.getX(), view.getY(), view.getWidth(), view.getHeight(), aaVarP.f81356d};
            baVar.f81398h.e(view, this.f82156j);
            baVar.f81394d = i17;
            baVar.f81397g = this.f82155i;
            z16 = true;
        }
        return Boolean.valueOf(z16);
    }
}
