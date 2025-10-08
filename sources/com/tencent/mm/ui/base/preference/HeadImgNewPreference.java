package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.jf;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public final class HeadImgNewPreference extends Preference {
    public final int K;
    public ImageView L;
    public TextView M;
    public View N;
    public String P;
    public boolean Q;
    public View.OnClickListener R;
    public boolean S;
    public q T;

    public HeadImgNewPreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        if (this.L == null) {
            this.L = (ImageView) view.findViewById(R.id.h9k);
        }
        if (this.M == null) {
            this.M = (TextView) view.findViewById(R.id.kc6);
        }
        if (this.N == null) {
            this.N = view.findViewById(R.id.f42238jc0);
        }
        View.OnClickListener onClickListener = this.R;
        if (onClickListener != null) {
            this.N.setOnClickListener(onClickListener);
        }
        String str = this.P;
        if (str != null) {
            q qVar = this.T;
            if (qVar != null) {
                ((jf) qVar).a(str, this.L, this.Q);
            } else if (this.Q) {
                x05.a.b(this.L, str);
            } else {
                x05.a.a(this.L, str);
            }
            this.P = null;
        }
        if (this.S) {
            this.M.setVisibility(8);
            View view2 = this.N;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/ui/base/preference/HeadImgNewPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/ui/base/preference/HeadImgNewPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            boolean z16 = this.Q;
            Context context = this.f186180d;
            if (z16) {
                this.N.setBackground(context.getDrawable(R.drawable.azb));
            } else {
                this.N.setBackground(context.getDrawable(R.drawable.az_));
            }
        } else {
            View view3 = this.N;
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/base/preference/HeadImgNewPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/ui/base/preference/HeadImgNewPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            this.M.setVisibility(0);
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
        View.inflate(this.f186180d, R.layout.bza, viewGroup2);
        this.L = (ImageView) viewG.findViewById(R.id.h9k);
        this.M = (TextView) viewG.findViewById(R.id.kc6);
        this.N = viewG.findViewById(R.id.f42238jc0);
        return viewG;
    }

    public void T(String str) {
        this.P = null;
        ImageView imageView = this.L;
        if (imageView != null) {
            q qVar = this.T;
            if (qVar != null) {
                ((jf) qVar).a(str, imageView, this.Q);
            } else if (this.Q) {
                x05.a.b(imageView, str);
            } else {
                x05.a.a(imageView, str);
            }
        } else {
            this.P = str;
        }
        if (str == null) {
            this.S = false;
        } else {
            this.S = true;
        }
    }

    public HeadImgNewPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public HeadImgNewPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = -1;
        this.S = false;
        this.T = null;
        this.G = R.layout.byv;
    }
}
