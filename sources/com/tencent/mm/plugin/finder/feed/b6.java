package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.plugin.finder.presenter.contract.CommentDrawerContract;

/* loaded from: classes2.dex */
public final class b6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f100470d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ sf2.y0 f100471e;

    public b6(b7 b7Var, sf2.y0 y0Var) {
        this.f100470d = b7Var;
        this.f100471e = y0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem != null) {
            b7 b7Var = this.f100470d;
            sf2.y0 y0Var = this.f100471e;
            if (menuItem.getItemId() == 8) {
                CommentDrawerContract.NPresenter.a0(b7Var, b7Var.f100473d, y0Var, 1, null, 8, null);
            }
        }
    }
}
