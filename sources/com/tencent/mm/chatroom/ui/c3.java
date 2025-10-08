package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class c3 implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y2 f61163d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d3 f61164e;

    public c3(d3 d3Var, y2 y2Var) {
        this.f61164e = d3Var;
        this.f61163d = y2Var;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        androidx.recyclerview.widget.f1 f1Var = ((o2) this.f61164e.f61189h).f61429a.f60832n;
        y2 y2Var = this.f61163d;
        f1Var.s(y2Var);
        y2Var.f61633m.performHapticFeedback(0, 2);
        ie0.a.i(true, this, "com/tencent/mm/chatroom/ui/GroupToolsManagereUI$ToolAdapter$3", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
