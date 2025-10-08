package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import fk2.p5;
import org.json.JSONException;
import wq4.al2;

/* loaded from: classes2.dex */
public final class o2 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117788a;

    /* renamed from: b, reason: collision with root package name */
    public final al2 f117789b;

    /* renamed from: c, reason: collision with root package name */
    public final y32.k0 f117790c;

    /* renamed from: d, reason: collision with root package name */
    public final ConstraintLayout f117791d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f117792e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f117793f;

    public o2(View header, AppCompatActivity activity, al2 contextObj) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        kotlin.jvm.internal.o.g(contextObj, "contextObj");
        this.f117788a = activity;
        this.f117789b = contextObj;
        y32.k0 k0VarA = y32.k0.a(header);
        this.f117790c = k0VarA;
        ConstraintLayout profileRedpackLayout = k0VarA.J0;
        kotlin.jvm.internal.o.f(profileRedpackLayout, "profileRedpackLayout");
        this.f117791d = profileRedpackLayout;
        TextView profileRedpackTxt = k0VarA.L0;
        kotlin.jvm.internal.o.f(profileRedpackTxt, "profileRedpackTxt");
        this.f117792e = profileRedpackTxt;
        this.f117793f = oh5.h.a(new j2(this));
    }

    public static final void a(o2 o2Var, int i16) throws JSONException {
        p5 p5Var = p5.f230556a;
        AppCompatActivity context = o2Var.f117788a;
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        p5.e(p5Var, jzVar != null ? jzVar.J3() : null, "red_packet_make", i16, null, false, 24, null);
    }
}
