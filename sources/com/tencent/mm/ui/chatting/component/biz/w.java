package com.tencent.mm.ui.chatting.component.biz;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.ui.LauncherUI;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;
import java.util.List;
import wq4.gi6;
import wq4.hi6;

/* loaded from: classes2.dex */
public class w implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ LauncherUI f187129d;

    /* renamed from: e */
    public final /* synthetic */ List f187130e;

    /* renamed from: f */
    public final /* synthetic */ i0 f187131f;

    public w(a aVar, LauncherUI launcherUI, List list, i0 i0Var) {
        this.f187129d = launcherUI;
        this.f187130e = list;
        this.f187131f = i0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/chatting/component/biz/BizComponent$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        r3 r3VarG = r3.g(view.getContext(), view.getContext().getString(R.string.ak0), false, 0, null);
        r3VarG.show();
        gi6 gi6Var = new gi6();
        com.tencent.mm.modelbase.l lVar = new com.tencent.mm.modelbase.l();
        lVar.f66577d = 7386;
        lVar.f66576c = "/cgi-bin/micromsg-bin/usebizmuteflag";
        lVar.f66574a = gi6Var;
        lVar.f66575b = new hi6();
        com.tencent.mm.modelbase.o oVarA = lVar.a();
        com.tencent.mm.modelbase.i iVar = new com.tencent.mm.modelbase.i();
        iVar.k(oVarA);
        iVar.f66560i = true;
        iVar.j().m(this.f187129d).s(new v(this, r3VarG));
        ie0.a.h(this, "com/tencent/mm/ui/chatting/component/biz/BizComponent$26", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
