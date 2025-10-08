package ko1;

import android.view.MenuItem;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.CleanOtherAccountUI;
import com.tencent.wcdb.support.CancellationSignal;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public final class g6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f292022d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ CleanOtherAccountUI f292023e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ TextView f292024f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ View f292025g;

    public g6(TextView textView, CleanOtherAccountUI cleanOtherAccountUI, TextView textView2, View view) {
        this.f292022d = textView;
        this.f292023e = cleanOtherAccountUI;
        this.f292024f = textView2;
        this.f292025g = view;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        CleanOtherAccountUI cleanOtherAccountUI = this.f292023e;
        this.f292022d.setText(cleanOtherAccountUI.getString(R.string.b8h));
        this.f292024f.setText("");
        View view = this.f292025g;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$3$bs$1$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/clean/ui/fileindexui/CleanOtherAccountUI$initUI$3$bs$1$3", "onMMMenuItemSelected", "(Landroid/view/MenuItem;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        CancellationSignal cancellationSignal = cleanOtherAccountUI.f90398f;
        if (cancellationSignal != null) {
            cancellationSignal.cancel();
        }
        cleanOtherAccountUI.f90398f = null;
    }
}
