package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.view.MenuItem;
import tw4.t4;

/* loaded from: classes.dex */
public final class p implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f196173d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f196174e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f196175f;

    public p(q qVar, String str, int i16) {
        this.f196173d = qVar;
        this.f196174e = str;
        this.f196175f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        q qVar = this.f196173d;
        String str = this.f196174e;
        int i17 = this.f196175f;
        q.I3(qVar, str, i17);
        b.d(i17, str);
    }
}
