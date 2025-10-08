package com.tencent.mm.plugin.component.editor;

import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.sdk.platformtools.x8;
import dv0.u1;
import dv0.v1;
import java.util.List;
import nt0.b2;
import nt0.w1;

/* loaded from: classes7.dex */
public class b0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ List f91107d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f91108e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Runnable f91109f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ EditorImageUI f91110g;

    public b0(EditorImageUI editorImageUI, List list, String str, Runnable runnable) {
        this.f91110g = editorImageUI;
        this.f91107d = list;
        this.f91108e = str;
        this.f91109f = runnable;
    }

    @Override // java.lang.Runnable
    public void run() {
        for (String str : this.f91107d) {
            String strS = w1.s();
            d30.o0 o0Var = new d30.o0();
            o0Var.f207679a = 4;
            String str2 = this.f91110g.f91063n;
            boolean z16 = x8.f182599a;
            k30.g gVar = new k30.g(str2, 0, strS == null ? "" : strS, str == null ? "" : str, o0Var);
            gVar.f285961i = "editor_ui_send_img";
            ((o30.r) ((qr.x0) bv4.n0.c(qr.x0.class))).Ta(gVar);
            if (!x8.K0(this.f91108e)) {
                if (v1.a(str)) {
                    dv0.t1 t1VarA = u1.a(str);
                    t1VarA.h(str);
                    t1VarA.e(this.f91108e);
                    t1VarA.i(b2.A(str));
                    t1VarA.b();
                } else {
                    dv0.t1 t1VarA2 = u1.a(str);
                    t1VarA2.h(str);
                    t1VarA2.e(this.f91108e);
                    t1VarA2.i(b2.A(str));
                    t1VarA2.f216435f = 0;
                    t1VarA2.f216438i = 4;
                    t1VarA2.a().a();
                }
            }
        }
        ((rd5.t0) rd5.t0.f344539d).B(new a0(this));
        x3.h(this.f91109f);
    }

    public String toString() {
        return super.toString() + "|onActivityResult";
    }
}
