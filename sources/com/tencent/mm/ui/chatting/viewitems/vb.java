package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class vb extends com.tencent.mm.ui.chatting.q5 {
    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) {
        gt gtVar = (gt) view.getTag();
        if (!i8Var.W2()) {
            if (i8Var.a3() && (view instanceof MMTextView)) {
                ez4.d dVarA = ez4.d.a();
                CharSequence text = ((MMTextView) view).getText();
                com.tencent.mm.storage.i8 i8Var2 = gtVar.f180291a;
                dVarA.getClass();
                ez4.d.b(text, i8Var2, 1);
                return;
            }
            return;
        }
        nx4.c cVar2 = this.f190062d;
        if (cVar2 != null) {
            Intent intent = new Intent();
            intent.addFlags(67108864);
            intent.putExtra("enter_from_scene", 3);
            ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(cVar2.g(), intent, false);
        }
    }
}
