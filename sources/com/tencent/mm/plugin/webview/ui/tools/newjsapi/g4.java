package com.tencent.mm.plugin.webview.ui.tools.newjsapi;

import android.util.Pair;
import android.view.MenuItem;
import java.util.ArrayList;
import java.util.HashMap;

/* loaded from: classes.dex */
public final class g4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f175986d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ gj4.j f175987e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ gj4.y2 f175988f;

    public g4(ArrayList arrayList, gj4.j jVar, gj4.y2 y2Var) {
        this.f175986d = arrayList;
        this.f175987e = jVar;
        this.f175988f = y2Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        ArrayList arrayList = this.f175986d;
        int size = arrayList.size();
        gj4.j jVar = this.f175987e;
        gj4.y2 y2Var = this.f175988f;
        if (i16 >= size) {
            jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":fail", null);
            return;
        }
        String str = (String) ((Pair) arrayList.get(i16)).first;
        HashMap map = new HashMap();
        kotlin.jvm.internal.o.d(str);
        map.put(gl.d4.COL_ID, str);
        jVar.f247399d.c(y2Var.f247558c, y2Var.f247564i + ":ok", map);
    }
}
