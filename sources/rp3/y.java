package rp3;

import android.content.Context;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.widget.dialog.i1;
import java.util.Map;
import ph5.c1;
import qo4.w1;

/* loaded from: classes15.dex */
public final class y {

    /* renamed from: a, reason: collision with root package name */
    public final MMActivity f347718a;

    /* renamed from: b, reason: collision with root package name */
    public final b f347719b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f347720c;

    /* renamed from: d, reason: collision with root package name */
    public i1 f347721d;

    /* renamed from: e, reason: collision with root package name */
    public final w1 f347722e;

    /* renamed from: f, reason: collision with root package name */
    public final Map f347723f;

    public y(MMActivity context, b controller) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f347718a = context;
        this.f347719b = controller;
        ((com.tencent.mm.pluginsdk.forward.m) ((w1) n0.c(w1.class))).getClass();
        this.f347722e = new com.tencent.mm.pluginsdk.forward.m();
        a[] aVarArr = a.f347691d;
        oh5.l lVar = new oh5.l(0, new i(this));
        a[] aVarArr2 = a.f347691d;
        oh5.l lVar2 = new oh5.l(1, new j(this));
        a[] aVarArr3 = a.f347691d;
        oh5.l lVar3 = new oh5.l(2, new k(this));
        a[] aVarArr4 = a.f347691d;
        oh5.l lVar4 = new oh5.l(3, new l(this));
        a[] aVarArr5 = a.f347691d;
        oh5.l lVar5 = new oh5.l(4, new m(this));
        a[] aVarArr6 = a.f347691d;
        oh5.l lVar6 = new oh5.l(5, new n(this));
        a[] aVarArr7 = a.f347691d;
        oh5.l lVar7 = new oh5.l(6, new o(this));
        a[] aVarArr8 = a.f347691d;
        this.f347723f = c1.j(lVar, lVar2, lVar3, lVar4, lVar5, lVar6, lVar7, new oh5.l(7, new p(this)));
    }

    public static final void a(y yVar, MenuItem menuItem) {
        int i16;
        di5.a aVar = (di5.a) yVar.f347723f.get(Integer.valueOf(menuItem.getItemId()));
        if (aVar != null) {
            aVar.invoke();
        }
        int itemId = menuItem.getItemId();
        int iD = yVar.f347719b.d();
        a[] aVarArr = a.f347691d;
        if (itemId == 0) {
            i16 = 23;
        } else if (itemId == 1) {
            i16 = 24;
        } else if (itemId == 2) {
            i16 = 25;
        } else if (itemId == 3) {
            i16 = 27;
        } else if (itemId == 4) {
            i16 = 28;
        } else if (itemId == 5) {
            i16 = 29;
        } else if (itemId == 6) {
            i16 = 30;
        } else {
            if (itemId != 7) {
                m2.e("MicroMsg.ColorfulSelfQRCodeDialogHelper", "try reportAction but did not get actionType", null);
                return;
            }
            i16 = 31;
        }
        yp3.d.a(yp3.d.f438354a, i16, iD, null, null, 12, null);
    }

    public final void b() {
        i1 i1Var = this.f347721d;
        if (i1Var != null) {
            i1Var.M1 = false;
        }
        i1 i1Var2 = new i1((Context) this.f347718a, 0, false);
        this.f347721d = i1Var2;
        ((com.tencent.mm.pluginsdk.forward.m) this.f347722e).ga(this.f347718a, i1Var2, 1, null, new e(this));
        i1Var2.f198461i = new q(this, i1Var2);
        i1Var2.f198463m = new r(this, i1Var2);
        i1Var2.f198469q = new s(this);
        i1Var2.f198475t = new t(this);
    }
}
