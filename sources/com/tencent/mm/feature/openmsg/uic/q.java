package com.tencent.mm.feature.openmsg.uic;

import android.widget.ImageView;
import android.widget.TextView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;

/* loaded from: classes6.dex */
public final class q extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final r60.e f63420e;

    public q(r60.e eVar) {
        this.f63420e = eVar;
    }

    @Override // c75.r
    public int e() {
        return R.layout.e_z;
    }

    @Override // c75.r
    public void h(s0 holder, c75.c cVar, int i16, int i17, boolean z16, List list) {
        o item = (o) cVar;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(item, "item");
        r60.e eVar = this.f63420e;
        if (eVar != null) {
            eVar.a(item, i16);
        }
        AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = item.f63418d;
        String str = appBrandOpenMaterialDetailModel.f81213d.f81223g;
        if (str != null) {
            ImageView imageView = (ImageView) holder.n(R.id.h5n);
            vu0.a aVarB = vu0.a.b();
            Object value = ((oh5.n) v.f63431f).getValue();
            kotlin.jvm.internal.o.f(value, "getValue(...)");
            aVarB.h(str, imageView, (wu0.g) value);
        }
        TextView textView = (TextView) holder.n(R.id.obc);
        if (textView != null) {
            String functionDesc = appBrandOpenMaterialDetailModel.f81216g;
            kotlin.jvm.internal.o.f(functionDesc, "functionDesc");
            textView.setText(wk5.n0.q0(functionDesc).toString());
        }
        TextView textView2 = (TextView) holder.n(R.id.f40666cu2);
        AppBrandOpenMaterialModel appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d;
        if (textView2 != null) {
            textView2.setText(appBrandOpenMaterialModel.f81225i);
        }
        TextView textView3 = (TextView) holder.n(R.id.u3y);
        int i18 = appBrandOpenMaterialModel.f81221e;
        if (i18 == 1) {
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (textView3 == null) {
                return;
            }
            textView3.setText(a3.f181960a.getString(R.string.o1x));
            return;
        }
        if (i18 != 2) {
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(8);
        } else {
            if (textView3 != null) {
                textView3.setVisibility(0);
            }
            if (textView3 == null) {
                return;
            }
            textView3.setText(a3.f181960a.getString(R.string.o1w));
        }
    }
}
