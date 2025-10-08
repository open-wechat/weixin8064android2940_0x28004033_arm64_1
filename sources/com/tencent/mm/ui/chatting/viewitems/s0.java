package com.tencent.mm.ui.chatting.viewitems;

import android.content.res.Resources;
import android.view.View;
import org.json.JSONException;

/* loaded from: classes7.dex */
public class s0 extends r55.r {

    /* renamed from: a, reason: collision with root package name */
    public final q0 f192358a;

    public s0(q0 q0Var) {
        this.f192358a = q0Var;
    }

    @Override // r55.r
    public void a() {
        q0 q0Var = this.f192358a;
        o55.r rVar = q0Var.f192129h;
        if (rVar == null || !rVar.a()) {
            return;
        }
        q0Var.f192129h = null;
    }

    @Override // r55.r
    public void b() {
        nx4.c cVar = this.f192358a.f192125d;
        if (cVar != null) {
            cVar.L(false);
        }
    }

    @Override // r55.r
    public void c(View view) throws JSONException, Resources.NotFoundException {
        this.f192358a.onLongClick(view);
    }

    @Override // r55.r
    public void d() {
        nx4.c cVar = this.f192358a.f192125d;
        if (cVar != null) {
            cVar.R(true);
        }
    }

    @Override // r55.r
    public void e() {
        nx4.c cVar = this.f192358a.f192125d;
        if (cVar != null) {
            cVar.R(false);
        }
    }

    @Override // r55.r
    public void f(View view) throws JSONException, Resources.NotFoundException {
        this.f192358a.f(view);
    }
}
