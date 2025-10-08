package androidx.recyclerview.widget;

import android.view.View;

/* loaded from: classes14.dex */
public class h1 {

    /* renamed from: a, reason: collision with root package name */
    public t1 f7762a;

    /* renamed from: b, reason: collision with root package name */
    public int f7763b;

    /* renamed from: c, reason: collision with root package name */
    public int f7764c;

    /* renamed from: d, reason: collision with root package name */
    public boolean f7765d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f7766e;

    public h1() {
        d();
    }

    public void a() {
        this.f7764c = this.f7765d ? this.f7762a.g() : this.f7762a.k();
    }

    public void b(View view, int i16) {
        if (this.f7765d) {
            this.f7764c = this.f7762a.b(view) + this.f7762a.m();
        } else {
            this.f7764c = this.f7762a.e(view);
        }
        this.f7763b = i16;
    }

    public void c(View view, int i16) {
        int iM = this.f7762a.m();
        if (iM >= 0) {
            b(view, i16);
            return;
        }
        this.f7763b = i16;
        if (this.f7765d) {
            int iG = (this.f7762a.g() - iM) - this.f7762a.b(view);
            this.f7764c = this.f7762a.g() - iG;
            if (iG > 0) {
                int iC = this.f7764c - this.f7762a.c(view);
                int iK = this.f7762a.k();
                int iMin = iC - (iK + Math.min(this.f7762a.e(view) - iK, 0));
                if (iMin < 0) {
                    this.f7764c += Math.min(iG, -iMin);
                    return;
                }
                return;
            }
            return;
        }
        int iE = this.f7762a.e(view);
        int iK2 = iE - this.f7762a.k();
        this.f7764c = iE;
        if (iK2 > 0) {
            int iG2 = (this.f7762a.g() - Math.min(0, (this.f7762a.g() - iM) - this.f7762a.b(view))) - (iE + this.f7762a.c(view));
            if (iG2 < 0) {
                this.f7764c -= Math.min(iK2, -iG2);
            }
        }
    }

    public void d() {
        this.f7763b = -1;
        this.f7764c = Integer.MIN_VALUE;
        this.f7765d = false;
        this.f7766e = false;
    }

    public String toString() {
        return "AnchorInfo{mPosition=" + this.f7763b + ", mCoordinate=" + this.f7764c + ", mLayoutFromEnd=" + this.f7765d + ", mValid=" + this.f7766e + '}';
    }
}
