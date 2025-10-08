package mf;

import android.widget.EditText;
import com.tencent.mm.plugin.appbrand.page.ha;
import com.tencent.mm.plugin.appbrand.widget.input.o3;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes12.dex */
public final class m implements o3 {

    /* renamed from: a */
    public final /* synthetic */ g f304687a;

    /* renamed from: b */
    public final /* synthetic */ b0 f304688b;

    public m(g gVar, b0 b0Var) {
        this.f304687a = gVar;
        this.f304688b = b0Var;
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public void a(int i16) {
        int iE = this.f304687a.e();
        int i17 = i16 - iE;
        b0 b0Var = this.f304688b;
        m2.j(b0Var.f304623a, "OnHeightChangedListener, totalHeight: %d, lateSavedKeyboardPanelHeight: %d, currentKeyboardPanelHeight: %d", Integer.valueOf(i16), Integer.valueOf(b0Var.f304630h), Integer.valueOf(iE));
        if (iE == 0 || b0Var.f304630h == iE) {
            return;
        }
        b0Var.f304630h = iE;
        b0Var.f304631i = i16;
        ze.c cVar = ze.c.f444400a;
        ha haVar = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar);
        com.tencent.mm.plugin.appbrand.jsapi.t tVarA = haVar.a();
        ha haVar2 = b0Var.f304626d;
        kotlin.jvm.internal.o.d(haVar2);
        cVar.a(tVarA, haVar2.b(), new ze.b(i16, b0Var.d(i16), b0Var.f304634l, new l(b0Var, i17)));
    }

    @Override // com.tencent.mm.plugin.appbrand.widget.input.o3
    public EditText b() {
        EditText editText = this.f304688b.f304629g;
        kotlin.jvm.internal.o.d(editText);
        return editText;
    }
}
