package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class e1 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331269d;

    public e1(TestUI testUI) {
        this.f331269d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String userName = this.f331269d.f133545e;
        kotlin.jvm.internal.o.g(userName, "userName");
        m2.j("MicroMsg.CgiTest", "getBlackList, userName = ".concat(userName), null);
        new fw2.a(userName).j();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
