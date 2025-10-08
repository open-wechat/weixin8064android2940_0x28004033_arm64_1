package pw2;

import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public static final j1 f331298d = new j1();

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TestUI.f133544i;
        m2.j("MicroMsg.CgiTest", "setChatSessionData, sessionId = S1_BgAAdQoEcfnVwzCiSbiVnB7BOg@gamelifesess, mask = 1, switch = false", null);
        new fw2.f("S1_BgAAdQoEcfnVwzCiSbiVnB7BOg@gamelifesess", 1L, false).j();
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
