package com.tencent.mm.plugin.subapp.ui.openapi;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.model.app.m;
import com.tencent.mm.pluginsdk.model.app.w;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.tools.kb;
import cs.c;
import ds.i0;
import is4.a;
import w24.f;
import w24.i;

/* loaded from: classes9.dex */
public class AppHeaderPreference extends Preference {
    public TextView K;
    public ImageView L;
    public TextView M;
    public TextView N;
    public f P;
    public boolean Q;
    public boolean R;

    public AppHeaderPreference(Context context) {
        super(context);
        this.Q = false;
        this.R = false;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        String str;
        this.L = (ImageView) view.findViewById(R.id.cav);
        this.M = (TextView) view.findViewById(R.id.cdv);
        this.K = (TextView) view.findViewById(R.id.cdf);
        this.N = (TextView) view.findViewById(R.id.cd0);
        this.R = true;
        f fVar = this.P;
        if (fVar == null) {
            m2.s("MicroMsg.HeaderPreference", "initView : bindView = " + this.R, null);
        } else {
            i0 i0Var = (i0) n0.c(i0.class);
            AppProfileUI appProfileUI = ((i) fVar).f388651a;
            Bitmap bitmapGa = ((c) i0Var).ga(appProfileUI.f162502e.field_appId, 1, a.g(appProfileUI));
            if (this.L != null && bitmapGa != null && !bitmapGa.isRecycled()) {
                this.L.setImageBitmap(bitmapGa);
            }
            i iVar = (i) this.P;
            iVar.getClass();
            i0 i0Var2 = (i0) n0.c(i0.class);
            AppProfileUI appProfileUI2 = iVar.f388651a;
            String strYa = ((c) i0Var2).ya(appProfileUI2.getContext(), appProfileUI2.f162502e);
            if (this.K != null && strYa != null && strYa.length() > 0) {
                this.K.setText(strYa);
            }
            AppProfileUI appProfileUI3 = ((i) this.P).f388651a;
            AppCompatActivity context = appProfileUI3.getContext();
            m mVar = appProfileUI3.f162502e;
            if (context == null || mVar == null) {
                str = null;
            } else {
                String strL = w.l(context);
                str = strL.equalsIgnoreCase("zh_CN") ? mVar.field_appDiscription : (strL.equalsIgnoreCase("zh_TW") || strL.equalsIgnoreCase("zh_HK")) ? x8.K0(mVar.field_appDiscription_tw) ? mVar.field_appDiscription : mVar.field_appDiscription_tw : strL.equalsIgnoreCase("en") ? x8.K0(mVar.field_appDiscription_en) ? mVar.field_appDiscription : mVar.field_appDiscription_en : x8.K0(mVar.field_appDiscription_en) ? mVar.field_appDiscription : mVar.field_appDiscription_en;
            }
            if (str != null) {
                this.N.setText(str);
                this.N.setVisibility(0);
            } else {
                this.N.setVisibility(8);
            }
            boolean z16 = this.Q;
            if (this.M != null) {
                i iVar2 = (i) this.P;
                iVar2.getClass();
                String string = iVar2.f388651a.getContext().getString(z16 ? R.string.iwo : R.string.iwu);
                Context context2 = this.f186180d;
                if (z16) {
                    if (string == null || string.length() <= 0) {
                        this.M.setVisibility(8);
                    } else {
                        TextView textView = this.M;
                        nh5.a.g(null, context2 != null);
                        textView.setTextColor(new kb(context2).f197228a[0]);
                        this.M.setText(string);
                        this.M.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bni, 0, 0, 0);
                    }
                } else if (string == null || string.length() <= 0) {
                    this.M.setVisibility(8);
                } else {
                    this.M.setTextColor(kb.a(context2));
                    this.M.setText(string);
                    this.M.setCompoundDrawablesWithIntrinsicBounds(R.drawable.bnh, 0, 0, 0);
                }
            }
        }
        super.F(view);
    }

    public AppHeaderPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.Q = false;
        this.R = false;
    }

    public AppHeaderPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.Q = false;
        this.R = false;
    }
}
