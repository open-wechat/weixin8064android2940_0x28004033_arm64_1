package cl3;

import android.view.View;
import android.widget.EditText;
import com.tencent.mm.R;
import com.tencent.mm.plugin.repairer.ui.RepairerBlockDetectUI;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class r implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerBlockDetectUI f24936d;

    public r(RepairerBlockDetectUI repairerBlockDetectUI) {
        this.f24936d = repairerBlockDetectUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        hl.p1 p1VarL6 = this.f24936d.L6();
        if (p1VarL6.f262854c == null) {
            p1VarL6.f262854c = (EditText) p1VarL6.f262852a.findViewById(R.id.u0k);
        }
        String string = p1VarL6.f262854c.getText().toString();
        pl3.i.f328217j.b().f328226g = x8.U(string, 32L);
        ie0.a.h(this, "com/tencent/mm/plugin/repairer/ui/RepairerBlockDetectUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
