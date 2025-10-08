package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class zd extends com.tencent.mm.ui.chatting.q5 {

    /* renamed from: g */
    public CharacterStyle f193192g;

    public zd(nx4.c cVar) {
        super(cVar);
        this.f193192g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.BW_0_Alpha_0_3));
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Exception {
        boolean z16;
        gt gtVar = (gt) view.getTag();
        if (i8Var.W2()) {
            nx4.c cVar2 = this.f190062d;
            if (cVar2 != null) {
                Intent intent = new Intent();
                intent.addFlags(67108864);
                intent.putExtra("enter_from_scene", 3);
                ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(cVar2.g(), intent, false);
            }
        } else if (i8Var.a3() && (view instanceof MMTextView)) {
            ez4.d dVarA = ez4.d.a();
            CharSequence text = ((MMTextView) view).getText();
            com.tencent.mm.storage.i8 i8Var2 = gtVar.f180291a;
            dVarA.getClass();
            ez4.d.b(text, i8Var2, 1);
        }
        if (js4.d.b() && js4.d.f()) {
            if ((!js4.d.g() || js4.d.h()) && ((z16 = view instanceof MMNeat7extView))) {
                MMNeat7extView mMNeat7extView = (MMNeat7extView) view;
                CharSequence charSequenceA = mMNeat7extView.a();
                if (i8Var.J0() == 1) {
                    this.f193192g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.UN_BW_0_Alpha_0_3));
                } else {
                    this.f193192g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.BW_0_Alpha_0_3));
                }
                Long lValueOf = Long.valueOf(i8Var.getMsgId());
                if (((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187615e == lValueOf.longValue() || ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187616f == lValueOf.longValue()) {
                    ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).s0(cVar, true);
                    return;
                }
                SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                spannableStringBuilder.append(charSequenceA.subSequence(0, charSequenceA.length())).setSpan(this.f193192g, 0, charSequenceA.length(), 33);
                if (z16) {
                    mMNeat7extView.b(spannableStringBuilder);
                }
                ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).n0(cVar, i8Var, charSequenceA);
                hx4.w1 w1Var = (hx4.w1) cVar.f315255c.a(hx4.w1.class);
                yd ydVar = new yd(this, view, charSequenceA);
                com.tencent.mm.ui.chatting.component.ji jiVar = (com.tencent.mm.ui.chatting.component.ji) w1Var;
                jiVar.getClass();
                jiVar.f187619i = ydVar;
            }
        }
    }
}
