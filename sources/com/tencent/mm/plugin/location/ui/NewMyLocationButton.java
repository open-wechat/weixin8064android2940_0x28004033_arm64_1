package com.tencent.mm.plugin.location.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import b13.j;
import bv4.n0;
import c13.h;
import com.tencent.mm.R;
import n20.e;
import o20.g;
import ru0.c;
import ru0.p;

/* loaded from: classes13.dex */
public class NewMyLocationButton extends FrameLayout {

    /* renamed from: d */
    public final Context f135948d;

    /* renamed from: e */
    public ImageButton f135949e;

    /* renamed from: f */
    public LinearLayout f135950f;

    /* renamed from: g */
    public h f135951g;

    /* renamed from: h */
    public boolean f135952h;

    /* renamed from: i */
    public final c f135953i;

    public NewMyLocationButton(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.f135952h = true;
        this.f135953i = new j(this);
        this.f135948d = context;
        a();
    }

    public final void a() {
        View viewInflate = View.inflate(this.f135948d, R.layout.c7p, this);
        this.f135949e = (ImageButton) viewInflate.findViewById(R.id.k9o);
        this.f135950f = (LinearLayout) viewInflate.findViewById(R.id.k9x);
    }

    public void setAnimToSelf(boolean z16) {
        this.f135952h = z16;
    }

    @Override // android.view.View
    public void setOnClickListener(View.OnClickListener onClickListener) {
        this.f135949e.setOnClickListener(onClickListener);
    }

    public void setProgressBar(h hVar) {
        this.f135951g = hVar;
        this.f135950f.setVisibility(0);
        this.f135949e.setVisibility(8);
        ((e) ((g) n0.c(g.class))).getClass();
        p.d().h(this.f135953i, true);
    }

    @Override // android.view.View
    public void setSelected(boolean z16) {
        if (z16 != this.f135949e.isSelected()) {
            this.f135949e.setSelected(z16);
        }
    }

    public NewMyLocationButton(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f135952h = true;
        this.f135953i = new j(this);
        this.f135948d = context;
        a();
    }
}
