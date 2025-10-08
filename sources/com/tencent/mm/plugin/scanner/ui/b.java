package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class b extends Preference implements s20.e {
    public View K;
    public TextView L;
    public ImageView M;
    public String N;
    public String P;

    public b(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.P = null;
        this.G = R.layout.chz;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View B(View view, ViewGroup viewGroup) {
        if (this.K == null) {
            this.K = G(viewGroup);
        }
        F(this.K);
        return this.K;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.L = (TextView) view.findViewById(R.id.f40708d02);
        this.M = (ImageView) view.findViewById(R.id.f39289hh);
        if (x8.K0(this.P)) {
            this.L.setVisibility(8);
        } else {
            this.L.setText(this.P);
            this.L.setVisibility(0);
        }
        if (x8.K0(this.N)) {
            return;
        }
        go3.j3 j3Var = new go3.j3(this.N);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD = yy0.w0.d(j3Var);
        if (bitmapD == null || bitmapD.isRecycled()) {
            return;
        }
        this.M.setImageBitmap(bitmapD);
        this.M.setVisibility(0);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(str) || !str.equals(this.N) || bitmap == null || bitmap.isRecycled() || this.M == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.x3.h(new a(this, bitmap));
    }
}
