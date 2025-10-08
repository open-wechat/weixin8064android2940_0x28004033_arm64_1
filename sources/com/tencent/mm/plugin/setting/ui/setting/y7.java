package com.tencent.mm.plugin.setting.ui.setting;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.recyclerview.LoadMoreRecyclerView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.neattextview.textview.view.NeatTextView;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import wq4.ni6;

/* loaded from: classes4.dex */
public final class y7 extends androidx.recyclerview.widget.c2 {

    /* renamed from: d, reason: collision with root package name */
    public final Context f152219d;

    /* renamed from: e, reason: collision with root package name */
    public final LoadMoreRecyclerView f152220e;

    /* renamed from: f, reason: collision with root package name */
    public final List f152221f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f152222g;

    /* renamed from: h, reason: collision with root package name */
    public boolean f152223h;

    /* renamed from: i, reason: collision with root package name */
    public int f152224i;

    /* renamed from: m, reason: collision with root package name */
    public t7 f152225m;

    /* renamed from: n, reason: collision with root package name */
    public int f152226n;

    /* renamed from: o, reason: collision with root package name */
    public int f152227o;

    /* renamed from: p, reason: collision with root package name */
    public final int f152228p;

    /* renamed from: q, reason: collision with root package name */
    public final int f152229q;

    /* renamed from: r, reason: collision with root package name */
    public final int f152230r;

    public y7(Context context, LoadMoreRecyclerView recyclerView) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        this.f152219d = context;
        this.f152220e = recyclerView;
        this.f152221f = new ArrayList();
        this.f152223h = true;
        int iB = (((is4.a.B(context) - (context.getResources().getDimensionPixelSize(R.dimen.f36526d7) * 2)) - context.getResources().getDimensionPixelSize(R.dimen.f36489c8)) - context.getResources().getDimensionPixelSize(R.dimen.f36518cz)) - context.getResources().getDimensionPixelSize(R.dimen.f36462bl);
        this.f152228p = iB;
        int i16 = iB / 2;
        this.f152229q = i16;
        int i17 = iB / 2;
        this.f152230r = i17;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", "computeViewWidth appName: %s, appType: %s, content: %s", Integer.valueOf(i16), Integer.valueOf(i17), Integer.valueOf(iB));
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemCount() {
        return ((ArrayList) this.f152221f).size();
    }

    @Override // androidx.recyclerview.widget.c2
    public int getItemViewType(int i16) {
        u7 u7Var = (u7) ph5.n0.Y(this.f152221f, i16);
        if (u7Var != null) {
            return u7Var.f152059a;
        }
        return 1;
    }

    @Override // androidx.recyclerview.widget.c2
    public void onBindViewHolder(androidx.recyclerview.widget.h3 holder, int i16) throws Exception {
        String appname;
        kotlin.jvm.internal.o.g(holder, "holder");
        if (holder instanceof r7) {
            r7 r7Var = (r7) holder;
            u7 u7Var = (u7) ph5.n0.Y(this.f152221f, i16);
            ni6 ni6Var = u7Var != null ? u7Var.f152060b : null;
            if (ni6Var == null) {
                return;
            }
            String str = ni6Var.f405678e;
            MMNeat7extView mMNeat7extView = r7Var.f151963e;
            mMNeat7extView.b(str);
            String string = this.f152219d.getResources().getString(R.string.iiq);
            kotlin.jvm.internal.o.f(string, "getString(...)");
            LinkedList linkedList = ni6Var.f405680g;
            String strE0 = linkedList == null ? "" : ph5.n0.e0(lp3.j0.a(linkedList), string, null, null, 0, null, lp3.h0.f299107d, 30, null);
            boolean z16 = strE0.length() > 0;
            NeatTextView neatTextView = r7Var.f151965g;
            if (z16) {
                neatTextView.b(strE0);
                neatTextView.setVisibility(0);
            } else {
                neatTextView.b("");
                neatTextView.setVisibility(4);
            }
            String str2 = ni6Var.f405682i;
            boolean z17 = str2 == null || str2.length() == 0;
            TextView textView = r7Var.f151964f;
            if (z17) {
                textView.setText("");
                textView.setVisibility(8);
            } else {
                textView.setText(ni6Var.f405682i);
                textView.setVisibility(0);
            }
            kotlin.jvm.internal.o.f(mMNeat7extView, "<get-authName>(...)");
            kotlin.jvm.internal.o.f(textView, "<get-authType>(...)");
            lp3.k0.a(mMNeat7extView, textView, this.f152228p, this.f152229q, this.f152230r, true);
            v7 v7Var = new v7(this);
            RelativeLayout relativeLayout = r7Var.f151962d;
            relativeLayout.setOnTouchListener(v7Var);
            relativeLayout.setOnClickListener(new w7(this, i16, ni6Var));
            relativeLayout.setOnLongClickListener(new x7(this, i16, ni6Var));
            String str3 = ni6Var.f405678e;
            if (str3 == null || str3.length() == 0) {
                appname = "";
            } else {
                appname = ni6Var.f405678e;
                kotlin.jvm.internal.o.f(appname, "appname");
            }
            String str4 = ni6Var.f405682i;
            if (!(str4 == null || str4.length() == 0)) {
                appname = appname + ',' + ni6Var.f405682i;
            }
            if (strE0.length() > 0) {
                appname = appname + ',' + strE0;
            }
            if (appname.length() > 0) {
                relativeLayout.setContentDescription(appname);
            }
        }
    }

    @Override // androidx.recyclerview.widget.c2
    public androidx.recyclerview.widget.h3 onCreateViewHolder(ViewGroup parent, int i16) {
        kotlin.jvm.internal.o.g(parent, "parent");
        Context context = this.f152219d;
        if (i16 == 2) {
            View viewInflate = LayoutInflater.from(context).inflate(R.layout.bp7, parent, false);
            kotlin.jvm.internal.o.d(viewInflate);
            return new s7(viewInflate);
        }
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.bp6, parent, false);
        kotlin.jvm.internal.o.d(viewInflate2);
        return new r7(viewInflate2);
    }

    public final boolean v() {
        return this.f152224i <= 0;
    }

    public final boolean w(int i16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SettingsAuthUI", "removeAuthItem position: " + i16 + ", size: " + getItemCount(), null);
        if (!(i16 >= 0 && i16 < getItemCount())) {
            return false;
        }
        ((ArrayList) this.f152221f).remove(i16);
        this.f152224i--;
        notifyItemRemoved(i16);
        return true;
    }
}
