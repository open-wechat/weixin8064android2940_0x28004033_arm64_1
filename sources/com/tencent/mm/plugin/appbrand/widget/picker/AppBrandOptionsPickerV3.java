package com.tencent.mm.plugin.appbrand.widget.picker;

import android.content.Context;
import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.picker.base.view.WheelView;
import com.tencent.mm.plugin.appbrand.jsapi.picker.f;
import ke1.k;
import ke1.v;
import u3.j;
import uy0.a;
import xy0.e;
import xy0.i;

/* loaded from: classes14.dex */
public class AppBrandOptionsPickerV3 implements f {

    /* renamed from: d, reason: collision with root package name */
    public String[] f86549d;

    /* renamed from: e, reason: collision with root package name */
    public final e f86550e;

    /* renamed from: f, reason: collision with root package name */
    public final Context f86551f;

    /* renamed from: g, reason: collision with root package name */
    public int f86552g;

    /* renamed from: h, reason: collision with root package name */
    public int f86553h;

    public AppBrandOptionsPickerV3(Context context) {
        this.f86551f = context;
        this.f86550e = new e(context);
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    /* renamed from: a, reason: merged with bridge method [inline-methods] */
    public WheelView getView() {
        return this.f86550e.d();
    }

    public void b() throws Resources.NotFoundException {
        k kVar = new k(this);
        Context context = this.f86551f;
        a aVar = new a(context, kVar);
        int i16 = this.f86553h;
        vy0.a aVar2 = aVar.f376848a;
        aVar2.f387158e = i16;
        Object obj = j.f369215a;
        aVar2.f387165l = u3.f.a(context, R.color.BW_0_Alpha_0_1);
        e eVar = this.f86550e;
        aVar.a(eVar);
        eVar.f428315p.f428324b.setDividerHeight(context.getResources().getDimensionPixelSize(R.dimen.f36949pc));
        context.getResources().getDimensionPixelSize(R.dimen.a7c);
        eVar.f428315p.getClass();
        int iA = u3.f.a(context, R.color.BW_0_Alpha_0_1);
        i iVar = eVar.f428315p;
        iVar.f428324b.setDividerColor(iA);
        iVar.f428324b.setPadding(0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn), 0, context.getResources().getDimensionPixelSize(R.dimen.f36506cn));
        WheelView wheelView = iVar.f428324b;
        wheelView.e(u3.f.a(context, R.color.BW_0_Alpha_0_9));
        wheelView.f68199d = context.getResources().getDimensionPixelSize(R.dimen.f36506cn);
        wheelView.invalidate();
        wheelView.setBackgroundColor(u3.f.a(context, R.color.f35335f));
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public Object currentValue() {
        this.f86550e.e();
        return this.f86549d[this.f86552g];
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onAttach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onDetach(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onHide(v vVar) {
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.picker.f
    public void onShow(v vVar) {
    }
}
