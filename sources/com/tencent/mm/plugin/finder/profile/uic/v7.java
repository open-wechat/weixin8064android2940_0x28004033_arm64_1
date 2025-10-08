package com.tencent.mm.plugin.finder.profile.uic;

import android.app.Activity;
import android.view.View;
import android.widget.LinearLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class v7 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LinearLayout f117408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ lb f117409e;

    public v7(LinearLayout linearLayout, lb lbVar) {
        this.f117408d = linearLayout;
        this.f117409e = lbVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        View view = this.f117408d;
        int measuredHeight = view.getMeasuredHeight();
        while (view.getId() != R.id.gyg) {
            measuredHeight += view.getTop();
            Object parent = view.getParent();
            view = parent instanceof View ? (View) parent : null;
            if (view == null) {
                break;
            }
        }
        lb lbVar = this.f117409e;
        int measuredHeight2 = measuredHeight + lbVar.W3().L.getMeasuredHeight();
        if (measuredHeight2 > 0) {
            Activity context = lbVar.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            i0 i0Var = (i0) zVar.a((AppCompatActivity) context).e(i0.class);
            if (i0Var == null) {
                return;
            }
            i0Var.M = measuredHeight2;
        }
    }
}
