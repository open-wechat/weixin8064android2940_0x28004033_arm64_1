package com.tencent.mm.plugin.appbrand.widget.recent;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class MenuAppBrandRecentView extends BaseAppBrandRecentView {

    /* renamed from: n2 */
    public static final int f86661n2;

    /* renamed from: o2 */
    public static final int f86662o2;

    /* renamed from: m2 */
    public h0 f86663m2;

    static {
        int i16 = w.f86798e;
        f86661n2 = i16 - 1;
        f86662o2 = i16;
    }

    public MenuAppBrandRecentView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public int getLayoutId() {
        return R.layout.ib;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public int getLoadCount() {
        return f86662o2;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public int getShowCount() {
        return f86661n2;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public String getType() {
        return "MenuAppBrandRecentView";
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public void h1(Context context) throws Resources.NotFoundException {
        super.h1(context);
        super.setOnItemClickListener(new b2(this));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView
    public void i1(m1 m1Var, x xVar, int i16) throws Resources.NotFoundException {
        super.i1(m1Var, xVar, i16);
        int color = getContext().getResources().getColor(R.color.a0c);
        TextView textView = m1Var.f86739f;
        textView.setTextColor(color);
        ImageView imageView = m1Var.f86737d;
        if (xVar == null || xVar.f86807b != 2) {
            if (xVar == null || xVar.f86807b != -1) {
                return;
            }
            imageView.setImageResource(R.raw.default_avatar);
            return;
        }
        textView.setVisibility(0);
        m1Var.f86738e.setVisibility(8);
        textView.setText(R.string.lto);
        imageView.setImageResource(R.raw.app_brand_capsule_multitasking_wechat);
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.recent.BaseAppBrandRecentView, com.tencent.mm.plugin.appbrand.widget.recent.AppBrandRecentView
    public void setOnItemClickListener(h0 h0Var) {
        this.f86663m2 = h0Var;
    }
}
