package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class c1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331263d;

    public c1(TestUI testUI) {
        this.f331263d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TestUI testUI = this.f331263d;
        String fromUserName = testUI.f133546f;
        String toUserName = testUI.f133545e;
        kotlin.jvm.internal.o.g(fromUserName, "fromUserName");
        kotlin.jvm.internal.o.g(toUserName, "toUserName");
        m2.j("MicroMsg.CgiTest", "getChatSessionId, fromUsrName = " + fromUserName + " , toUserName = " + toUserName, null);
        new fw2.c(fromUserName, toUserName, 0, null).j();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
