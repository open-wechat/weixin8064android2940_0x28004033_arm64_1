package com.tencent.mm.pluginsdk.ui.preference;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.assist.i8;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import is4.a;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import pp2.f5;
import wq4.pj6;

/* loaded from: classes.dex */
public final class FinderRecentLikePreference extends Preference {
    public final String K;
    public final List L;
    public final MMActivity M;
    public pj6 N;
    public View P;

    public FinderRecentLikePreference(Context context) {
        this(context, null);
        this.M = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        super.F(view);
        List list = this.L;
        ((LinkedList) list).clear();
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9p));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9q));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9r));
        ((LinkedList) list).add((ImageView) view.findViewById(R.id.h9s));
        TextView textView = (TextView) view.findViewById(R.id.f39661rt);
        String str = this.K;
        if (!x8.K0(str)) {
            textView.setText(str);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = a.h(this.f186180d, R.dimen.f36598f7);
            textView.setLayoutParams(layoutParams);
        }
        T();
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.P == null) {
            View viewG = super.G(viewGroup);
            LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            layoutInflater.inflate(R.layout.bze, viewGroup2);
            this.P = viewG;
        }
        return this.P;
    }

    public void T() {
        List list = this.L;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setVisibility(8);
        }
        pj6 pj6Var = this.N;
        if (pj6Var != null) {
            int size = pj6Var.getList(1).size();
            for (int i16 = 0; i16 < size && i16 < ((LinkedList) list).size(); i16++) {
                ImageView imageView = (ImageView) ((LinkedList) list).get(i16);
                imageView.setVisibility(0);
                ((f5) n0.c(f5.class)).getClass();
                i8.f96776a.d(pj6Var.getList(1).get(i16), imageView);
            }
        }
    }

    public FinderRecentLikePreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.M = (MMActivity) context;
    }

    public FinderRecentLikePreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = new LinkedList();
        this.N = null;
        this.M = (MMActivity) context;
        this.K = context.getString(R.string.f47172cg3);
        this.G = R.layout.byv;
    }
}
