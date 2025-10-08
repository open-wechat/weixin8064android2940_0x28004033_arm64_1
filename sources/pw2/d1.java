package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class d1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331265d;

    public d1(TestUI testUI) {
        this.f331265d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TestUI testUI = this.f331265d;
        LinkedList linkedList = new LinkedList(ph5.c0.i(testUI.f133546f, testUI.f133545e));
        m2.j("MicroMsg.CgiTest", "getChatUserInfo, userNameList = " + linkedList, null);
        new fw2.d(linkedList).j();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
