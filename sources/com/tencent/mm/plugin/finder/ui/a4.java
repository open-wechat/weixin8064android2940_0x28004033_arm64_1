package com.tencent.mm.plugin.finder.ui;

import android.app.ProgressDialog;
import android.content.res.Resources;
import android.text.SpannableString;
import android.widget.EditText;
import android.widget.TextView;
import com.tencent.mm.R;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import wq4.kc2;
import wq4.kv0;

/* loaded from: classes.dex */
public final class a4 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCreateContactUI f121185d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Throwable f121186e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a4(FinderCreateContactUI finderCreateContactUI, Throwable th6, Continuation continuation) {
        super(2, continuation);
        this.f121185d = finderCreateContactUI;
        this.f121186e = th6;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a4(this.f121185d, this.f121186e, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws Resources.NotFoundException {
        a4 a4Var = (a4) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        a4Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws Resources.NotFoundException {
        kc2 kc2Var;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        Throwable th6 = this.f121186e;
        int i16 = ((ch0.j) th6).f23797e;
        int i17 = ((ch0.j) th6).f23798f;
        com.tencent.mm.protobuf.f fVar = ((ch0.j) th6).f23800h;
        oh5.f0 f0Var = null;
        kv0 kv0Var = fVar instanceof kv0 ? (kv0) fVar : null;
        FinderCreateContactUI finderCreateContactUI = this.f121185d;
        ProgressDialog progressDialog = finderCreateContactUI.R;
        if (progressDialog != null) {
            progressDialog.dismiss();
        }
        if (i17 == -4008) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 38L, 1L);
        } else if (i17 == -4003) {
            com.tencent.mm.plugin.report.service.g0.INSTANCE.B(1279L, 37L, 1L);
        }
        oh5.f0 f0Var2 = oh5.f0.f319900a;
        if (kv0Var != null && (kc2Var = (kc2) kv0Var.getCustom(2)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderCreateContactUI", "verify info: " + ah0.b0.g(kc2Var), null);
            if (kc2Var.getInteger(6) == 1) {
                EditText editText = finderCreateContactUI.f120855t;
                if (editText == null) {
                    kotlin.jvm.internal.o.o("nickEdt");
                    throw null;
                }
                editText.setTextColor(is4.a.d(finderCreateContactUI, R.color.a2y));
            }
            if (i17 == -4009) {
                com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(finderCreateContactUI.getContext());
                v1Var.j(R.layout.f45099e65);
                TextView textView = (TextView) v1Var.f198618f.findViewById(R.id.odf);
                if (textView != null) {
                    textView.setText(kc2Var.getString(0));
                }
                TextView textView2 = (TextView) v1Var.f198618f.findViewById(R.id.thc);
                if (textView2 != null) {
                    textView2.setOnClickListener(new g3(v1Var));
                }
                String string = finderCreateContactUI.getContext().getResources().getString(R.string.nsz);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                SpannableString spannableString = new SpannableString(string);
                spannableString.setSpan(new com.tencent.mm.plugin.finder.view.rj(string, finderCreateContactUI.getContext().getResources().getColor(R.color.f35365a5), finderCreateContactUI.getContext().getResources().getColor(R.color.Link_Alpha_0_6), false, false, new h3(kc2Var), 16, null), 0, string.length(), 17);
                TextView textView3 = (TextView) v1Var.f198618f.findViewById(R.id.f40074sf4);
                if (textView3 != null) {
                    textView3.setText(string);
                    textView3.setOnTouchListener(new com.tencent.mm.plugin.finder.assist.h8(spannableString, textView3));
                }
                v1Var.q();
            } else if (com.tencent.mm.sdk.platformtools.x8.K0(kc2Var.getString(1))) {
                String string2 = finderCreateContactUI.getString(R.string.cro);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                FinderCreateContactUI.d7(finderCreateContactUI, string2, null, null, 6, null);
            } else {
                String string3 = kc2Var.getString(1);
                if (string3 == null) {
                    string3 = "";
                }
                finderCreateContactUI.c7(string3, kc2Var.getString(8), kc2Var.getString(7));
            }
            f0Var = f0Var2;
        }
        if (f0Var == null) {
            String string4 = finderCreateContactUI.getString(R.string.cro);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            FinderCreateContactUI.d7(finderCreateContactUI, string4, null, null, 6, null);
        }
        finderCreateContactUI.setResult(5);
        return f0Var2;
    }
}
