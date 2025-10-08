package com.tencent.mm.plugin.finder.viewmodel.component;

import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class t20 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f127828d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ t40 f127829e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f127830f;

    public t20(Bitmap bitmap, t40 t40Var, TextView textView) {
        this.f127828d = bitmap;
        this.f127829e = t40Var;
        this.f127830f = textView;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Bitmap bitmap = this.f127828d;
        if (bitmap != null) {
            t40 t40Var = this.f127829e;
            int dimension = (int) t40Var.getContext().getResources().getDimension(R.dimen.f36518cz);
            TextView textView = this.f127830f;
            if (textView == null) {
                return;
            }
            String string = t40Var.getContext().getString(R.string.cuo);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            textView.setText(j42.q0.j(string, t40Var.getContext(), '#', new BitmapDrawable(bitmap), R.color.a0c, dimension));
        }
    }
}
