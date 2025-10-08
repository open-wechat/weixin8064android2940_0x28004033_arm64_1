package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.ArrayList;
import wq4.k04;

/* loaded from: classes2.dex */
public final class ab extends androidx.recyclerview.widget.c2 {

    /* renamed from: d */
    public boolean f121193d = true;

    /* renamed from: e */
    public final /* synthetic */ FinderPostAtUI f121194e;

    public ab(FinderPostAtUI finderPostAtUI) {
        this.f121194e = finderPostAtUI;
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        boolean z16 = this.f121193d;
        FinderPostAtUI finderPostAtUI = this.f121194e;
        return (z16 ? 1 : 0) + (finderPostAtUI.f120989r.size() == 0 ? 0 : finderPostAtUI.f120989r.size() + 1) + (finderPostAtUI.f120988q.size() != 0 ? finderPostAtUI.f120988q.size() + 1 : 0);
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        if (!this.f121193d) {
            i16++;
        }
        if (i16 == 0) {
            return 1;
        }
        FinderPostAtUI finderPostAtUI = this.f121194e;
        if (finderPostAtUI.f120989r.size() <= 0) {
            return i16 == 1 ? 4 : 5;
        }
        if (i16 == 1) {
            return 2;
        }
        if (i16 == finderPostAtUI.f120989r.size() + 2) {
            return 4;
        }
        return i16 > finderPostAtUI.f120989r.size() + 2 ? 5 : 3;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 viewHolder, int i16) {
        b32.s1 s1Var;
        FinderAuthInfo finderAuthInfoE;
        String authProfession;
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        boolean z16 = viewHolder instanceof qa;
        FinderPostAtUI finderPostAtUI = this.f121194e;
        if (!z16) {
            if (viewHolder instanceof sa) {
                ViewGroup viewGroup = (ViewGroup) viewHolder.itemView.findViewById(R.id.meo);
                int dimension = (int) viewHolder.itemView.getContext().getResources().getDimension(R.dimen.cn);
                viewGroup.setPadding(dimension, 0, dimension, dimension);
                viewGroup.setBackgroundResource(R.color.c);
                ((ViewGroup) viewHolder.itemView.findViewById(R.id.sac)).setBackgroundResource(R.color.a);
                viewHolder.itemView.setOnClickListener(new za(finderPostAtUI, this));
                return;
            }
            if (viewHolder instanceof ra) {
                if (getItemViewType(i16) == 2) {
                    ((ra) viewHolder).f122045d.setText(finderPostAtUI.getString(R.string.ev1));
                    return;
                } else {
                    ((ra) viewHolder).f122045d.setText(finderPostAtUI.getString(R.string.ev0));
                    return;
                }
            }
            return;
        }
        int i17 = this.f121193d ? 2 : 1;
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        int size = finderPostAtUI.f120989r.size();
        ArrayList arrayList = finderPostAtUI.f120988q;
        if (size == 0) {
            s1Var = (b32.s1) arrayList.get(i16 - i17);
        } else {
            ArrayList arrayList2 = finderPostAtUI.f120989r;
            s1Var = i16 < arrayList2.size() + i17 ? (b32.s1) arrayList2.get(i16 - i17) : (b32.s1) arrayList.get(((i16 - arrayList2.size()) - i17) - 1);
        }
        kotlin.jvm.internal.o.d(s1Var);
        h0Var.f292782d = s1Var;
        oe2.p1 p1Var = oe2.p1.f319052a;
        qa qaVar = (qa) viewHolder;
        p1Var.a().c(new oe2.w(((b32.s1) h0Var.f292782d).getAvatarUrl(), null, 2, null), qaVar.f122001d, p1Var.h(oe2.o1.f319029h));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context = finderPostAtUI.getContext();
        String strG0 = ((b32.s1) h0Var.f292782d).G0();
        ((w90.e) xVar).getClass();
        qaVar.f122002e.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
        TextView textView = qaVar.f122004g;
        textView.setVisibility(8);
        wq4.mj mjVarA = b32.d.a((b32.s1) h0Var.f292782d, false);
        if (mjVarA == null || (finderAuthInfoE = b32.d.e(mjVarA)) == null) {
            finderAuthInfoE = ((b32.s1) h0Var.f292782d).field_authInfo;
        }
        FinderAuthInfo finderAuthInfo = finderAuthInfoE;
        int authIconType = finderAuthInfo != null ? finderAuthInfo.getAuthIconType() : 0;
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        pp2.la.a(b32.g1.f11555a, qaVar.f122003f, finderAuthInfo, 0, 4, null);
        if (authIconType <= 0) {
            textView.setVisibility(8);
        } else if (authIconType == 1) {
            textView.setVisibility(0);
            FinderAuthInfo finderAuthInfo2 = ((b32.s1) h0Var.f292782d).field_authInfo;
            if (finderAuthInfo2 == null || (authProfession = finderAuthInfo2.getAuthProfession()) == null) {
                authProfession = "";
            }
            textView.setText(authProfession);
        } else if (authIconType == 100) {
            textView.setVisibility(8);
        }
        viewHolder.itemView.setTag(h0Var.f292782d);
        viewHolder.itemView.setOnClickListener(new ya(h0Var, this.f121194e, this, viewHolder, i16));
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        FinderPostAtUI finderPostAtUI = this.f121194e;
        if (i16 == 1) {
            AppCompatActivity context = finderPostAtUI.getContext();
            kotlin.jvm.internal.o.d(context);
            View viewInflate = context.getLayoutInflater().inflate(R.layout.m, parent, false);
            kotlin.jvm.internal.o.f(viewInflate, "inflate(...)");
            return new sa(finderPostAtUI, viewInflate);
        }
        if (i16 == 2) {
            AppCompatActivity context2 = finderPostAtUI.getContext();
            kotlin.jvm.internal.o.d(context2);
            View viewInflate2 = context2.getLayoutInflater().inflate(R.layout.b5j, parent, false);
            kotlin.jvm.internal.o.f(viewInflate2, "inflate(...)");
            return new ra(finderPostAtUI, viewInflate2);
        }
        if (i16 != 4) {
            AppCompatActivity context3 = finderPostAtUI.getContext();
            kotlin.jvm.internal.o.d(context3);
            View viewInflate3 = context3.getLayoutInflater().inflate(R.layout.afg, parent, false);
            kotlin.jvm.internal.o.f(viewInflate3, "inflate(...)");
            return new qa(finderPostAtUI, viewInflate3);
        }
        AppCompatActivity context4 = finderPostAtUI.getContext();
        kotlin.jvm.internal.o.d(context4);
        View viewInflate4 = context4.getLayoutInflater().inflate(R.layout.b5j, parent, false);
        kotlin.jvm.internal.o.f(viewInflate4, "inflate(...)");
        return new ra(finderPostAtUI, viewInflate4);
    }

    public final void v(androidx.recyclerview.widget.h3 viewHolder, int i16) {
        kotlin.jvm.internal.o.g(viewHolder, "viewHolder");
        Object tag = viewHolder.itemView.getTag();
        kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.api.LocalFinderContact");
        b32.s1 s1Var = (b32.s1) tag;
        k04 k04Var = new k04();
        k04Var.set(0, s1Var.O0());
        k04Var.set(2, s1Var.G0());
        k04Var.set(1, s1Var.getAvatarUrl());
        k04Var.set(3, s1Var.field_authInfo);
        k04Var.set(7, Integer.valueOf(s1Var.field_user_flag));
        FinderPostAtUI finderPostAtUI = this.f121194e;
        finderPostAtUI.getIntent().putExtra("key_select_contact", k04Var.toByteArray());
        if (getItemViewType(i16) == 5) {
            finderPostAtUI.getIntent().putExtra("key_source", 2);
        } else {
            finderPostAtUI.getIntent().putExtra("key_source", 1);
        }
        finderPostAtUI.setResult(-1, finderPostAtUI.getIntent());
        finderPostAtUI.finish();
    }
}
