package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;

/* loaded from: classes3.dex */
public class p3 extends androidx.viewpager.widget.a {

    /* renamed from: d */
    public final Context f133258d;

    /* renamed from: e */
    public final String[] f133259e;

    /* renamed from: f */
    public final View[] f133260f;

    public p3(Context context, String[] strArr) {
        this.f133259e = new String[0];
        this.f133258d = context;
        if (strArr != null) {
            this.f133259e = strArr;
        }
        this.f133260f = new View[this.f133259e.length];
    }

    @Override // androidx.viewpager.widget.a
    public void destroyItem(ViewGroup viewGroup, int i16, Object obj) {
        viewGroup.removeView((View) obj);
    }

    @Override // androidx.viewpager.widget.a
    public int getCount() {
        return this.f133259e.length;
    }

    @Override // androidx.viewpager.widget.a
    public Object instantiateItem(ViewGroup viewGroup, int i16) {
        View[] viewArr = this.f133260f;
        View viewInflate = viewArr[i16];
        if (viewInflate == null) {
            viewInflate = View.inflate(this.f133258d, R.layout.bdl, null);
            viewArr[i16] = viewInflate;
            ImageView imageView = (ImageView) viewInflate.findViewById(R.id.glc);
            ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.gle);
            progressBar.setVisibility(0);
            vu0.a aVarB = vu0.a.b();
            String str = this.f133259e[i16];
            wu0.f fVar = new wu0.f();
            fVar.f417282c = true;
            aVarB.i(str, imageView, fVar.a(), new n3(this, progressBar));
        }
        viewGroup.addView(viewInflate);
        viewInflate.setOnClickListener(new o3(this));
        return viewInflate;
    }

    @Override // androidx.viewpager.widget.a
    public boolean isViewFromObject(View view, Object obj) {
        return view == obj;
    }
}
