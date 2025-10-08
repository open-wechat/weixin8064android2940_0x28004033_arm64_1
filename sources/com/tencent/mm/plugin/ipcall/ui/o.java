package com.tencent.mm.plugin.ipcall.ui;

import android.graphics.Typeface;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.ls6;

/* loaded from: classes10.dex */
public class o {

    /* renamed from: a, reason: collision with root package name */
    public n f134474a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f134475b;

    /* renamed from: c, reason: collision with root package name */
    public final EditText f134476c;

    /* renamed from: d, reason: collision with root package name */
    public final View f134477d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f134478e;

    /* renamed from: f, reason: collision with root package name */
    public final View f134479f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f134480g;

    /* renamed from: h, reason: collision with root package name */
    public final TextView f134481h;

    /* renamed from: i, reason: collision with root package name */
    public final MMActivity f134482i;

    /* renamed from: j, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.g5 f134483j;

    /* renamed from: k, reason: collision with root package name */
    public String f134484k;

    /* renamed from: l, reason: collision with root package name */
    public String f134485l;

    /* renamed from: n, reason: collision with root package name */
    public String f134487n;

    /* renamed from: o, reason: collision with root package name */
    public String f134488o;

    /* renamed from: p, reason: collision with root package name */
    public LinkedList f134489p;

    /* renamed from: v, reason: collision with root package name */
    public String f134495v;

    /* renamed from: m, reason: collision with root package name */
    public String f134486m = "";

    /* renamed from: q, reason: collision with root package name */
    public long f134490q = 0;

    /* renamed from: r, reason: collision with root package name */
    public boolean f134491r = false;

    /* renamed from: s, reason: collision with root package name */
    public final Runnable f134492s = new e(this);

    /* renamed from: t, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f134493t = new com.tencent.mm.sdk.platformtools.q3("IPCallDialQueryPhoneNumber");

    /* renamed from: u, reason: collision with root package name */
    public boolean f134494u = false;

    public o(MMActivity mMActivity, EditText editText, TextView textView, View view, DialPad dialPad, ImageButton imageButton, TextView textView2, View view2, TextView textView3, TextView textView4) {
        f fVar = new f(this);
        this.f134495v = "";
        this.f134482i = mMActivity;
        this.f134476c = editText;
        this.f134475b = textView;
        this.f134477d = view;
        this.f134478e = textView2;
        this.f134479f = view2;
        this.f134480g = textView3;
        this.f134481h = textView4;
        this.f134483j = new com.tencent.mm.sdk.platformtools.g5();
        this.f134485l = cz2.f.f();
        String string = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("IPCall_LastInputPref", 0).getString("IPCall_LastInputCountryName", "");
        this.f134484k = x8.K0(string) ? cz2.c.f(cz2.c.h()) : string;
        textView.addTextChangedListener(fVar);
        textView.setText("+" + this.f134485l);
        dialPad.setDialButtonClickListener(new g(this));
        view.setOnClickListener(new h(this));
        view.setOnLongClickListener(new i(this));
        textView.setOnClickListener(new j(this));
        imageButton.setOnClickListener(new k(this));
        editText.setHorizontallyScrolling(true);
        editText.setOnClickListener(new l(this));
        editText.addTextChangedListener(new m(this));
        if (eo.h.c(16)) {
            textView.setTypeface(Typeface.create("sans-serif-light", 0));
            editText.setTypeface(Typeface.create("sans-serif-light", 0));
            textView2.setTypeface(Typeface.create("sans-serif-light", 0));
        }
    }

    public final String a(String str, String str2) {
        String strF = this.f134483j.f(str, cz2.f.i(str2));
        return x8.K0(strF) ? str2 : strF;
    }

    public void b() {
        com.tencent.mm.sdk.platformtools.q3 q3Var = this.f134493t;
        Runnable runnable = this.f134492s;
        q3Var.removeCallbacks(runnable);
        q3Var.postDelayed(runnable, 500L);
    }

    public void c(String str) {
        this.f134485l = str;
        TextView textView = this.f134475b;
        if (textView != null) {
            textView.setText("+" + str);
        }
    }

    public void d(LinkedList linkedList) {
        boolean z16;
        LinkedList linkedList2;
        this.f134489p = linkedList;
        String strReplace = this.f134475b.getText().toString().replace("+", "");
        if (!cz2.c.l(strReplace) || (linkedList2 = this.f134489p) == null || linkedList2.size() <= 0) {
            z16 = false;
        } else {
            String strG = cz2.c.g(strReplace);
            Iterator it = this.f134489p.iterator();
            while (it.hasNext()) {
                ls6 ls6Var = (ls6) it.next();
                if (ls6Var != null && ls6Var.f404382e.equals(strG)) {
                    z16 = true;
                    break;
                }
            }
            z16 = false;
        }
        TextView textView = this.f134481h;
        if (z16) {
            textView.setVisibility(0);
        } else {
            textView.setVisibility(8);
        }
    }

    public void e(String str, int i16) {
        EditText editText = this.f134476c;
        editText.setText(str);
        if (!x8.K0(str)) {
            if (i16 == -1) {
                editText.setSelection(editText.getText().length());
            } else if (this.f134494u) {
                if (i16 <= 0 || i16 > editText.getText().length()) {
                    editText.setSelection(editText.getText().length());
                } else {
                    editText.setSelection(i16);
                }
            }
        }
        this.f134486m = str;
    }
}
