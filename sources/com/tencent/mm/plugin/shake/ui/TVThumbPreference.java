package com.tencent.mm.plugin.shake.ui;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.preference.Preference;
import java.util.List;

/* loaded from: classes9.dex */
public class TVThumbPreference extends Preference implements yy0.r0 {
    public ImageView K;
    public ImageView L;
    public ImageView M;
    public com.tencent.mm.ui.base.preference.r N;
    public List P;

    public TVThumbPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.P = null;
        this.G = R.layout.d2i;
        this.H = 0;
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).aa(this);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        this.K = (ImageView) view.findViewById(R.id.o6u);
        this.L = (ImageView) view.findViewById(R.id.o6v);
        this.M = (ImageView) view.findViewById(R.id.o6w);
        List list = this.P;
        if (list == null || list.size() <= 0) {
            return;
        }
        lq3.h hVar = new lq3.h((String) this.P.get(0));
        this.K.setTag(hVar.d());
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD = yy0.w0.d(hVar);
        if (bitmapD != null && !bitmapD.isRecycled()) {
            this.K.setImageBitmap(bitmapD);
        }
        this.K.setVisibility(0);
        if (1 >= this.P.size()) {
            return;
        }
        lq3.h hVar2 = new lq3.h((String) this.P.get(1));
        this.L.setTag(hVar2.d());
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD2 = yy0.w0.d(hVar2);
        if (bitmapD2 != null && !bitmapD2.isRecycled()) {
            this.L.setImageBitmap(bitmapD2);
        }
        this.L.setVisibility(0);
        if (2 >= this.P.size()) {
            return;
        }
        lq3.h hVar3 = new lq3.h((String) this.P.get(2));
        this.M.setTag(hVar3.d());
        ((r20.e) ((s20.f) bv4.n0.c(s20.f.class))).getClass();
        Bitmap bitmapD3 = yy0.w0.d(hVar3);
        if (bitmapD3 != null && !bitmapD3.isRecycled()) {
            this.M.setImageBitmap(bitmapD3);
        }
        this.M.setVisibility(0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        return super.G(viewGroup);
    }

    @Override // s20.e
    public void K4(String str, Bitmap bitmap) {
        if (str == null || bitmap == null || bitmap.isRecycled()) {
            return;
        }
        ImageView imageView = this.K;
        if (imageView != null && imageView.getTag() != null && str.equals((String) this.K.getTag())) {
            this.K.post(new o1(this, bitmap));
            return;
        }
        ImageView imageView2 = this.L;
        if (imageView2 != null && imageView2.getTag() != null && str.equals((String) this.L.getTag())) {
            this.L.post(new p1(this, bitmap));
            return;
        }
        ImageView imageView3 = this.M;
        if (imageView3 == null || imageView3.getTag() == null || !str.equals((String) this.M.getTag())) {
            return;
        }
        this.M.post(new q1(this, bitmap));
    }

    public TVThumbPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }
}
