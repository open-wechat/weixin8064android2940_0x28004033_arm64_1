package com.tencent.mm.ui.base.preference;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes7.dex */
public class KeyValuePreference extends Preference {
    public TextView K;
    public TextView L;
    public LinearLayout M;
    public boolean N;
    public boolean P;
    public boolean Q;
    public String R;
    public boolean S;
    public boolean T;
    public int U;
    public int V;
    public int W;
    public ImageView X;
    public Drawable Y;
    public View Z;

    /* renamed from: p0, reason: collision with root package name */
    public final List f186169p0;

    /* renamed from: x0, reason: collision with root package name */
    public int f186170x0;

    /* renamed from: y0, reason: collision with root package name */
    public int f186171y0;

    public KeyValuePreference(Context context) {
        this(context, null);
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        LinearLayout linearLayout;
        super.F(view);
        View viewFindViewById = view.findViewById(R.id.m7k);
        this.Z = viewFindViewById;
        if (this.f186182f != null) {
            viewFindViewById.setOnClickListener(new w(this));
        }
        this.K = (TextView) view.findViewById(android.R.id.summary);
        this.M = (LinearLayout) view.findViewById(R.id.nsc);
        TextView textView = this.K;
        if (textView != null) {
            textView.setSingleLine(this.N);
            if (this.T) {
                this.M.setGravity(this.V);
            }
        }
        if (this.Q) {
            this.H = R.layout.f45315c10;
        }
        this.L = (TextView) view.findViewById(android.R.id.title);
        if (!x8.K0(this.R)) {
            this.L.setText(this.R);
        }
        TextView textView2 = this.L;
        Context context = this.f186180d;
        if (textView2 != null) {
            ViewGroup.LayoutParams layoutParams = textView2.getLayoutParams();
            int iH = this.f186170x0;
            if (iH == 0) {
                iH = is4.a.h(context, R.dimen.f36598f7);
            }
            layoutParams.width = iH;
            this.L.setLayoutParams(layoutParams);
        }
        ImageView imageView = (ImageView) view.findViewById(R.id.h9o);
        this.X = imageView;
        if (this.Y != null) {
            imageView.setVisibility(this.W);
            this.X.setImageDrawable(this.Y);
        } else {
            imageView.setVisibility(8);
        }
        if (this.S && (linearLayout = (LinearLayout) view.findViewById(R.id.cg7)) != null) {
            linearLayout.setGravity(this.U);
        }
        List<View> list = this.f186169p0;
        if (((LinkedList) list).size() > 0) {
            LinearLayout linearLayout2 = (LinearLayout) view.findViewById(R.id.nsc);
            linearLayout2.removeAllViews();
            for (View view2 : list) {
                ViewGroup viewGroup = (ViewGroup) view2.getParent();
                if (viewGroup != null) {
                    viewGroup.removeView(view2);
                }
                linearLayout2.addView(view2);
            }
        }
        if (this.P) {
            LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) this.L.getLayoutParams();
            layoutParams2.gravity = 48;
            layoutParams2.topMargin = is4.a.f(context, R.dimen.f36506cn);
            this.L.setLayoutParams(layoutParams2);
            oj.p0(this.L.getPaint());
            this.L.setTextSize(0, is4.a.h(context, R.dimen.f36662gz));
            this.K.setTextSize(0, is4.a.h(context, R.dimen.f36662gz));
            this.K.setTextColor(is4.a.d(context, R.color.agv));
        }
        int i16 = this.f186171y0;
        if (i16 > 0) {
            this.K.setMaxLines(i16);
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        View viewG = super.G(viewGroup);
        LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
        ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
        viewGroup2.removeAllViews();
        layoutInflater.inflate(R.layout.bzk, viewGroup2);
        return viewG;
    }

    public void T(View view) {
        ((LinkedList) this.f186169p0).add(view);
    }

    public void V() {
        ((LinkedList) this.f186169p0).clear();
    }

    public void W(boolean z16) {
        this.Q = z16;
        if (z16) {
            this.H = R.layout.f45315c10;
        }
    }

    public void X(Drawable drawable) {
        this.Y = drawable;
    }

    public void Y(int i16) {
        this.W = i16;
    }

    public void Z(boolean z16) {
        this.N = z16;
    }

    public void a0(String str) {
        this.R = str;
    }

    public KeyValuePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
    }

    public KeyValuePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.N = true;
        this.P = false;
        this.Q = false;
        this.R = null;
        this.S = false;
        this.T = false;
        this.U = 17;
        this.V = 17;
        this.W = 0;
        this.X = null;
        this.Y = null;
        this.f186169p0 = new LinkedList();
        this.G = R.layout.byv;
    }
}
