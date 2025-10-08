package gr4;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.recovery.ui.RecoveryToolsUI;
import com.tencent.mm.recovery.ui.RecoveryUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class m implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecoveryUI f255523d;

    public m(RecoveryUI recoveryUI) {
        this.f255523d = recoveryUI;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/recovery/ui/RecoveryUI$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        RecoveryUI recoveryUI = this.f255523d;
        Intent intent = new Intent(this.f255523d, (Class<?>) RecoveryToolsUI.class);
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(recoveryUI, arrayList2.toArray(), "com/tencent/mm/recovery/ui/RecoveryUI$1", "onLongClick", "(Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        recoveryUI.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(recoveryUI, "com/tencent/mm/recovery/ui/RecoveryUI$1", "onLongClick", "(Landroid/view/View;)Z", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.i(true, this, "com/tencent/mm/recovery/ui/RecoveryUI$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
