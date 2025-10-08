package com.tencent.mm.xcompat.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public class a0 {

    /* renamed from: a, reason: collision with root package name */
    public k0 f201066a;

    /* renamed from: b, reason: collision with root package name */
    public int f201067b;

    /* renamed from: c, reason: collision with root package name */
    public int f201068c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f201069d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f201070e;

    public a0() {
        d();
    }

    public void a() {
        this.f201068c = this.f201069d ? this.f201066a.f() : this.f201066a.i();
    }

    public void b(View view, int i16) {
        if (this.f201069d) {
            int iA = this.f201066a.a(view);
            k0 k0Var = this.f201066a;
            this.f201068c = iA + (Integer.MIN_VALUE == k0Var.f201181b ? 0 : k0Var.j() - k0Var.f201181b);
        } else {
            this.f201068c = this.f201066a.d(view);
        }
        this.f201067b = i16;
    }

    public void c(View view, int i16) {
        k0 k0Var = this.f201066a;
        int iJ = Integer.MIN_VALUE == k0Var.f201181b ? 0 : k0Var.j() - k0Var.f201181b;
        if (iJ >= 0) {
            b(view, i16);
            return;
        }
        this.f201067b = i16;
        if (!this.f201069d) {
            int iD = this.f201066a.d(view);
            int i17 = iD - this.f201066a.i();
            this.f201068c = iD;
            if (i17 > 0) {
                int iF = (this.f201066a.f() - Math.min(0, (this.f201066a.f() - iJ) - this.f201066a.a(view))) - (iD + this.f201066a.b(view));
                if (iF < 0) {
                    this.f201068c -= Math.min(i17, -iF);
                    return;
                }
                return;
            }
            return;
        }
        int iF2 = (this.f201066a.f() - iJ) - this.f201066a.a(view);
        this.f201068c = this.f201066a.f() - iF2;
        if (iF2 > 0) {
            int iB = this.f201068c - this.f201066a.b(view);
            int i18 = this.f201066a.i();
            int iMin = iB - (i18 + Math.min(this.f201066a.d(view) - i18, 0));
            if (iMin < 0) {
                this.f201068c += Math.min(iF2, -iMin);
            }
        }
    }

    public void d() {
        this.f201067b = -1;
        this.f201068c = Integer.MIN_VALUE;
        this.f201069d = false;
        this.f201070e = false;
    }

    public String toString() {
        return "AnchorInfo{mPosition=" + this.f201067b + ", mCoordinate=" + this.f201068c + ", mLayoutFromEnd=" + this.f201069d + ", mValid=" + this.f201070e + '}';
    }
}
