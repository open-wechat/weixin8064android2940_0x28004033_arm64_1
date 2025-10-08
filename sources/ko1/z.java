package ko1;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292562d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ View f292563e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ View f292564f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f292565g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f292566h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ TextView f292567i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ TextView f292568m;

    public z(CleanAllMessagesUI cleanAllMessagesUI, View view, View view2, View view3, boolean z16, TextView textView, TextView textView2) {
        this.f292562d = cleanAllMessagesUI;
        this.f292563e = view;
        this.f292564f = view2;
        this.f292565g = view3;
        this.f292566h = z16;
        this.f292567i = textView;
        this.f292568m = textView2;
    }

    @Override // java.lang.Runnable
    public final void run() {
        CleanAllMessagesUI cleanAllMessagesUI = this.f292562d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = cleanAllMessagesUI.f90266f;
        if (i1Var != null) {
            i1Var.t();
        }
        cleanAllMessagesUI.f90266f = null;
        View view = this.f292563e;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.f292564f;
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view3 = this.f292565g;
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(0);
        Collections.reverse(arrayList3);
        ie0.a.d(view3, arrayList3.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$cleanCb$1$onDeleteDone$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        boolean z16 = this.f292566h;
        TextView textView = this.f292568m;
        TextView textView2 = this.f292567i;
        if (z16) {
            textView2.setText(cleanAllMessagesUI.getString(R.string.b8k));
            textView.setVisibility(0);
        } else {
            textView2.setText(cleanAllMessagesUI.getString(R.string.a_l));
            textView.setVisibility(8);
        }
        cleanAllMessagesUI.setResult(-1);
    }
}
