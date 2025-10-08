package com.tencent.mm.plugin.finder.profile.widget;

import android.view.MenuItem;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import tw4.t4;
import tw4.u7;
import wq4.rv1;
import yc2.n4;

/* loaded from: classes2.dex */
public final class r1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f117835d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ s1 f117836e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f117837f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ di5.a f117838g;

    public r1(rv1 rv1Var, s1 s1Var, String str, di5.a aVar) {
        this.f117835d = rv1Var;
        this.f117836e = s1Var;
        this.f117837f = str;
        this.f117838g = aVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() == 4) {
            rv1 rv1Var = this.f117835d;
            rv1Var.set(1, 1);
            lf0.g gVar = new lf0.g();
            gVar.s("source_type", 0);
            gVar.o("notice_type", 1);
            s1 s1Var = this.f117836e;
            gVar.s("ref_page_type", s1Var.H);
            y00.w0 w0Var = (y00.w0) bv4.n0.c(y00.w0.class);
            n4 n4Var = n4.f434174g;
            String str = s1Var.f117853f;
            String string = rv1Var.getString(3);
            if (string == null) {
                string = "";
            }
            String string2 = rv1Var.getString(4);
            String string3 = gVar.toString();
            long jD = s1Var.d();
            int iC = s1Var.c();
            kotlin.jvm.internal.o.d(w0Var);
            y00.w0.f4(w0Var, n4Var, this.f117837f, 0L, 0, str, null, null, null, null, string, string3, string2, null, jD, iC, null, 37344, null);
            this.f117838g.invoke();
            AppCompatActivity appCompatActivity = s1Var.f117849b;
            u7.i(appCompatActivity, appCompatActivity.getString(R.string.cn8), R.raw.icons_filled_done);
        }
    }
}
