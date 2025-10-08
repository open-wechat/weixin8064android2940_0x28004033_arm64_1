package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.chatroom.ui.GroupToolsManagereUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class cb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ pb f187171d;

    public cb(pb pbVar) {
        this.f187171d = pbVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/GroupToolsComponet$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.roomtools.GroupToolsComponet", "stickManagerLl click", null);
        pb pbVar = this.f187171d;
        Intent intent = new Intent(pbVar.f186947d.g(), (Class<?>) GroupToolsManagereUI.class);
        intent.putExtra("key_chatroomname", pbVar.f186947d.v());
        intent.putParcelableArrayListExtra("key_recent_use_tools", pbVar.f187944z);
        Activity activityG = pbVar.f186947d.g();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(activityG, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/GroupToolsComponet$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/component/GroupToolsComponet$4", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        pbVar.D.alive();
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/GroupToolsComponet$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
