package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class x3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ a4 f139004d;

    public x3(a4 a4Var) {
        this.f139004d = a4Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Resources resources;
        a4 a4Var = this.f139004d;
        AppCompatActivity activity = a4Var.getActivity();
        AppCompatActivity activity2 = a4Var.getActivity();
        tw4.u7.m(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(R.string.lha));
    }
}
