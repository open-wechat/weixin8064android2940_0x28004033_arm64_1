package com.tencent.mm.plugin.finder.feed;

import android.view.View;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;

/* loaded from: classes2.dex */
public final class v4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f105015d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f105016e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f105017f;

    public v4(b7 b7Var, sf2.y0 y0Var, View view) {
        this.f105015d = b7Var;
        this.f105016e = y0Var;
        this.f105017f = view;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b7 b7Var = this.f105015d;
        tn2.n nVar = b7Var.f100482o;
        if (nVar != null) {
            FinderCommentFooter finderCommentFooterN = nVar.n();
            int i16 = b7Var.f100481n;
            finderCommentFooterN.l(i16, this.f105016e.f355659d, i16 == 2);
        }
        b7Var.D0(this.f105017f);
    }
}
