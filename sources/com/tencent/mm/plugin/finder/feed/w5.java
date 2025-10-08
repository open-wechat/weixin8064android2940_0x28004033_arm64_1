package com.tencent.mm.plugin.finder.feed;

import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;

/* loaded from: classes2.dex */
public final class w5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105093d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w5(b7 b7Var) {
        super(0);
        this.f105093d = b7Var;
    }

    @Override // di5.a
    public Object invoke() {
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        b7 b7Var = this.f105093d;
        TextView textView = null;
        if (b7Var.L()) {
            tn2.n nVar = b7Var.f100482o;
            if (nVar != null && (viewGroup2 = nVar.f366026m) != null) {
                viewGroup2.setVisibility(0);
                FinderCommentDrawer finderCommentDrawer = b7Var.L;
                if (finderCommentDrawer != null) {
                    finderCommentDrawer.k(viewGroup2);
                }
                String strN0 = b7Var.n0(b7Var.o0().f400528d);
                tn2.n nVar2 = b7Var.f100482o;
                if (nVar2 != null && (viewGroup3 = nVar2.f366026m) != null) {
                    textView = (TextView) viewGroup3.findViewById(R.id.ssa);
                }
                if (textView != null) {
                    textView.setText(strN0);
                }
                viewGroup2.setOnClickListener(new v5(b7Var));
            }
        } else {
            tn2.n nVar3 = b7Var.f100482o;
            if (nVar3 != null && (viewGroup = nVar3.f366026m) != null) {
                viewGroup.setVisibility(8);
                viewGroup.setOnClickListener(null);
            }
        }
        return oh5.f0.f319900a;
    }
}
