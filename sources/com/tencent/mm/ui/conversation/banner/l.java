package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public class l extends yp4.b {

    /* renamed from: m */
    public final String f194640m;

    /* renamed from: n */
    public final String f194641n;

    public l(Context context, String str, String str2) {
        super(context);
        this.f194640m = null;
        this.f194641n = null;
        this.f194640m = str;
        this.f194641n = str2;
        g();
    }

    @Override // yp4.b
    public void a() {
    }

    @Override // yp4.b
    public int c() {
        return R.layout.xx;
    }

    @Override // yp4.b
    public void i(View view) {
        ImageView imageView = (ImageView) view.findViewById(R.id.bk9);
        view.setOnClickListener(new k(this));
        imageView.setImageBitmap(((com.tencent.mm.feature.avatar.w) ((rt.c0) bv4.n0.c(rt.c0.class))).Ba(this.f194640m, true));
    }
}
