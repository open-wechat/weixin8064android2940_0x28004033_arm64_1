package pw2;

import android.view.View;
import com.tencent.mm.modelbase.c3;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class w0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331346d;

    public w0(TestUI testUI) {
        this.f331346d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        bv4.m mVarC = bv4.n0.c(uv.e0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        int i16 = TestUI.f133544i;
        TestUI testUI = this.f331346d;
        String from_username = testUI.f133546f;
        String to_username = testUI.f133545e;
        kotlin.jvm.internal.o.g(from_username, "from_username");
        kotlin.jvm.internal.o.g(to_username, "to_username");
        ((rg0.n) c3.f66498b).f345564a.f345592b.g(new pl1.d(3, "S1_BgAAdQoEcfnVwzCiSbiVnB7BOg@gamelifesess", from_username, to_username, "this is the first gamelife text", -1L));
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$11", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
