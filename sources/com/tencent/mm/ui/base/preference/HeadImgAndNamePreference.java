package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.uf;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class HeadImgAndNamePreference extends Preference {
    public final int K;
    public ImageView L;
    public View M;
    public TextView N;
    public String P;
    public boolean Q;
    public boolean R;
    public p S;

    public HeadImgAndNamePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.L == null) {
            this.L = (ImageView) view.findViewById(R.id.h9k);
        }
        if (this.N == null) {
            this.N = (TextView) view.findViewById(R.id.kc6);
        }
        if (this.M == null) {
            this.M = view.findViewById(R.id.f42238jc0);
        }
        String str = this.P;
        if (str != null) {
            p pVar = this.S;
            if (pVar != null) {
                ((uf) pVar).a(str, this.L, this.Q);
            } else if (this.Q) {
                x05.a.b(this.L, str);
            } else {
                x05.a.a(this.L, str);
            }
            this.P = null;
        }
        if (this.R) {
            this.N.setVisibility(8);
            View view2 = this.M;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/base/preference/HeadImgAndNamePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/base/preference/HeadImgAndNamePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean z16 = this.Q;
            Context context = this.f186180d;
            if (z16) {
                this.M.setBackground(context.getDrawable(R.drawable.azb));
            } else {
                this.M.setBackground(context.getDrawable(R.drawable.az_));
            }
        } else {
            View view3 = this.M;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/base/preference/HeadImgAndNamePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/base/preference/HeadImgAndNamePreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.N.setVisibility(0);
        }
        RelativeLayout relativeLayout = (RelativeLayout) view.findViewById(R.id.jlx);
        int i16 = this.K;
        if (i16 != -1) {
            relativeLayout.setMinimumHeight(i16);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        View.inflate(this.f186180d, R.layout.bzb, viewGroup2);
        this.L = (ImageView) viewG.findViewById(R.id.h9k);
        this.M = viewG.findViewById(R.id.f42239jc1);
        this.N = (TextView) viewG.findViewById(R.id.f40666cu2);
        return viewG;
    }

    public HeadImgAndNamePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = -1;
        this.R = false;
        this.S = null;
        this.G = R.layout.byv;
    }
}
