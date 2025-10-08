package com.tencent.mm.plugin.ipcall.ui;

import android.view.View;
import com.tencent.mm.ui.q9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class j2 implements q9 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ IPCallMsgUI f134402a;

    public j2(IPCallMsgUI iPCallMsgUI) {
        this.f134402a = iPCallMsgUI;
    }

    @Override // com.tencent.mm.ui.q9
    public void a(Object obj) {
    }

    @Override // com.tencent.mm.ui.q9
    public void b(Object obj) {
        IPCallMsgUI iPCallMsgUI = this.f134402a;
        if (iPCallMsgUI.f134162f.getCount() == 0) {
            iPCallMsgUI.f134161e.setVisibility(8);
            View view = iPCallMsgUI.f134164h;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$3", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$3", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        iPCallMsgUI.f134161e.setVisibility(0);
        View view2 = iPCallMsgUI.f134164h;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$3", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/ipcall/ui/IPCallMsgUI$3", "onPostReset", "(Ljava/lang/Object;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
