package com.tencent.mm.plugin.finder.ui.at;

import android.content.Context;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.AlphabetScrollBar;
import com.tencent.mm.ui.search.FTSEditTextView;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.view.recyclerview.WxRecyclerView;

/* loaded from: classes.dex */
public abstract class k extends r05.d implements q35.m {
    public final oh5.g A;

    /* renamed from: r, reason: collision with root package name */
    public final Boolean f121219r;

    /* renamed from: s, reason: collision with root package name */
    public final a f121220s;

    /* renamed from: t, reason: collision with root package name */
    public FTSEditTextView f121221t;

    /* renamed from: u, reason: collision with root package name */
    public WxRecyclerView f121222u;

    /* renamed from: v, reason: collision with root package name */
    public AlphabetScrollBar f121223v;

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f121224w;

    /* renamed from: x, reason: collision with root package name */
    public final oh5.g f121225x;

    /* renamed from: y, reason: collision with root package name */
    public final oh5.g f121226y;

    /* renamed from: z, reason: collision with root package name */
    public String f121227z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k(Context context, Boolean bool, a callback) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        this.f121219r = bool;
        this.f121220s = callback;
        this.f121224w = oh5.h.a(new h(this));
        this.f121225x = oh5.h.a(new b(this));
        this.f121226y = oh5.h.a(new g(context));
        this.f121227z = "";
        this.A = oh5.h.a(new j(this));
    }

    public abstract c75.s C();

    public abstract String D(d3 d3Var);

    public void E() {
        WeImageView weImageView;
        TextView textView;
        WeImageView weImageView2;
        View view = this.f341336m;
        if (view != null) {
            view.setBackground(null);
        }
        View view2 = this.f341335i;
        if (view2 != null) {
            view2.setBackgroundResource(R.drawable.aga);
        }
        View view3 = this.f341335i;
        if (view3 != null && (weImageView2 = (WeImageView) view3.findViewById(R.id.f40426bz2)) != null) {
            weImageView2.setIconColor(getContext().getResources().getColor(R.color.f35393an));
        }
        View view4 = this.f341335i;
        if (view4 != null && (textView = (TextView) view4.findViewById(R.id.odf)) != null) {
            textView.setTextColor(Color.parseColor("#CCFFFFFF"));
        }
        View view5 = this.f341335i;
        if (view5 != null && (weImageView = (WeImageView) view5.findViewById(R.id.meb)) != null) {
            weImageView.setIconColor(Color.parseColor("#6B6B6B"));
        }
        AlphabetScrollBar alphabetScrollBar = this.f121223v;
        if (alphabetScrollBar != null) {
            alphabetScrollBar.setTextColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_2));
        }
        AlphabetScrollBar alphabetScrollBar2 = this.f121223v;
        if (alphabetScrollBar2 != null) {
            alphabetScrollBar2.setSearchIconColor(getContext().getResources().getColor(R.color.BW_100_Alpha_0_3));
        }
    }

    public abstract qb3.a F();

    public abstract qb3.b G();

    @Override // q35.m
    public boolean G0() {
        return true;
    }

    public abstract int H();

    public final FinderAtSomeoneLiveList N() {
        return (FinderAtSomeoneLiveList) ((oh5.n) this.f121224w).getValue();
    }

    @Override // q35.m
    public void R1(boolean z16) {
    }

    @Override // q35.m
    public void X4(int i16, q35.w wVar) {
    }

    @Override // q35.m
    public void onClickClearTextBtn(View view) {
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0023  */
    @Override // q35.l
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void p2(java.lang.String r1, java.lang.String r2, java.util.List r3, q35.n r4) {
        /*
            r0 = this;
            r2 = 1
            r3 = 0
            if (r1 == 0) goto L23
            boolean r4 = wk5.n0.K(r1)
            r4 = r4 ^ r2
            if (r4 == 0) goto Lc
            goto Ld
        Lc:
            r1 = r3
        Ld:
            if (r1 == 0) goto L23
            com.tencent.mm.plugin.finder.ui.at.FinderAtSomeoneLiveList r4 = r0.N()
            r4.C(r1)
            com.tencent.mm.ui.base.AlphabetScrollBar r1 = r0.f121223v
            if (r1 != 0) goto L1b
            goto L20
        L1b:
            r4 = 8
            r1.setVisibility(r4)
        L20:
            oh5.f0 r1 = oh5.f0.f319900a
            goto L24
        L23:
            r1 = r3
        L24:
            if (r1 != 0) goto L46
            com.tencent.mm.plugin.finder.ui.at.FinderAtSomeoneLiveList r1 = r0.N()
            qb3.b r4 = r1.A
            r4.e()
            kotlinx.coroutines.q2 r1 = r1.B
            if (r1 == 0) goto L36
            kotlinx.coroutines.o2.a(r1, r3, r2, r3)
        L36:
            com.tencent.mm.plugin.finder.ui.at.FinderAtSomeoneLiveList r1 = r0.N()
            com.tencent.mm.plugin.mvvmlist.MvvmList.q(r1, r3, r2, r3)
            com.tencent.mm.ui.base.AlphabetScrollBar r1 = r0.f121223v
            if (r1 != 0) goto L42
            goto L46
        L42:
            r2 = 0
            r1.setVisibility(r2)
        L46:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.at.k.p2(java.lang.String, java.lang.String, java.util.List, q35.n):void");
    }

    @Override // r05.d
    public View y() {
        View viewInflate = LayoutInflater.from(getContext()).inflate(H(), (ViewGroup) null);
        kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
        return viewInflate;
    }

    /* JADX WARN: Removed duplicated region for block: B:60:0x00d5  */
    @Override // r05.d
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void z() {
        /*
            Method dump skipped, instructions count: 454
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.at.k.z():void");
    }
}
