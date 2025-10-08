package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.ListAdapter;
import com.tencent.mm.R;
import com.tencent.mm.ui.ListViewInScrollView;
import java.util.HashMap;
import tw4.e1;

/* loaded from: classes9.dex */
public final class DialogPreference extends Preference {
    public final i K;
    public q0 L;
    public k M;
    public com.tencent.mm.ui.widget.dialog.g0 N;

    public DialogPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        i iVar = this.K;
        g gVar = (g) iVar.f186240i.get(iVar.f186239h);
        if (gVar != null) {
            P(gVar.f186211a);
        }
        super.F(view);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void L(q0 q0Var) {
        this.L = q0Var;
    }

    public void T() {
        Context context = this.f186180d;
        ListViewInScrollView listViewInScrollView = (ListViewInScrollView) View.inflate(context, R.layout.byq, null);
        listViewInScrollView.setOnItemClickListener(new j(this));
        listViewInScrollView.setAdapter((ListAdapter) this.K);
        com.tencent.mm.ui.widget.dialog.a aVar = new com.tencent.mm.ui.widget.dialog.a();
        aVar.f198315a = this.f186184h.toString();
        aVar.L = listViewInScrollView;
        com.tencent.mm.ui.widget.dialog.g0 g0Var = new com.tencent.mm.ui.widget.dialog.g0(context, R.style.f50314wd);
        g0Var.e(aVar);
        com.tencent.mm.ui.widget.dialog.a0 a0Var = aVar.f198329m;
        if (a0Var != null) {
            a0Var.a(g0Var.f198412r);
        }
        this.N = g0Var;
        g0Var.show();
        e1.a(context, this.N);
    }

    public DialogPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        i iVar = new i(context, 1);
        this.K = iVar;
        int i17 = 0;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, hh0.a.f261576f, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(0, -1);
        if (resourceId != -1) {
            iVar.f186237f = context.getResources().getStringArray(resourceId);
        }
        iVar.f186238g = typedArrayObtainStyledAttributes.getTextArray(1);
        typedArrayObtainStyledAttributes.recycle();
        if (iVar.f186237f == null) {
            iVar.f186237f = new CharSequence[0];
        }
        if (iVar.f186238g == null) {
            iVar.f186238g = new CharSequence[0];
        }
        nh5.a.g("entries count different", iVar.f186237f.length == iVar.f186238g.length);
        HashMap map = iVar.f186240i;
        map.clear();
        while (true) {
            CharSequence[] charSequenceArr = iVar.f186238g;
            if (i17 >= charSequenceArr.length) {
                return;
            }
            CharSequence charSequence = charSequenceArr[i17];
            map.put(charSequence, new g(charSequence, iVar.f186237f[i17], 1048576 + i17));
            i17++;
        }
    }
}
