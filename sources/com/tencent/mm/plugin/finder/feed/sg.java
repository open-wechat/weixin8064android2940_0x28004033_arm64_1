package com.tencent.mm.plugin.finder.feed;

import android.view.MenuItem;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMActivity;
import wq4.k21;
import wq4.k22;
import wq4.rv1;

/* loaded from: classes3.dex */
public final class sg implements tw4.t4 {

    /* renamed from: d */
    public final /* synthetic */ ah f103148d;

    /* renamed from: e */
    public final /* synthetic */ k21 f103149e;

    /* renamed from: f */
    public final /* synthetic */ String f103150f;

    /* renamed from: g */
    public final /* synthetic */ String f103151g;

    /* renamed from: h */
    public final /* synthetic */ kotlin.jvm.internal.h0 f103152h;

    /* renamed from: i */
    public final /* synthetic */ MMActivity f103153i;

    /* renamed from: m */
    public final /* synthetic */ tg f103154m;

    /* renamed from: n */
    public final /* synthetic */ int f103155n;

    /* renamed from: o */
    public final /* synthetic */ String f103156o;

    public sg(ah ahVar, k21 k21Var, String str, String str2, kotlin.jvm.internal.h0 h0Var, MMActivity mMActivity, tg tgVar, int i16, String str3) {
        this.f103148d = ahVar;
        this.f103149e = k21Var;
        this.f103150f = str;
        this.f103151g = str2;
        this.f103152h = h0Var;
        this.f103153i = mMActivity;
        this.f103154m = tgVar;
        this.f103155n = i16;
        this.f103156o = str3;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        String username;
        String string;
        int itemId = menuItem.getItemId();
        ah ahVar = this.f103148d;
        ahVar.getClass();
        if (itemId == 1) {
            ug.a(this.f103152h, this.f103153i, this.f103154m, this.f103149e, this.f103155n, this.f103156o);
            ahVar.getClass();
            ah.f100399c = 7;
            ah ahVar2 = this.f103148d;
            yc2.n4 n4Var = yc2.n4.f434174g;
            k21 k21Var = this.f103149e;
            FinderContact finderContact = (FinderContact) k21Var.getCustom(3);
            if (finderContact == null || (username = finderContact.getUsername()) == null) {
                username = "";
            }
            k22 k22Var = (k22) k21Var.getCustom(2);
            long j16 = k22Var != null ? k22Var.getLong(2) : 0L;
            k22 k22Var2 = (k22) k21Var.getCustom(2);
            int i17 = 0;
            if (k22Var2 != null && k22Var2.getInteger(3) == 2) {
                i17 = 1;
            }
            int i18 = i17 ^ 1;
            String str = this.f103150f;
            rv1 rv1Var = (rv1) k21Var.getCustom(1);
            if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
                string = "";
            }
            ahVar2.c(n4Var, username, j16, i18, str, string, this.f103151g);
        }
    }
}
