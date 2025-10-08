package com.tencent.mm.plugin.finder.feed;

import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class r5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b7 f103048d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r5(b7 b7Var) {
        super(0);
        this.f103048d = b7Var;
    }

    @Override // di5.a
    public Object invoke() throws JSONException {
        b7 b7Var = this.f103048d;
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(b7Var.f100473d);
        r1Var.g(com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.f47820ep3));
        r1Var.a(true);
        r1Var.l(q5.f102942a);
        r1Var.o();
        tn2.n nVar = b7Var.f100482o;
        if (nVar != null) {
            FinderCommentDrawer finderCommentDrawerK = nVar.k();
            di5.a aVar = finderCommentDrawerK.interceptClose;
            if (!(aVar != null ? ((Boolean) aVar.invoke()).booleanValue() : false)) {
                finderCommentDrawerK.u();
            }
        }
        return oh5.f0.f319900a;
    }
}
