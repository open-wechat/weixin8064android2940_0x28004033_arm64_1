package com.tencent.mm.plugin.luckymoney.ui;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public final class s9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v9 f138797d;

    public s9(v9 v9Var) {
        this.f138797d = v9Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Resources resources;
        v9 v9Var = this.f138797d;
        AppCompatActivity activity = v9Var.getActivity();
        AppCompatActivity activity2 = v9Var.getActivity();
        tw4.u7.m(activity, (activity2 == null || (resources = activity2.getResources()) == null) ? null : resources.getString(R.string.lha));
    }
}
