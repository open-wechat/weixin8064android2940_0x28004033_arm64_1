package com.tencent.mm.plugin.finder.feed;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import wq4.k21;

/* loaded from: classes3.dex */
public final class pg implements g32.u0 {

    /* renamed from: a */
    public final /* synthetic */ com.tencent.mm.ui.widget.dialog.r3 f102868a;

    /* renamed from: b */
    public final /* synthetic */ boolean f102869b;

    /* renamed from: c */
    public final /* synthetic */ MMActivity f102870c;

    /* renamed from: d */
    public final /* synthetic */ String f102871d;

    /* renamed from: e */
    public final /* synthetic */ String f102872e;

    /* renamed from: f */
    public final /* synthetic */ pp2.m4 f102873f;

    /* renamed from: g */
    public final /* synthetic */ pp2.m4 f102874g;

    /* renamed from: h */
    public final /* synthetic */ String f102875h;

    public pg(com.tencent.mm.ui.widget.dialog.r3 r3Var, boolean z16, MMActivity mMActivity, String str, String str2, pp2.m4 m4Var, pp2.m4 m4Var2, String str3) {
        this.f102868a = r3Var;
        this.f102869b = z16;
        this.f102870c = mMActivity;
        this.f102871d = str;
        this.f102872e = str2;
        this.f102873f = m4Var;
        this.f102874g = m4Var2;
        this.f102875h = str3;
    }

    public static final void a(MMActivity mMActivity, k21 k21Var, pp2.m4 m4Var, String str) {
        com.tencent.mm.ui.widget.dialog.r1 r1Var = new com.tencent.mm.ui.widget.dialog.r1(mMActivity);
        AppCompatActivity context = mMActivity.getContext();
        Object[] objArr = new Object[1];
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        AppCompatActivity context2 = mMActivity.getContext();
        FinderContact finderContact = (FinderContact) k21Var.getCustom(3);
        String nickname = finderContact != null ? finderContact.getNickname() : null;
        ((w90.e) xVar).getClass();
        objArr[0] = com.tencent.mm.pluginsdk.ui.span.a0.i(context2, nickname);
        r1Var.g(context.getString(R.string.eb8, objArr));
        r1Var.b(new og(k21Var, m4Var, str, mMActivity));
        r1Var.o();
    }
}
