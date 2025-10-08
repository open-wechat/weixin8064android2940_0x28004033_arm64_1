package com.tencent.mm.ui;

import android.text.SpannableString;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class qa implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f196385d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f196386e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f196387f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ y9 f196388g;

    public qa(y9 y9Var, boolean z16, String str, String str2) {
        this.f196388g = y9Var;
        this.f196385d = z16;
        this.f196386e = str;
        this.f196387f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        y9 y9Var = this.f196388g;
        View view = y9Var.f199231e;
        int i16 = this.f196385d ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/MMActivityController$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/ui/MMActivityController$4", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        String string = y9Var.f199261t.getString(R.string.f48134fz3);
        String string2 = this.f196386e;
        if (com.tencent.mm.sdk.platformtools.x8.K0(string2)) {
            string2 = y9Var.f199261t.getString(R.string.f47014bq2);
        }
        if (this.f196387f != null) {
            SpannableString spannableString = new SpannableString(string2 + string);
            spannableString.setSpan(new ForegroundColorSpan(-10119449), string2.length(), string2.length() + string.length(), 33);
            y9Var.f199233f.setText(spannableString);
        } else {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MMActivityController", "summerdiz url is null 2", null);
            y9Var.f199233f.setText(string2);
        }
        y9Var.f199231e.invalidate();
        y9Var.f199235g.invalidate();
    }
}
