package com.tencent.mm.plugin.finder.live.viewmodel;

import android.widget.ProgressBar;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.feed.ui.FinderLiveVisitorRoleUI;
import wq4.ms0;
import wq4.zx2;

/* loaded from: classes3.dex */
public final class d8 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ e8 f110589d;

    /* renamed from: e */
    public final /* synthetic */ AppCompatActivity f110590e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d8(e8 e8Var, AppCompatActivity appCompatActivity) {
        super(2);
        this.f110589d = e8Var;
        this.f110590e = appCompatActivity;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        a8 item = (a8) obj;
        boolean zBooleanValue = ((Boolean) obj2).booleanValue();
        kotlin.jvm.internal.o.g(item, "item");
        e8 e8Var = this.f110589d;
        ProgressBar progressBar = e8Var.f110629e;
        if (progressBar != null) {
            progressBar.setVisibility(0);
        }
        Integer numValueOf = Integer.valueOf(zBooleanValue ? 1 : 0);
        zx2 zx2Var = item.f110493d;
        zx2Var.set(2, numValueOf);
        rb2.e1 e1Var = rb2.f1.f343955u;
        String string = zx2Var.getString(0);
        if (string == null) {
            string = "";
        }
        ms0 ms0VarB = e1Var.b(string, zBooleanValue);
        new rb2.f1(e8Var.f110632h, e8Var.f110633i, this.f110590e instanceof FinderLiveVisitorRoleUI ? 1 : 2, ms0VarB).j().K(new c8(e8Var, zBooleanValue, item));
        return oh5.f0.f319900a;
    }
}
