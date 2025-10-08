package com.tencent.mm.plugin.finder.live.viewmodel;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public final class n extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public MMEditText f110805d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f110806e;

    /* renamed from: f, reason: collision with root package name */
    public View f110807f;

    /* renamed from: g, reason: collision with root package name */
    public String f110808g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f110808g = "";
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        String stringExtra = getIntent().getStringExtra("DESC");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f110808g = stringExtra;
        View viewFindViewById = getActivity().findViewById(R.id.mcm);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        View viewFindViewById2 = getActivity().findViewById(R.id.icr);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f110805d = (MMEditText) viewFindViewById2;
        View viewFindViewById3 = getActivity().findViewById(R.id.kht);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f110806e = (LinearLayout) viewFindViewById3;
        View viewFindViewById4 = getActivity().findViewById(R.id.egr);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f110807f = viewFindViewById4;
        LinearLayout linearLayout = this.f110806e;
        if (linearLayout == null) {
            kotlin.jvm.internal.o.o("btnContainer");
            throw null;
        }
        ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
        LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
        MMEditText mMEditText = this.f110805d;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
        mMEditText.setHint(md2.j4.f304079a.n());
        MMEditText mMEditText2 = this.f110805d;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descTv");
            throw null;
        }
        mMEditText2.setText(this.f110808g);
        View view = this.f110807f;
        if (view != null) {
            view.post(new m(this, layoutParams2));
        } else {
            kotlin.jvm.internal.o.o("optionRoot");
            throw null;
        }
    }
}
