package com.tencent.mm.plugin.wallet_payu.create.ui;

import android.content.Context;
import android.content.res.Resources;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.tencent.mm.R;
import com.tencent.mm.ui.base.MMAutoHeightViewPager;
import com.tencent.mm.ui.base.MMPageControlView;
import java.util.ArrayList;
import kg4.a;
import lg4.b;

/* loaded from: classes10.dex */
public class WalletPayUOpenIntroView extends LinearLayout {

    /* renamed from: d */
    public MMAutoHeightViewPager f171211d;

    /* renamed from: e */
    public MMPageControlView f171212e;

    /* renamed from: f */
    public ArrayList f171213f;

    /* renamed from: g */
    public final Context f171214g;

    /* renamed from: h */
    public a[] f171215h;

    public WalletPayUOpenIntroView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        this.f171214g = context;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c98, (ViewGroup) this, true);
        this.f171211d = (MMAutoHeightViewPager) viewInflate.findViewById(R.id.kod);
        MMPageControlView mMPageControlView = (MMPageControlView) viewInflate.findViewById(R.id.cii);
        this.f171212e = mMPageControlView;
        mMPageControlView.setVisibility(0);
        this.f171211d.setOnPageChangeListener(new lg4.a(this));
    }

    public void setPagerData(a[] aVarArr) throws Resources.NotFoundException {
        this.f171215h = aVarArr;
        this.f171213f = new ArrayList();
        if (this.f171215h != null) {
            for (int i16 = 0; i16 < this.f171215h.length; i16++) {
                this.f171213f.add(LayoutInflater.from(this.f171214g).inflate(R.layout.c99, (ViewGroup) null));
            }
        }
        this.f171211d.setAdapter(new b(this, null));
        MMPageControlView mMPageControlView = this.f171212e;
        a[] aVarArr2 = this.f171215h;
        mMPageControlView.f185916e = aVarArr2 == null ? 0 : aVarArr2.length;
        mMPageControlView.a(0);
    }

    public WalletPayUOpenIntroView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
