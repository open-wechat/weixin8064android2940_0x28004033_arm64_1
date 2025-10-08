package sh1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes7.dex */
public final class o0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356330d;

    public o0(CheckPackageContentUI checkPackageContentUI) {
        this.f356330d = checkPackageContentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        CheckPackageContentUI checkPackageContentUI = this.f356330d;
        w wVar = checkPackageContentUI.f87389q;
        if (wVar == null) {
            kotlin.jvm.internal.o.o("conversationAdapter");
            throw null;
        }
        if (wVar.v()) {
            w wVar2 = checkPackageContentUI.f87389q;
            if (wVar2 == null) {
                kotlin.jvm.internal.o.o("conversationAdapter");
                throw null;
            }
            Iterator it = wVar2.f356420e.iterator();
            while (it.hasNext()) {
                ((s) it.next()).f356380c = false;
            }
            wVar2.f356421f = 0;
            di5.a aVar = wVar2.f356422g;
            if (aVar != null) {
                aVar.invoke();
            }
            wVar2.notifyDataSetChanged();
            TextView textView = checkPackageContentUI.f87386n;
            if (textView == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView.setText(R.string.a75);
        } else {
            w wVar3 = checkPackageContentUI.f87389q;
            if (wVar3 == null) {
                kotlin.jvm.internal.o.o("conversationAdapter");
                throw null;
            }
            Iterator it5 = wVar3.f356420e.iterator();
            while (it5.hasNext()) {
                ((s) it5.next()).f356380c = true;
            }
            wVar3.f356421f = wVar3.f356420e.size();
            di5.a aVar2 = wVar3.f356422g;
            if (aVar2 != null) {
                aVar2.invoke();
            }
            wVar3.notifyDataSetChanged();
            TextView textView2 = checkPackageContentUI.f87386n;
            if (textView2 == null) {
                kotlin.jvm.internal.o.o("selectAllTv");
                throw null;
            }
            textView2.setText(R.string.a76);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
