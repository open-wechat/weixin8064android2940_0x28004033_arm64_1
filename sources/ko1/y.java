package ko1;

import android.view.View;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CleanAllMessagesUI f292548d;

    public y(CleanAllMessagesUI cleanAllMessagesUI) {
        this.f292548d = cleanAllMessagesUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f292548d.finish();
        ie0.a.h(this, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
