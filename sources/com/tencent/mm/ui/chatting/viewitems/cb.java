package com.tencent.mm.ui.chatting.viewitems;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.SolitaireMsgFoldClickStruct;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import wq4.e24;

/* loaded from: classes7.dex */
public class cb extends com.tencent.mm.pluginsdk.ui.span.x0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ nx4.c f190712d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190713e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ MMNeat7extView f190714f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ CharSequence f190715g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ e24 f190716h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public cb(int i16, xp4.l3 l3Var, nx4.c cVar, com.tencent.mm.storage.i8 i8Var, MMNeat7extView mMNeat7extView, CharSequence charSequence, e24 e24Var) {
        super(i16, l3Var);
        this.f190712d = cVar;
        this.f190713e = i8Var;
        this.f190714f = mMNeat7extView;
        this.f190715g = charSequence;
        this.f190716h = e24Var;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View view) throws Exception {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        nx4.c cVar = this.f190712d;
        if (!((com.tencent.mm.ui.chatting.component.t9) ((hx4.n0) cVar.f315255c.a(hx4.n0.class))).i0(this.f190713e)) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingItemAppMsgGroupSolitatire", "not fold", null);
            ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
            return;
        }
        if (view != null) {
            view.setTag(R.id.bqt, Long.valueOf(System.currentTimeMillis()));
        }
        TextView.BufferType bufferType = TextView.BufferType.SPANNABLE;
        MMNeat7extView mMNeat7extView = this.f190714f;
        mMNeat7extView.c(this.f190715g, bufferType, null);
        hx4.n0 n0Var = (hx4.n0) cVar.f315255c.a(hx4.n0.class);
        long jLongValue = ((Long) mMNeat7extView.getTag(R.id.bon)).longValue();
        ArrayList arrayList2 = (ArrayList) ((com.tencent.mm.ui.chatting.component.t9) n0Var).f188104e;
        if (!arrayList2.contains(Long.valueOf(jLongValue))) {
            arrayList2.add(Long.valueOf(jLongValue));
        }
        gx2.p pVarDa = ((cx2.e) bv4.n0.c(cx2.e.class)).da();
        String strV = cVar.v();
        pVarDa.getClass();
        SolitaireMsgFoldClickStruct solitaireMsgFoldClickStruct = new SolitaireMsgFoldClickStruct();
        solitaireMsgFoldClickStruct.f57925d = solitaireMsgFoldClickStruct.b("ChatName", strV, true);
        e24 e24Var = this.f190716h;
        solitaireMsgFoldClickStruct.f57926e = e24Var.f397859i;
        solitaireMsgFoldClickStruct.f57927f = solitaireMsgFoldClickStruct.b("Identifier", e24Var.f397860m, true);
        solitaireMsgFoldClickStruct.f57928g = e24Var.f397855e.size();
        solitaireMsgFoldClickStruct.f57929h = e24Var.f397858h;
        solitaireMsgFoldClickStruct.k();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsgGroupSolitatire$1", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
