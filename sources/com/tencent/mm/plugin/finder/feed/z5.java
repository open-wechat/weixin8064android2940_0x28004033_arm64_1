package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.ui.MMFragmentActivity;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import wq4.al2;

/* loaded from: classes2.dex */
public final class z5 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105360d;

    public z5(b7 b7Var) {
        this.f105360d = b7Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        WeImageView weImageView;
        com.tencent.mm.plugin.finder.view.kk kkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$setCommentSelect$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        b7 b7Var = this.f105360d;
        Context context = b7Var.f100473d;
        kotlin.jvm.internal.o.d(view);
        g7 g7Var = b7Var.Y;
        if (g7Var == null) {
            g7Var = new g7();
            FinderItem finderItem = b7Var.f100478i;
            if (finderItem == null) {
                kotlin.jvm.internal.o.o("feedObj");
                throw null;
            }
            if (finderItem.isChosenComment()) {
                g7Var.f100931a = f7.f100846e;
            } else {
                g7Var.f100931a = f7.f100845d;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.DrawerPresenter", "curCommentSelectType from " + b7Var.Y + " to " + g7Var, null);
        b7Var.Y = g7Var;
        tn2.n nVar = b7Var.f100482o;
        if (nVar != null && (kkVar = nVar.C) != null) {
            kkVar.dismiss();
        }
        tn2.n nVar2 = b7Var.f100482o;
        if (nVar2 != null) {
            kotlin.jvm.internal.o.g(context, "context");
            com.tencent.mm.plugin.finder.view.kk kkVar2 = new com.tencent.mm.plugin.finder.view.kk(context, null);
            boolean z16 = false;
            kkVar2.setContentView(com.tencent.mm.ui.ad.b(context).inflate(R.layout.e2l, (ViewGroup) null, false));
            View viewFindViewById = kkVar2.getContentView().findViewById(R.id.tyt);
            if (com.tencent.mm.ui.oj.C()) {
                viewFindViewById.setBackgroundResource(R.drawable.f38605ad2);
            } else {
                viewFindViewById.setBackgroundResource(R.drawable.f38604ad1);
            }
            kkVar2.f124506e = true;
            kkVar2.f124514m = context.getResources().getDimensionPixelOffset(R.dimen.f36490c9);
            kkVar2.setOnDismissListener(new tn2.g(nVar2));
            nVar2.C = kkVar2;
            TextView textView = (TextView) kkVar2.getContentView().findViewById(R.id.tq8);
            TextView textView2 = (TextView) kkVar2.getContentView().findViewById(R.id.tua);
            g7 g7Var2 = b7Var.Y;
            if (g7Var2 != null) {
                if (g7Var2.f100931a == f7.f100846e) {
                    z16 = true;
                }
            }
            if (z16) {
                textView.setTextColor(context.getResources().getColor(R.color.abw));
                textView.setBackground(null);
                textView2.setTextColor(context.getResources().getColor(R.color.f35342m));
                textView2.setBackgroundResource(R.drawable.d0p);
            } else {
                textView.setTextColor(context.getResources().getColor(R.color.f35342m));
                textView.setBackgroundResource(R.drawable.d0p);
                textView2.setTextColor(context.getResources().getColor(R.color.abw));
                textView2.setBackground(null);
            }
            com.tencent.mm.plugin.finder.viewmodel.component.jz jzVar = context instanceof MMFragmentActivity ? (com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a((AppCompatActivity) context).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class) : null;
            al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
            textView.setOnClickListener(new i6(b7Var, textView, context, textView2, kkVar2, al2VarJ3));
            textView2.setOnClickListener(new j6(b7Var, textView, context, textView2, kkVar2, al2VarJ3));
            kkVar2.c(view);
        }
        tn2.n nVar3 = b7Var.f100482o;
        if (nVar3 != null && (weImageView = nVar3.f366023g) != null) {
            weImageView.s(R.raw.arrow_up_regular, R.color.abw);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/FinderCommentDrawerPresenter$setCommentSelect$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
