package com.tencent.mm.ui.chatting.viewitems;

import android.view.MenuItem;
import java.util.LinkedList;
import wq4.g27;
import wq4.pq5;

/* loaded from: classes7.dex */
public class t0 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f192449d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f192450e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f192451f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f192452g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ String f192453h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ h1 f192454i;

    public t0(h1 h1Var, String str, int i16, String str2, String str3, String str4) {
        this.f192454i = h1Var;
        this.f192449d = str;
        this.f192450e = i16;
        this.f192451f = str2;
        this.f192452g = str3;
        this.f192453h = str4;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        if (menuItem.getItemId() != 0) {
            return;
        }
        h1 h1Var = this.f192454i;
        h1Var.getClass();
        LinkedList linkedList = new LinkedList();
        g27 g27Var = new g27();
        g27Var.f399580d = this.f192449d;
        g27Var.f399581e = 1;
        linkedList.add(g27Var);
        pq5 pq5Var = new pq5();
        pq5Var.f407575d = linkedList;
        pq5Var.f407576e = 3;
        com.tencent.mm.modelbase.c3.d(((vt0.a) ((vt0.h0) bv4.n0.c(vt0.h0.class))).aa(pq5Var), new b1(h1Var, linkedList), true);
        com.tencent.mm.sdk.platformtools.x3.h(new z0(h1Var));
        this.f192454i.a0(2, this.f192449d, this.f192451f, this.f192452g, this.f192453h, h1.Z(h1Var, this.f192450e));
    }
}
