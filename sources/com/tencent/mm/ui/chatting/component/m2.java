package com.tencent.mm.ui.chatting.component;

import android.view.View;
import com.tencent.mm.ui.chatting.BaseChattingUIFragment;
import com.tencent.mm.ui.chatting.ChattingUIFragment;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class m2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ View f187760d;

    /* renamed from: e */
    public final /* synthetic */ o2 f187761e;

    public m2(o2 o2Var, View view) {
        this.f187761e = o2Var;
        this.f187760d = view;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/ChattingBizHalfScreenComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f187761e.f187882s = 3;
        nx4.c cVar = this.f187761e.f186947d;
        ((BaseChattingUIFragment) cVar.f315265m).j0().removeHeaderView(this.f187760d);
        ((ChattingUIFragment) this.f187761e.f186947d.f315264l).A.setIsTopShowAll(false);
        this.f187761e.f186947d.f315264l.d0(true, 0);
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/ChattingBizHalfScreenComponent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
