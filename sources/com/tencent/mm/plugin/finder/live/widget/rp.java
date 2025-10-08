package com.tencent.mm.plugin.finder.live.widget;

import android.content.res.Resources;
import android.text.SpannableString;
import android.text.method.LinkMovementMethod;
import android.view.View;
import android.view.ViewGroup;
import android.widget.CheckBox;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.ui.MMActivity;
import java.lang.ref.WeakReference;
import java.util.Arrays;
import wq4.hu1;
import wq4.zw2;

/* loaded from: classes3.dex */
public final class rp extends d72.b implements d72.e {

    /* renamed from: m, reason: collision with root package name */
    public int f113069m;

    /* renamed from: n, reason: collision with root package name */
    public int f113070n;

    /* renamed from: o, reason: collision with root package name */
    public View f113071o;

    /* renamed from: p, reason: collision with root package name */
    public CheckBox f113072p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f113073q;

    /* renamed from: r, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.live.viewmodel.f6 f113074r;

    /* renamed from: s, reason: collision with root package name */
    public int f113075s;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public rp(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        x52.nl nlVar = x52.nl.f420402a;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_LIVE_KNOW_LICENSE_UPDATE_INT_SYNC;
        this.f113069m = r2VarD.r(y2Var, 0);
        this.f113070n = rg0.j1.u().d().r(y2Var, 0);
        yc2.g3[] g3VarArr = yc2.g3.f433899d;
        this.f113075s = 4;
    }

    public static final void N3(rp rpVar) {
        int i16;
        if (rpVar.P3() == 1) {
            yc2.g3[] g3VarArr = yc2.g3.f433899d;
            i16 = 3;
        } else {
            yc2.g3[] g3VarArr2 = yc2.g3.f433899d;
            i16 = 4;
        }
        if (rpVar.f113075s != i16) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa qaVar = (pp2.qa) mVarC;
            yc2.a1 a1Var = yc2.a1.f433727e;
            pp2.qa.wf(qaVar, 10L, String.valueOf(i16), null, 4, null);
            ((yc2.h0) bv4.n0.c(yc2.h0.class)).getClass();
            yc2.h0.f433913i.L = i16;
            rpVar.f113075s = i16;
        }
    }

    public final void O3() {
        CheckBox checkBox = this.f113072p;
        if (checkBox != null) {
            checkBox.setChecked(!(checkBox != null ? checkBox.isChecked() : false));
        }
        CheckBox checkBox2 = this.f113072p;
        Q3((checkBox2 == null || !checkBox2.isChecked()) ? 0 : 1);
        com.tencent.mm.plugin.finder.live.viewmodel.f6 f6Var = this.f113074r;
        if (f6Var != null) {
            f6Var.onChange();
        }
    }

    public final int P3() {
        return md2.k4.f304092a.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444362f).getValue()) ? this.f113070n : this.f113069m;
    }

    public final void Q3(int i16) {
        if (md2.k4.f304092a.T1((hu1) ((kotlinx.coroutines.flow.g3) ((zd2.z0) getStore().business(zd2.z0.class)).f444362f).getValue())) {
            this.f113070n = i16;
        } else {
            this.f113069m = i16;
        }
    }

    public final void R3(TextView textView, hu1 hu1Var, zw2 zw2Var) throws Resources.NotFoundException {
        CharSequence charSequenceH;
        if (md2.k4.f304092a.T1(hu1Var)) {
            MMActivity mMActivityA3 = A3();
            if (mMActivityA3 != null) {
                com.tencent.mm.plugin.finder.assist.b3 b3Var = com.tencent.mm.plugin.finder.assist.b3.f96532a;
                boolean z16 = false;
                if (zw2Var != null && zw2Var.getInteger(13) == 1) {
                    z16 = true;
                }
                charSequenceH = b3Var.h(mMActivityA3, R.string.dgc, z16);
            } else {
                charSequenceH = null;
            }
            textView.setMovementMethod(LinkMovementMethod.getInstance());
            textView.setText(charSequenceH);
            return;
        }
        String string = textView.getContext().getResources().getString(R.string.h_h);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        String string2 = textView.getContext().getResources().getString(R.string.i0d);
        kotlin.jvm.internal.o.f(string2, "getString(...)");
        String string3 = textView.getContext().getResources().getString(R.string.d3y);
        kotlin.jvm.internal.o.f(string3, "getString(...)");
        String str = String.format(string3, Arrays.copyOf(new Object[]{string, string2}, 2));
        kotlin.jvm.internal.o.f(str, "format(...)");
        int I = wk5.n0.I(str, string, 0, false, 6, null);
        int length = string.length() + I;
        int I2 = wk5.n0.I(str, string2, 0, false, 6, null);
        int length2 = string2.length() + I2;
        SpannableString spannableString = new SpannableString(str);
        jp jpVar = new jp(new WeakReference(this));
        kp kpVar = new kp(new WeakReference(this));
        spannableString.setSpan(jpVar, I, length, 33);
        spannableString.setSpan(kpVar, I2, length2, 33);
        textView.setHighlightColor(textView.getContext().getResources().getColor(android.R.color.transparent));
        textView.setMovementMethod(LinkMovementMethod.getInstance());
        textView.setText(spannableString);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        ld2.u.p(this, null, null, new op(this, null), 3, null);
        ld2.u.p(this, null, null, new qp(this, null), 3, null);
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.f113071o = null;
        this.f113072p = null;
        this.f113073q = null;
    }
}
