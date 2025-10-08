package com.tencent.mm.plugin.finder.live.viewmodel;

import android.content.Context;
import android.content.res.Resources;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import wq4.hu1;

/* loaded from: classes.dex */
public final class q5 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ s5 f110889d;

    /* renamed from: e */
    public final /* synthetic */ zd2.q6 f110890e;

    /* renamed from: f */
    public final /* synthetic */ hu1 f110891f;

    public q5(s5 s5Var, zd2.q6 q6Var, hu1 hu1Var) {
        this.f110889d = s5Var;
        this.f110890e = q6Var;
        this.f110891f = hu1Var;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        zd2.q6 q6Var;
        s5 s5Var = this.f110889d;
        TextView textView = s5Var.f110946o;
        if (textView == null || (q6Var = this.f110890e) == null) {
            return;
        }
        if (!md2.k4.f304092a.T1(this.f110891f)) {
            s5Var.R3(q6Var, textView);
            return;
        }
        Context contextB3 = s5Var.B3();
        d05.z zVar = d05.z.f207384a;
        if (!(contextB3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((w7) zVar.a((AppCompatActivity) contextB3).a(w7.class)).L3(false);
        if (q6Var.d()) {
            textView.setText(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getString(R.string.eha));
        } else {
            s5Var.R3(q6Var, textView);
        }
    }
}
