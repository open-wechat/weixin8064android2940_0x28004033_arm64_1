package rq0;

import android.app.Activity;

/* loaded from: classes6.dex */
public final class kb implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f348098d;

    public kb(pb pbVar) {
        this.f348098d = pbVar;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        String str;
        nq0.f fVar = (nq0.f) obj;
        if (fVar == null) {
            return;
        }
        pb pbVar = this.f348098d;
        y8 y8VarG3 = pbVar.G3();
        kotlin.jvm.internal.o.f(y8VarG3, "<get-playbackControlUIC>(...)");
        y8VarG3.h4(fVar.f313331c, true, 0L);
        nq0.a aVar = nq0.a.f313305d;
        nq0.a aVar2 = fVar.f313329a;
        String str2 = fVar.f313330b;
        if (aVar2 == aVar) {
            str = ((String) ((oh5.n) pbVar.f348264y).getValue()) + str2;
        } else {
            str = ((String) ((oh5.n) pbVar.f348265z).getValue()) + str2;
        }
        if (str2.length() > 0) {
            com.tencent.mm.ui.widget.dialog.c4 c4Var = pbVar.A;
            if (c4Var != null) {
                c4Var.cancel();
            }
            Activity context = pbVar.getContext();
            int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
            com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
            b4Var.f198353c = str;
            com.tencent.mm.ui.widget.dialog.c4 c4VarA = b4Var.a();
            pbVar.A = c4VarA;
            com.tencent.mm.ui.widget.dialog.b4 b4Var2 = c4VarA.f198367d;
            if (b4Var2 != null) {
                b4Var2.c();
            }
        }
    }
}
