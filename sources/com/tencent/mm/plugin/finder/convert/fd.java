package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes.dex */
public final class fd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Bitmap f97767d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ c75.s0 f97768e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f97769f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ int f97770g;

    public fd(Bitmap bitmap, c75.s0 s0Var, TextView textView, int i16) {
        this.f97767d = bitmap;
        this.f97768e = s0Var;
        this.f97769f = textView;
        this.f97770g = i16;
    }

    @Override // java.lang.Runnable
    public final void run() throws Resources.NotFoundException {
        Bitmap bitmap = this.f97767d;
        if (bitmap != null) {
            c75.s0 s0Var = this.f97768e;
            int dimension = (int) s0Var.f20431e.getResources().getDimension(R.dimen.f36511cs);
            Object[] objArr = {Integer.valueOf(this.f97770g)};
            Context context = s0Var.f20431e;
            String string = context.getString(R.string.f47305cx3, objArr);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f97769f.setText(j42.q0.j(string, context, '#', new BitmapDrawable(bitmap), R.color.f35393an, dimension));
        }
    }
}
