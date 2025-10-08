package com.tencent.mm.plugin.finder.activity.uic;

import android.content.res.Resources;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.widget.CheckBox;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class r0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c1 f96454d;

    public r0(c1 c1Var) {
        this.f96454d = c1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c1 c1Var = this.f96454d;
        boolean z16 = false;
        c1Var.I3(false, 0);
        MMEditText mMEditText = c1Var.f96354e;
        if (mMEditText == null) {
            kotlin.jvm.internal.o.o("nameEdit");
            throw null;
        }
        boolean zJ0 = x8.J0(mMEditText.getText());
        MMEditText mMEditText2 = c1Var.f96355f;
        if (mMEditText2 == null) {
            kotlin.jvm.internal.o.o("descEdit");
            throw null;
        }
        boolean zJ02 = x8.J0(mMEditText2.getText());
        boolean zK0 = x8.K0(c1Var.f96370x);
        CheckBox checkBox = c1Var.f96364r;
        if (checkBox == null) {
            kotlin.jvm.internal.o.o("announceCheckBox");
            throw null;
        }
        boolean z17 = checkBox.isChecked();
        if (zJ0 || zK0 || zJ02) {
            if (zJ0) {
                MMEditText mMEditText3 = c1Var.f96354e;
                if (mMEditText3 == null) {
                    kotlin.jvm.internal.o.o("nameEdit");
                    throw null;
                }
                mMEditText3.setHintTextColor(c1Var.getResources().getColor(R.color.f35373ac));
            }
            if (zJ02) {
                MMEditText mMEditText4 = c1Var.f96355f;
                if (mMEditText4 == null) {
                    kotlin.jvm.internal.o.o("descEdit");
                    throw null;
                }
                mMEditText4.setHintTextColor(c1Var.getResources().getColor(R.color.f35373ac));
            }
            if (zK0) {
                TextView textView = c1Var.f96360n;
                if (textView == null) {
                    kotlin.jvm.internal.o.o("selectTimeText");
                    throw null;
                }
                textView.setHintTextColor(c1Var.getResources().getColor(R.color.f35373ac));
            }
        } else if (z17) {
            z16 = true;
        } else {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(c1Var.getActivity().getApplicationContext(), R.anim.f34634bg);
            kotlin.jvm.internal.o.f(animationLoadAnimation, "loadAnimation(...)");
            RelativeLayout relativeLayout = c1Var.f96362p;
            if (relativeLayout == null) {
                kotlin.jvm.internal.o.o("checkkAnnounceContainer");
                throw null;
            }
            relativeLayout.startAnimation(animationLoadAnimation);
        }
        if (z16) {
            AppCompatActivity activity = c1Var.getActivity();
            kotlin.jvm.internal.o.g(activity, "activity");
            d05.z zVar = d05.z.f207384a;
            if (((h1) zVar.a(activity).a(h1.class)).f96399q) {
                AppCompatActivity activity2 = c1Var.getActivity();
                kotlin.jvm.internal.o.g(activity2, "activity");
                c1Var.H = ((h1) zVar.a(activity2).a(h1.class)).f96398p;
            }
            AppCompatActivity activity3 = c1Var.getActivity();
            kotlin.jvm.internal.o.g(activity3, "activity");
            r3 r3Var = ((h1) zVar.a(activity3).a(h1.class)).f96389d;
            if (r3Var != null && !r3Var.isShowing()) {
                r3Var.show();
            }
            if (x8.K0(c1Var.H)) {
                c1Var.E3(null);
            } else {
                ((rj2.p) ((w00.e) bv4.n0.c(w00.e.class))).getClass();
                im2.e0 e0Var = im2.e0.f270956a;
                String path = c1Var.H;
                k0 k0Var = new k0(c1Var);
                kotlin.jvm.internal.o.g(path, "path");
                im2.e0.f270957b.b(new im2.g0(path), k0Var);
            }
        } else {
            m2.j("FinderActivityPostUIC", "doPost: check post fail", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/activity/uic/FinderActivityPostUIC$initView$2$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
