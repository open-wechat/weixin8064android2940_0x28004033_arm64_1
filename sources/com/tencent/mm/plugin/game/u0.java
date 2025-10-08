package com.tencent.mm.plugin.game;

import com.tencent.mm.plugin.appbrand.utils.s4;
import com.tencent.mm.ui.widget.dialog.r3;

/* loaded from: classes6.dex */
public class u0 implements uv2.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ r3 f132207a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ vt2.i1 f132208b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ int f132209c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ vt2.k1 f132210d;

    public u0(p0 p0Var, r3 r3Var, vt2.i1 i1Var, int i16, vt2.k1 k1Var) {
        this.f132207a = r3Var;
        this.f132208b = i1Var;
        this.f132209c = i16;
        this.f132210d = k1Var;
    }

    @Override // uv2.a
    public void a(String str) {
        vt2.i1 i1Var = this.f132208b;
        if (i1Var != null) {
            i1Var.a(str);
        }
        final r3 r3Var = this.f132207a;
        s4.b(new Runnable() { // from class: com.tencent.mm.plugin.game.u0$$a
            @Override // java.lang.Runnable
            public final void run() {
                r3Var.dismiss();
            }
        });
        int i16 = this.f132209c;
        vt2.k1 k1Var = this.f132210d;
        if (i16 == 2) {
            wv2.b.b(k1Var.f386084a, 3L, 102, 10, 1, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        } else {
            wv2.b.b(k1Var.f386084a, 3L, 101, 10, 1, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        }
    }

    @Override // uv2.a
    public void b(String str, String str2) {
    }

    @Override // uv2.a
    public void c() {
        final r3 r3Var = this.f132207a;
        s4.b(new Runnable() { // from class: com.tencent.mm.plugin.game.u0$$b
            @Override // java.lang.Runnable
            public final void run() {
                r3Var.dismiss();
            }
        });
    }

    @Override // uv2.a
    public void onCancel() {
        vt2.i1 i1Var = this.f132208b;
        if (i1Var != null) {
            i1Var.onCancel();
        }
    }

    @Override // uv2.a
    public void onSuccess() {
        vt2.i1 i1Var = this.f132208b;
        if (i1Var != null) {
            i1Var.onSuccess();
        }
        int i16 = this.f132209c;
        vt2.k1 k1Var = this.f132210d;
        if (i16 == 2) {
            wv2.b.b(k1Var.f386084a, 3L, 102, 10, 0, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        } else {
            wv2.b.b(k1Var.f386084a, 3L, 101, 10, 0, k1Var.f386087d, k1Var.f386091h, k1Var.f386090g);
        }
    }
}
