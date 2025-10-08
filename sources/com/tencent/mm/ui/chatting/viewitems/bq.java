package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import android.text.SpannableStringBuilder;
import android.text.style.CharacterStyle;
import android.text.style.ForegroundColorSpan;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.MMNeat7extView;
import com.tencent.mm.ui.widget.MMTextView;

/* loaded from: classes7.dex */
public class bq extends com.tencent.mm.ui.chatting.q5 {

    /* renamed from: g */
    public CharacterStyle f190677g;

    public bq(nx4.c cVar) {
        super(cVar);
        this.f190677g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.BW_0_Alpha_0_3));
    }

    @Override // com.tencent.mm.ui.chatting.q5
    public void a(View view, nx4.c cVar, com.tencent.mm.storage.i8 i8Var) throws Exception {
        gt gtVar = (gt) view.getTag();
        if (i8Var.W2()) {
            nx4.c cVar2 = this.f190062d;
            if (cVar2 != null) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.kvStat(10221, "1");
                Intent intent = new Intent();
                intent.addFlags(67108864);
                intent.putExtra("enter_from_scene", 3);
                ((eq3.b0) ((k90.j) bv4.n0.c(k90.j.class))).aa(cVar2.g(), intent, false);
                return;
            }
            return;
        }
        if (i8Var.a3()) {
            if (js4.d.b() && js4.d.f() && (!js4.d.g() || js4.d.h())) {
                String text = view instanceof TextView ? ((TextView) view).getText() : view instanceof MMNeat7extView ? ((MMNeat7extView) view).a() : "";
                long msgId = i8Var.getMsgId();
                long j16 = ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187615e;
                long j17 = ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).f187616f;
                if (j16 == msgId || j17 == msgId) {
                    com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.TextClickListener", "speechPlaying stop!!", null);
                    ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).s0(cVar, true);
                } else {
                    if (j16 != 0 || j17 != 0) {
                        ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).s0(cVar, true);
                    }
                    if (i8Var.J0() == 1) {
                        this.f190677g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.UN_BW_0_Alpha_0_3));
                    } else {
                        this.f190677g = new ForegroundColorSpan(com.tencent.mm.sdk.platformtools.a3.f181964e.getColor(R.color.BW_0_Alpha_0_3));
                    }
                    SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder();
                    spannableStringBuilder.append(text.subSequence(0, text.length())).setSpan(this.f190677g, 0, text.length(), 33);
                    if (view instanceof MMNeat7extView) {
                        ((MMNeat7extView) view).b(spannableStringBuilder);
                    }
                    ((com.tencent.mm.ui.chatting.component.ji) ((hx4.w1) cVar.f315255c.a(hx4.w1.class))).n0(cVar, i8Var, text);
                    hx4.w1 w1Var = (hx4.w1) cVar.f315255c.a(hx4.w1.class);
                    aq aqVar = new aq(this, view, text);
                    com.tencent.mm.ui.chatting.component.ji jiVar = (com.tencent.mm.ui.chatting.component.ji) w1Var;
                    jiVar.getClass();
                    jiVar.f187619i = aqVar;
                }
            }
            if (view instanceof MMTextView) {
                ez4.d dVarA = ez4.d.a();
                CharSequence text2 = ((MMTextView) view).getText();
                com.tencent.mm.storage.i8 i8Var2 = gtVar.f180291a;
                dVarA.getClass();
                ez4.d.b(text2, i8Var2, 1);
            }
        }
    }
}
