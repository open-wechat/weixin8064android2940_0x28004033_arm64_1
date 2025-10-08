package com.tencent.mm.plugin.finder.profile.uic;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.style.BackgroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.view.TouchableLayout;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class q8 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ lb f117251d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ b32.s1 f117252e;

    public q8(lb lbVar, b32.s1 s1Var) {
        this.f117251d = lbVar;
        this.f117252e = s1Var;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        lb lbVar = this.f117251d;
        SpannableString spannableString = new SpannableString(lbVar.U3().getText());
        spannableString.setSpan(new BackgroundColorSpan(lbVar.getContext().getResources().getColor(R.color.FG_3)), 0, lbVar.U3().getText().length(), 33);
        lbVar.U3().setText(spannableString);
        o55.r rVar = new o55.r(lbVar.getContext(), view);
        rVar.f316747u = new n8(lbVar);
        rVar.f316750x = new o8(lbVar);
        rVar.L = new p8(lbVar, this.f117252e);
        int i16 = TouchableLayout.f200170d;
        boolean zN = rVar.n(TouchableLayout.f200170d, TouchableLayout.f200171e);
        ie0.a.i(zN, this, "com/tencent/mm/plugin/finder/profile/uic/FinderProfileHeaderUIC$handleNickname$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return zN;
    }
}
