package com.tencent.mm.plugin.appbrand.widget.input;

import android.view.ViewGroup;
import com.tencent.mm.plugin.appbrand.page.za;

/* loaded from: classes8.dex */
public final class r {

    /* renamed from: b, reason: collision with root package name */
    public static final r f86375b = new r();

    /* renamed from: a, reason: collision with root package name */
    public final q f86376a = new q(null);

    public void a(za zaVar) {
        if (zaVar == null) {
            return;
        }
        this.f86376a.f86369a.delete(zaVar.hashCode());
        try {
            zaVar.getWrapperView().setFocusable(true);
            zaVar.getWrapperView().setFocusableInTouchMode(true);
            zaVar.getContentView().setFocusable(true);
            zaVar.getContentView().setFocusableInTouchMode(true);
        } catch (NullPointerException unused) {
        }
    }

    public void b(za zaVar) {
        if (zaVar == null) {
            return;
        }
        q qVar = this.f86376a;
        qVar.f86369a.put(zaVar.hashCode(), qVar.f86369a.get(zaVar.hashCode(), 0) + 1);
        try {
            zaVar.getWrapperView().setFocusable(false);
            zaVar.getWrapperView().setFocusableInTouchMode(false);
            zaVar.getContentView().setFocusable(false);
            zaVar.getContentView().setFocusableInTouchMode(false);
            if (zaVar.getWrapperView() instanceof ViewGroup) {
                ((ViewGroup) zaVar.getWrapperView()).setDescendantFocusability(393216);
            }
        } catch (NullPointerException unused) {
        }
    }

    public void c(za zaVar) {
        if (zaVar == null) {
            return;
        }
        q qVar = this.f86376a;
        int i16 = qVar.f86369a.get(zaVar.hashCode(), 0) - 1;
        if (i16 <= 0) {
            a(zaVar);
        } else {
            qVar.f86369a.put(zaVar.hashCode(), i16);
        }
    }
}
