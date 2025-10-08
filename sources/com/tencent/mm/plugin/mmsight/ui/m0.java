package com.tencent.mm.plugin.mmsight.ui;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class m0 implements t63.i {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ n0 f140569a;

    public m0(n0 n0Var) {
        this.f140569a = n0Var;
    }

    @Override // t63.i
    public void a() {
    }

    @Override // t63.i
    public void b(Bitmap bitmap) {
        if (bitmap != null) {
            ((ImageView) this.f140569a.f140574d.findViewById(R.id.h9o)).setImageBitmap(bitmap);
        }
    }
}
