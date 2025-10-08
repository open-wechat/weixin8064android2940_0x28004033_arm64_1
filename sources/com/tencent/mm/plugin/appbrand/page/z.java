package com.tencent.mm.plugin.appbrand.page;

import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import java.util.Objects;

/* loaded from: classes8.dex */
public final class z extends ba {
    public static void D(View view, int i16, int i17) {
        if (view.getLayoutParams() == null) {
            view.setLayoutParams(new ViewGroup.LayoutParams(i16, i17));
            return;
        }
        view.getLayoutParams().width = i16;
        view.getLayoutParams().height = i17;
        if (view.getParent() != null) {
            view.requestLayout();
        }
    }

    public void A(ViewGroup viewGroup) {
        super.e(viewGroup, 4, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 998.0f}, 0, true);
        D(viewGroup, -1, -1);
    }

    public void B(ViewGroup viewGroup) {
        super.e(viewGroup, 3, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 900.0f}, 0, true);
        D(viewGroup, -1, -1);
    }

    public void C() {
        ViewGroup viewGroupN = n(0, false, false);
        Objects.requireNonNull(viewGroupN);
        View viewFindViewById = viewGroupN.findViewById(R.id.wx);
        if (viewFindViewById != null) {
            r(2);
            viewGroupN.removeView(viewFindViewById);
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ba, com.tencent.mm.plugin.appbrand.jsapi.s
    public boolean c(View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17, boolean z18) {
        return super.c(view, i16, i17, fArr, i18, z16, z17, z18);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ba
    public boolean e(View view, int i16, int i17, float[] fArr, int i18, boolean z16) {
        return super.e(view, i16, i17, fArr, i18, z16);
    }

    @Override // com.tencent.mm.plugin.appbrand.page.ba
    public boolean f(View view, int i16, int i17, float[] fArr, int i18, boolean z16, boolean z17) {
        return super.f(view, i16, i17, fArr, i18, z16, z17);
    }

    public void y(cb1.h hVar) {
        super.e(hVar, 1, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 1000.0f}, 0, true);
        D(hVar, -1, -2);
    }

    public void z(View view, int i16) {
        ViewGroup viewGroupN = n(0, false, false);
        Objects.requireNonNull(viewGroupN);
        View viewFindViewById = viewGroupN.findViewById(R.id.wx);
        if (!(viewFindViewById instanceof RelativeLayout)) {
            viewFindViewById = new RelativeLayout(view.getContext());
            viewFindViewById.setId(R.id.wx);
            super.e(viewFindViewById, 2, 0, new float[]{0.0f, 0.0f, 0.0f, 0.0f, 999.0f}, 0, true);
            D(viewFindViewById, -1, -1);
        }
        View viewFindViewById2 = viewFindViewById.findViewById(i16);
        if (viewFindViewById2 != null) {
            ((RelativeLayout) viewFindViewById).removeView(viewFindViewById2);
        }
        ((RelativeLayout) viewFindViewById).addView(view);
    }
}
