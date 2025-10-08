package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;

/* loaded from: classes.dex */
public final class h1 implements View.OnClickListener {

    /* renamed from: d */
    public static final h1 f331288d = new h1();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TestUI.f133544i;
        LinkedList linkedList = new LinkedList(ph5.b0.c("S1_BgAAdQoEcfnVwzCiSbiVnB7BOg@gamelifesess"));
        m2.j("MicroMsg.CgiTest", "getSessionData, sesseionIdList = " + linkedList, null);
        new fw2.b(linkedList).j();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
