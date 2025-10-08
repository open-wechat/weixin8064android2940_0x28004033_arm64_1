package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class g1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331284d;

    public g1(TestUI testUI) {
        this.f331284d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TestUI testUI = this.f331284d;
        String userName = testUI.f133545e;
        boolean z16 = testUI.f133547g;
        kotlin.jvm.internal.o.g(userName, "userName");
        m2.j("MicroMsg.CgiTest", "setBlackList, userName = " + userName + ", swith = " + z16 + ", associateWxGameAccount = true", null);
        new fw2.e(userName, z16, true).j();
        testUI.f133547g = testUI.f133547g ^ true;
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
