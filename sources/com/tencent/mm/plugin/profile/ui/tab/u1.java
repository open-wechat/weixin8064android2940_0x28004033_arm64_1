package com.tencent.mm.plugin.profile.ui.tab;

import android.view.MenuItem;
import java.util.LinkedList;
import tw4.t4;
import wq4.yk;

/* loaded from: classes9.dex */
public final class u1 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v2 f145361d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ hg3.w f145362e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f145363f;

    public u1(v2 v2Var, hg3.w wVar, int i16) {
        this.f145361d = v2Var;
        this.f145362e = wVar;
        this.f145363f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        yk ykVar;
        LinkedList linkedList;
        hg3.w wVar = this.f145362e;
        this.f145361d.o((wVar == null || (ykVar = wVar.f261514d) == null || (linkedList = ykVar.f415289i) == null) ? null : (yk) linkedList.get(i16), this.f145363f, i16);
    }
}
