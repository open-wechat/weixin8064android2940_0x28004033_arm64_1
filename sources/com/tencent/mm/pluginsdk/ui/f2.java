package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes.dex */
public class f2 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f180404d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MultiSelectContactView f180405e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f2(MultiSelectContactView multiSelectContactView, View view, int i16) {
        super(view);
        this.f180405e = multiSelectContactView;
        if (i16 != 1 || multiSelectContactView.f179500o.booleanValue()) {
            this.f180404d = (ImageView) view.findViewById(R.id.a9m);
            int i17 = multiSelectContactView.f179503r;
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(i17, lk.e(multiSelectContactView.getContext(), R.dimen.f36506cn) + i17);
            layoutParams.rightMargin = multiSelectContactView.getResources().getDimensionPixelSize(R.dimen.f36380f);
            view.setLayoutParams(layoutParams);
            view.setOnClickListener(new a2(this, multiSelectContactView));
            return;
        }
        multiSelectContactView.f179508w = (ImageView) view.findViewById(R.id.f42423k14);
        multiSelectContactView.j();
        multiSelectContactView.f179505t = (MMEditText) view.findViewById(R.id.f42422k13);
        multiSelectContactView.f179506u = (LinearLayout) view.findViewById(R.id.m7g);
        a45.f fVarB = a45.f.b(multiSelectContactView.f179505t);
        fVarB.f1004f = 0;
        fVarB.f1003e = 100;
        fVarB.d(null);
        multiSelectContactView.f179505t.addTextChangedListener(new b2(this, multiSelectContactView));
        multiSelectContactView.f179505t.setOnKeyListener(new c2(this, multiSelectContactView));
        multiSelectContactView.f179505t.clearFocus();
        multiSelectContactView.f179505t.setOnFocusChangeListener(new d2(this, multiSelectContactView));
        multiSelectContactView.f179505t.post(new e2(this, multiSelectContactView));
        if (x8.K0(multiSelectContactView.f179507v)) {
            return;
        }
        multiSelectContactView.f179505t.setHint(multiSelectContactView.f179507v);
    }
}
