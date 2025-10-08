package com.tencent.mm.plugin.profile.logic;

import android.content.Context;
import android.util.AttributeSet;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.base.preference.Preference;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.oj;
import is4.a;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import je0.c;
import kotlin.jvm.internal.o;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import pp2.f5;
import wq4.js5;
import wq4.nj6;

/* loaded from: classes.dex */
public final class OpenIMKefuShopPreference extends Preference {
    public String K;
    public final List L;
    public final List M;
    public View N;
    public final MMActivity P;
    public js5 Q;
    public View R;

    public OpenIMKefuShopPreference(Context context) {
        this(context, null);
        this.P = (MMActivity) context;
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public void F(View view) {
        MMActivity mMActivity;
        super.F(view);
        LinkedList linkedList = (LinkedList) this.L;
        linkedList.clear();
        linkedList.add((ImageView) view.findViewById(R.id.h9p));
        linkedList.add((ImageView) view.findViewById(R.id.h9q));
        linkedList.add((ImageView) view.findViewById(R.id.h9r));
        linkedList.add((ImageView) view.findViewById(R.id.h9s));
        LinkedList linkedList2 = (LinkedList) this.M;
        linkedList2.clear();
        linkedList2.add((ImageView) view.findViewById(R.id.r_g));
        linkedList2.add((ImageView) view.findViewById(R.id.r_h));
        linkedList2.add((ImageView) view.findViewById(R.id.r_i));
        linkedList2.add((ImageView) view.findViewById(R.id.r_j));
        TextView textView = (TextView) view.findViewById(R.id.f39661rt);
        if (!x8.K0(this.K)) {
            textView.setText(this.K);
            ViewGroup.LayoutParams layoutParams = textView.getLayoutParams();
            layoutParams.width = a.h(this.f186180d, R.dimen.f36598f7);
            textView.setLayoutParams(layoutParams);
            oj.p0(textView.getPaint());
            textView.setTextSize(0, a.h(r5, R.dimen.f36662gz));
        }
        this.N = view.findViewById(R.id.f39630qy);
        TextView textView2 = (TextView) view.findViewById(R.id.fuv);
        ImageView imageView = (ImageView) view.findViewById(R.id.m38);
        int i16 = 0;
        while (true) {
            int size = linkedList.size();
            mMActivity = this.P;
            if (i16 >= size) {
                break;
            }
            ((ImageView) linkedList.get(i16)).getLayoutParams().height = a.b(mMActivity, 48);
            i16++;
        }
        for (int i17 = 0; i17 < linkedList2.size(); i17++) {
            ((ImageView) linkedList2.get(i17)).getLayoutParams().height = a.b(mMActivity, 12);
        }
        textView2.setText(this.Q.getString(0));
        textView2.setVisibility(0);
        T();
        ViewGroup.LayoutParams layoutParams2 = imageView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams3 = layoutParams2 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams2 : null;
        ViewGroup.LayoutParams layoutParams4 = view.findViewById(R.id.k3k).getLayoutParams();
        LinearLayout.LayoutParams layoutParams5 = layoutParams4 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams4 : null;
        ViewGroup.LayoutParams layoutParams6 = textView.getLayoutParams();
        LinearLayout.LayoutParams layoutParams7 = layoutParams6 instanceof LinearLayout.LayoutParams ? (LinearLayout.LayoutParams) layoutParams6 : null;
        if (!this.Q.getList(2).isEmpty()) {
            if (layoutParams3 != null) {
                layoutParams3.topMargin = a.b(mMActivity, 19);
                return;
            }
            return;
        }
        if (layoutParams3 != null) {
            layoutParams3.gravity = 16;
        }
        if (layoutParams5 != null) {
            layoutParams5.gravity = 16;
        }
        if (layoutParams7 != null) {
            layoutParams7.topMargin = 0;
            layoutParams7.gravity = 16;
        }
        View view2 = this.N;
        if (view2 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/profile/logic/OpenIMKefuShopPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/profile/logic/OpenIMKefuShopPreference", "onBindView", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    @Override // com.tencent.mm.ui.base.preference.Preference
    public View G(ViewGroup viewGroup) {
        if (this.R == null) {
            View viewG = super.G(viewGroup);
            LayoutInflater layoutInflater = (LayoutInflater) this.f186180d.getSystemService("layout_inflater");
            ViewGroup viewGroup2 = (ViewGroup) viewG.findViewById(R.id.cgi);
            viewGroup2.removeAllViews();
            layoutInflater.inflate(R.layout.bze, viewGroup2);
            this.R = viewG;
        }
        return this.R;
    }

    public void T() {
        List list = this.L;
        Iterator it = list.iterator();
        while (it.hasNext()) {
            ((ImageView) it.next()).setVisibility(8);
        }
        List list2 = this.M;
        Iterator it5 = list2.iterator();
        while (it5.hasNext()) {
            ((ImageView) it5.next()).setVisibility(8);
        }
        js5 js5Var = this.Q;
        for (int i16 = 0; i16 < js5Var.getList(2).size() && i16 < ((LinkedList) list).size(); i16++) {
            ImageView imageView = (ImageView) ((LinkedList) list).get(i16);
            imageView.setVisibility(0);
            ImageView imageView2 = (ImageView) ((LinkedList) list2).get(i16);
            int integer = ((nj6) js5Var.getList(2).get(i16)).getInteger(1);
            int i17 = integer == 1 ? R.raw.picture : integer == 2 ? R.raw.play : (integer == 4 || integer == 5) ? R.raw.eighth_note : integer == 6 ? R.raw.audio : 0;
            if (i17 != 0) {
                imageView2.setImageDrawable(gk.e(imageView2.getContext(), i17, imageView2.getContext().getColor(R.color.UN_BW_100_Alpha_0_8)));
                imageView2.setVisibility(0);
            } else {
                imageView2.setVisibility(8);
            }
            ((f5) n0.c(f5.class)).getClass();
            String url = ((nj6) js5Var.getList(2).get(i16)).getString(2);
            o.g(url, "url");
            p1 p1Var = p1.f319052a;
            p1Var.e().c(new z3(url, f40.f119622f), imageView, p1Var.h(o1.C));
        }
        View view = this.N;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/profile/logic/OpenIMKefuShopPreference", "updateAlbum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/profile/logic/OpenIMKefuShopPreference", "updateAlbum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public OpenIMKefuShopPreference(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        this.P = (MMActivity) context;
    }

    public OpenIMKefuShopPreference(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.K = "";
        this.L = new LinkedList();
        this.M = new LinkedList();
        this.Q = null;
        this.P = (MMActivity) context;
        this.K = context.getString(R.string.cfj);
        this.G = R.layout.byv;
    }
}
