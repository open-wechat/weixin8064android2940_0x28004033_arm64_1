package com.tencent.mm.chatroom.ui;

import android.content.res.Resources;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b5 implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ d5 f61114d;

    public b5(d5 d5Var) {
        this.f61114d = d5Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View v16) throws Resources.NotFoundException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        d5 d5Var = this.f61114d;
        o55.r rVar = (o55.r) ((oh5.n) d5Var.f61196h).getValue();
        z4 z4Var = new z4();
        a5 a5Var = new a5(d5Var, v16);
        Float f16 = d5Var.f61194f;
        int iFloatValue = f16 != null ? (int) f16.floatValue() : 0;
        Float f17 = d5Var.f61195g;
        rVar.h(v16, z4Var, a5Var, iFloatValue, f17 != null ? (int) f17.floatValue() : 0);
        ie0.a.i(true, this, "com/tencent/mm/chatroom/ui/RoomAccessVerifyApplicationUI$ApplicationAdapter$longClickListener$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
