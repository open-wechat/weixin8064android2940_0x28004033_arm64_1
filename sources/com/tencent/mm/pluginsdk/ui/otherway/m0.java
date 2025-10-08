package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.pm.ResolveInfo;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.feature.exdevice.NetworkDeviceInfo;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialDetailModel;
import com.tencent.mm.plugin.appbrand.openmaterial.model.AppBrandOpenMaterialModel;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.List;

/* loaded from: classes6.dex */
public class m0 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public static final l0 f180548e = new l0(null);

    @Override // c75.r
    public int e() {
        return R.layout.f44864e22;
    }

    @Override // c75.r
    /* renamed from: n, reason: merged with bridge method [inline-methods] */
    public void h(c75.s0 holder, u data, int i16, int i17, boolean z16, List list) {
        AppBrandOpenMaterialModel appBrandOpenMaterialModel;
        com.tencent.mm.pluginsdk.model.m0 m0Var;
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(data, "data");
        ImageView imageView = (ImageView) holder.n(R.id.e1s);
        TextView textView = (TextView) holder.n(R.id.e1t);
        ImageView imageView2 = (ImageView) holder.n(R.id.f40943sv1);
        WeImageView weImageView = (WeImageView) holder.itemView.findViewById(R.id.suy);
        if (imageView2 != null) {
            imageView2.setImageDrawable(null);
        }
        if (imageView2 != null) {
            imageView2.setBackgroundDrawable(null);
        }
        if (imageView2 != null) {
            imageView2.setVisibility(8);
        }
        holder.itemView.setEnabled(true);
        if (weImageView != null) {
            weImageView.setVisibility(8);
        }
        if (i17 == 1) {
            textView.setText(holder.f20431e.getString(R.string.o0s));
            imageView.setImageResource(R.drawable.d3b);
            weImageView.setVisibility(0);
            weImageView.s(R.raw.dot_3_regular, R.color.abw);
            return;
        }
        l0 l0Var = f180548e;
        if (i17 == 2) {
            v vVar = data.f180578d;
            if (vVar != null) {
                textView.setText(vVar.f180592e.toString());
                if (vVar.f180593f == null) {
                    Context context = holder.itemView.getContext();
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    ResolveInfo ri6 = vVar.f180591d;
                    kotlin.jvm.internal.o.f(ri6, "ri");
                    vVar.f180593f = l0Var.b(context, ri6);
                }
                imageView.setImageDrawable(vVar.f180593f);
                return;
            }
            return;
        }
        if (i17 == 3) {
            AppBrandOpenMaterialDetailModel appBrandOpenMaterialDetailModel = data.f180579e;
            if (appBrandOpenMaterialDetailModel == null || (appBrandOpenMaterialModel = appBrandOpenMaterialDetailModel.f81213d) == null) {
                return;
            }
            textView.setText(appBrandOpenMaterialModel.f81225i);
            imageView2.setBackgroundResource(R.drawable.d3a);
            imageView2.setImageResource(R.raw.app_brand_open_material_badge_icon);
            String str = appBrandOpenMaterialModel.f81223g;
            kotlin.jvm.internal.o.d(imageView);
            l0.c(l0Var, str, imageView, 0.0f, 4, null);
            imageView2.setVisibility(0);
            return;
        }
        if (i17 != 4) {
            if (i17 == 5 && (m0Var = data.f180581g) != null) {
                textView.setText(m0Var.f179076b);
                Integer num = m0Var.f179078d;
                if (num != null) {
                    imageView.setImageResource(num.intValue());
                    imageView.setColorFilter(0);
                }
                holder.itemView.setEnabled(m0Var.f179079e);
                return;
            }
            return;
        }
        NetworkDeviceInfo networkDeviceInfo = data.f180580f;
        if (networkDeviceInfo != null) {
            if (imageView != null) {
                imageView.setImageResource(R.drawable.d3b);
            }
            if (weImageView != null) {
                weImageView.setVisibility(0);
                l0.c(l0Var, networkDeviceInfo.f62746g, weImageView, 0.0f, 4, null);
            }
            textView.setText(networkDeviceInfo.f62745f);
        }
    }
}
