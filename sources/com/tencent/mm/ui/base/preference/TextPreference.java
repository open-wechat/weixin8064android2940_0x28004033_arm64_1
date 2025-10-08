package com.tencent.mm.ui.base.preference;

import android.R;
import android.content.Context;
import android.content.res.Resources;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class TextPreference extends Preference {
    public int K;
    public CharSequence L;
    public TextView M;
    public final Context N;
    public t0 P;

    public TextPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) throws Resources.NotFoundException {
        super.F(view);
        TextView textView = (TextView) view.findViewById(R.id.title);
        this.M = textView;
        if (textView != null) {
            textView.setText(this.L);
            this.M.setGravity(this.K);
        }
        t0 t0Var = this.P;
        if (t0Var != null) {
            TextView textView2 = this.M;
            com.tencent.mm.plugin.profile.s0 s0Var = (com.tencent.mm.plugin.profile.s0) t0Var;
            com.tencent.mm.plugin.profile.l lVar = s0Var.f144874d;
            lVar.f144801d.getResources().getDimension(com.tencent.mm.R.dimen.bl);
            TextPreference textPreference = s0Var.f144871a;
            TextView textView3 = textPreference.M;
            if (textView3 != null) {
                textPreference.L = s0Var.f144872b;
                textPreference.K = 17;
                textView3.setGravity(17);
            }
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            MMActivity mMActivity = lVar.f144801d;
            ArrayList arrayList = new ArrayList();
            arrayList.add("https://www.wechat.com/tpl/oversea/new/page/difference_of_users/index");
            ((w90.e) xVar).vb(mMActivity, arrayList, s0Var.f144872b, s0Var.f144873c, textView2);
        }
        view.setImportantForAccessibility(TextUtils.isEmpty(this.M.getText()) ? 4 : 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        return super.G(viewGroup);
    }

    public TextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.N = context;
        this.G = com.tencent.mm.R.layout.c0d;
    }
}
