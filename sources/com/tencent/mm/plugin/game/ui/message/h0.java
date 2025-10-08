package com.tencent.mm.plugin.game.ui.message;

import android.view.View;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.UnsupportedEncodingException;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes9.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.plugin.game.model.e1 f133112d;

    /* renamed from: e */
    public final /* synthetic */ o0 f133113e;

    public h0(o0 o0Var, com.tencent.mm.plugin.game.model.e1 e1Var) {
        this.f133113e = o0Var;
        this.f133112d = e1Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, UnsupportedEncodingException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.plugin.game.model.e1 e1Var = this.f133112d;
        com.tencent.mm.plugin.game.model.r0 r0Var = (com.tencent.mm.plugin.game.model.r0) e1Var.Z1.get(e1Var.D2.f132132z);
        o0 o0Var = this.f133113e;
        if (r0Var != null) {
            r0Var.jump_type = 1;
            aw2.f.s(o0Var.D.Y1, r0Var, "", "", null);
            ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        m2.e("MicroMsg.InteractiveMsgMRecycleView", "\u83b7\u53d6more Users JumpInfo\u5931\u8d25", null);
        com.tencent.mm.plugin.game.model.r0 r0Var2 = (com.tencent.mm.plugin.game.model.r0) e1Var.Z1.get(e1Var.D2.f132107a);
        if (r0Var2 != null) {
            r0Var2.jump_type = 1;
            bu2.y.h(o0Var.D.Y1, r0Var2);
            m2.e("MicroMsg.InteractiveMsgMRecycleView", "\u83b7\u53d6post JumpInfo\u5931\u8d25", null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$MsgBodyViewHolder$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
