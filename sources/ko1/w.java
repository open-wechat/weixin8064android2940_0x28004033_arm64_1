package ko1;

import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanAllMessagesUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class w implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f292502d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanAllMessagesUI f292503e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f292504f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f292505g;

    public w(TextView textView, CleanAllMessagesUI cleanAllMessagesUI, TextView textView2, View view) {
        this.f292502d = textView;
        this.f292503e = cleanAllMessagesUI;
        this.f292504f = textView2;
        this.f292505g = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        CleanAllMessagesUI cleanAllMessagesUI = this.f292503e;
        this.f292502d.setText(cleanAllMessagesUI.getString(R.string.b8h));
        this.f292504f.setText("");
        View view = this.f292505g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$3$bs$1$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanAllMessagesUI$onCreate$3$bs$1$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CancellationSignal cancellationSignal = cleanAllMessagesUI.f90265e;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        cleanAllMessagesUI.f90265e = null;
    }
}
