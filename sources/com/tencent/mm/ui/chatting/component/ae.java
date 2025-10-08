package com.tencent.mm.ui.chatting.component;

import android.content.Intent;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class ae implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f186985d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ud f186986e;

    public ae(ud udVar, com.tencent.mm.storage.i8 i8Var) {
        this.f186986e = udVar;
        this.f186985d = i8Var;
    }

    @Override // di5.a
    public Object invoke() {
        Intent intent = new Intent();
        ud udVar = this.f186986e;
        intent.setClassName(udVar.f186947d.g(), "com.tencent.mm.ui.chatting.ChattingSendDataToDeviceUI");
        com.tencent.mm.storage.i8 i8Var = this.f186985d;
        intent.putExtra("Retr_Msg_Id", i8Var.getMsgId());
        intent.putExtra("Retr_MsgTalker", i8Var.V0());
        BaseChattingUIFragment baseChattingUIFragment = udVar.f186947d.f315264l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/MessBoxComponent$6", "invoke", "()Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/MessBoxComponent$6", "invoke", "()Lkotlin/Unit;", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        return null;
    }
}
