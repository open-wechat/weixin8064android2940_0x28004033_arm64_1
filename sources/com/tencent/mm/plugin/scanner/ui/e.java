package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;
import java.io.IOException;

/* loaded from: classes9.dex */
public class e extends Preference implements s20.e {
    public View K;
    public ImageView L;
    public TextView M;
    public TextView N;
    public String P;
    public String Q;
    public String R;

    public e(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.M = null;
        this.N = null;
        this.G = R.layout.f45377ca3;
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
        this.L = (ImageView) view.findViewById(R.id.c6k);
        this.M = (TextView) view.findViewById(R.id.c7q);
        this.N = (TextView) view.findViewById(R.id.c6p);
        if (x8.K0(this.P)) {
            this.L.setVisibility(8);
        } else {
            go3.j3 j3Var = new go3.j3(this.P);
            ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
            Bitmap bitmapD = yy0.w0.d(j3Var);
            if (bitmapD == null || bitmapD.isRecycled()) {
                try {
                    this.L.setImageBitmap(com.tencent.mm.sdk.platformtools.j.c(com.tencent.mm.sdk.platformtools.a3.f181960a.getAssets().open("avatar/default_nor_avatar.png"), is4.a.g(null)));
                } catch (IOException unused) {
                    this.L.setImageBitmap(null);
                }
            } else {
                this.L.setImageBitmap(bitmapD);
                this.L.setBackgroundColor(0);
            }
        }
        boolean zK0 = x8.K0(this.R);
        Context context = this.f186180d;
        if (zK0) {
            this.M.setVisibility(8);
        } else {
            TextView textView = this.M;
            x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
            String str = this.R;
            float textSize = this.M.getTextSize();
            ((w90.e) xVar).getClass();
            textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        }
        if (x8.K0(this.Q)) {
            this.N.setVisibility(8);
        } else {
            this.N.setText(this.Q);
        }
        if (x8.K0(this.R) && x8.K0(this.P)) {
            LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.c6o);
            ViewGroup.LayoutParams layoutParams = linearLayout.getLayoutParams();
            layoutParams.height = context.getResources().getDimensionPixelSize(R.dimen.a7v);
            linearLayout.setPadding(com.tencent.mm.sdk.platformtools.j.d(context, 9.0f), 0, 0, 0);
            linearLayout.setLayoutParams(layoutParams);
        }
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(str) || !str.equals(this.P) || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.L.setImageBitmap(bitmap);
        this.L.setBackgroundColor(0);
    }
}
