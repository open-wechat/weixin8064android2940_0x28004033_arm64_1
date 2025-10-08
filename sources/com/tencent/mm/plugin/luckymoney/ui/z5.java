package com.tencent.mm.plugin.luckymoney.ui;

import android.widget.TextView;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes10.dex */
public class z5 {

    /* renamed from: a, reason: collision with root package name */
    public final List f139084a = new LinkedList();

    /* renamed from: b, reason: collision with root package name */
    public boolean f139085b = false;

    /* renamed from: c, reason: collision with root package name */
    public boolean f139086c = false;

    /* renamed from: d, reason: collision with root package name */
    public TextView f139087d;

    public boolean a(int i16, boolean z16) {
        TextView textView;
        this.f139086c = false;
        this.f139085b = false;
        int i17 = 0;
        while (true) {
            List list = this.f139084a;
            if (i17 >= ((LinkedList) list).size()) {
                break;
            }
            a6 a6Var = (a6) ((LinkedList) list).get(i17);
            int iC = a6Var.c();
            if (iC != 0) {
                a6Var.a();
                g(a6Var.d(iC));
                this.f139086c = true;
            } else {
                a6Var.b();
            }
            i17++;
        }
        if (!this.f139086c && (textView = this.f139087d) != null) {
            textView.setVisibility(8);
            this.f139085b = false;
        }
        return this.f139086c;
    }

    public boolean b() {
        TextView textView;
        this.f139086c = false;
        this.f139085b = false;
        int i16 = 0;
        while (true) {
            List list = this.f139084a;
            if (i16 >= ((LinkedList) list).size()) {
                break;
            }
            a6 a6Var = (a6) ((LinkedList) list).get(i16);
            int iE = a6Var.e();
            if (iE == 0 || this.f139086c) {
                a6Var.b();
            } else {
                a6Var.a();
                g(a6Var.d(iE));
                this.f139086c = true;
            }
            i16++;
        }
        if (!this.f139086c && (textView = this.f139087d) != null) {
            textView.setVisibility(8);
            this.f139085b = false;
        }
        return this.f139086c;
    }

    public boolean c() {
        int i16 = 0;
        while (true) {
            List list = this.f139084a;
            if (i16 >= ((LinkedList) list).size()) {
                return false;
            }
            if (((a6) ((LinkedList) list).get(i16)).c() != 0) {
                return true;
            }
            i16++;
        }
    }

    public void d(a6 a6Var) {
        if (a6Var == null) {
            return;
        }
        List list = this.f139084a;
        if (((LinkedList) list).contains(a6Var)) {
            return;
        }
        ((LinkedList) list).add(a6Var);
    }

    public void e() {
        ((LinkedList) this.f139084a).clear();
    }

    public void f(String str) {
        if (this.f139087d != null && !com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            this.f139087d.setText(str);
            this.f139087d.setVisibility(0);
            this.f139085b = true;
        } else {
            TextView textView = this.f139087d;
            if (textView != null) {
                textView.setVisibility(8);
                this.f139085b = false;
            }
        }
    }

    public void g(String str) {
        if (this.f139087d == null || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        if (!this.f139085b) {
            this.f139087d.setText(str);
        }
        this.f139087d.setVisibility(0);
        this.f139087d.sendAccessibilityEvent(32768);
        this.f139085b = true;
    }
}
