package com.tencent.mm.plugin.product.ui;

import android.graphics.Bitmap;
import android.view.LayoutInflater;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes12.dex */
public class a0 implements s20.e {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f144462d;

    /* renamed from: e, reason: collision with root package name */
    public final String f144463e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ b0 f144464f;

    public a0(b0 b0Var, String str) {
        this.f144464f = b0Var;
        this.f144462d = null;
        this.f144463e = str;
        ImageView imageView = (ImageView) ((LayoutInflater) b0Var.f144466d.getSystemService("layout_inflater")).inflate(R.layout.cab, (ViewGroup) null);
        this.f144462d = imageView;
        s20.f fVar = (s20.f) bv4.n0.c(s20.f.class);
        o oVar = new o(str);
        ((r20.e) fVar).getClass();
        imageView.setImageBitmap(yy0.w0.d(oVar));
        imageView.setOnClickListener(new y(this, b0Var));
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        String str2 = this.f144463e;
        if (str2 != null && str.equals(str2)) {
            this.f144462d.post(new z(this, bitmap));
        }
    }
}
