package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.appbrand.page.h7;
import tw4.t4;

/* loaded from: classes6.dex */
public final class u implements t4 {

    /* renamed from: d */
    public final /* synthetic */ v f80969d;

    /* renamed from: e */
    public final /* synthetic */ Context f80970e;

    /* renamed from: f */
    public final /* synthetic */ h7 f80971f;

    /* renamed from: g */
    public final /* synthetic */ String f80972g;

    /* renamed from: h */
    public final /* synthetic */ hd.q f80973h;

    public u(v vVar, Context context, h7 h7Var, String str, hd.q qVar, int i16) {
        this.f80969d = vVar;
        this.f80970e = context;
        this.f80971f = h7Var;
        this.f80972g = str;
        this.f80973h = qVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        if (itemId == 3) {
            v.d(this.f80969d, this.f80970e, this.f80971f, 0, this.f80972g);
            return;
        }
        hd.q qVar = this.f80973h;
        if (itemId == 4) {
            qVar.t(3);
            qVar.y().getClass();
        } else if (itemId == 5) {
            qVar.t(2);
            qVar.y().getClass();
        } else {
            if (itemId != 6) {
                return;
            }
            qVar.y().getClass();
        }
    }
}
