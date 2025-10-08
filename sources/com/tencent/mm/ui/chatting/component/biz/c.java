package com.tencent.mm.ui.chatting.component.biz;

import android.content.DialogInterface;
import android.content.Intent;
import bu0.x2;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class c implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f187090d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ a f187091e;

    public c(a aVar, boolean z16) {
        this.f187091e = aVar;
        this.f187090d = z16;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        a aVar = this.f187091e;
        vj.o oVar = aVar.f187068h;
        oVar.field_hadAlert = 1;
        if (oVar != null) {
            oVar.field_brandFlag |= 4;
            bu0.z.n(oVar);
        }
        if (!this.f187090d) {
            x2.Ca().f(aVar.f186947d.v());
            return;
        }
        Intent intent = new Intent("android.settings.LOCATION_SOURCE_SETTINGS");
        BaseChattingUIFragment baseChattingUIFragment = aVar.f186947d.f315264l;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(baseChattingUIFragment, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/biz/BizComponent$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        baseChattingUIFragment.startActivity((Intent) arrayList.get(0));
        ie0.a.f(baseChattingUIFragment, "com/tencent/mm/ui/chatting/component/biz/BizComponent$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
