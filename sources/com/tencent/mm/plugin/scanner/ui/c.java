package com.tencent.mm.plugin.scanner.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.base.preference.Preference;

/* loaded from: classes9.dex */
public class c extends Preference implements s20.e {
    public View K;
    public ImageView L;
    public String M;
    public final Context N;
    public com.tencent.mm.ui.base.preference.r P;

    public c(Context context) {
        super(context);
        this.K = null;
        this.L = null;
        this.G = R.layout.f45375ca1;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
        this.N = context;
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
        this.L = (ImageView) view.findViewById(R.id.af6);
        if (x8.K0(this.M)) {
            return;
        }
        go3.j3 j3Var = new go3.j3(this.M);
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD = yy0.w0.d(j3Var);
        if (bitmapD == null || bitmapD.isRecycled()) {
            this.L.setBackgroundColor(this.N.getResources().getColor(R.color.f36051t9));
            this.L.setImageBitmap(null);
        } else {
            this.L.setImageBitmap(bitmapD);
            this.L.setBackgroundColor(0);
        }
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (x8.K0(str) || !str.equals(this.M) || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        this.L.setImageBitmap(bitmap);
        this.L.setBackgroundColor(0);
        com.tencent.mm.ui.base.preference.r rVar = this.P;
        if (rVar != null) {
            ((com.tencent.mm.ui.base.preference.h0) rVar).notifyDataSetChanged();
        }
    }
}
