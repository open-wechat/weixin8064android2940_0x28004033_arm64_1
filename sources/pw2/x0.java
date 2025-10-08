package pw2;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.gamelife.ui.GameLifeConversationUI;
import com.tencent.mm.plugin.gamelife.ui.TestUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class x0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TestUI f331348d;

    public x0(TestUI testUI) {
        this.f331348d = testUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TestUI testUI = this.f331348d;
        Intent intent = new Intent(this.f331348d, (Class<?>) GameLifeConversationUI.class);
        intent.putExtra("TEST", true);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(testUI, arrayList2.toArray(), "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        testUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(testUI, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$12", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/gamelife/ui/TestUI$onCreate$12", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
