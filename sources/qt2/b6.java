package qt2;

import android.app.ProgressDialog;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import java.lang.ref.WeakReference;

/* loaded from: classes7.dex */
public class b6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final WeakReference f339758d;

    /* renamed from: e, reason: collision with root package name */
    public final ft2.g2 f339759e;

    /* renamed from: f, reason: collision with root package name */
    public WeakReference f339760f;

    /* renamed from: g, reason: collision with root package name */
    public WeakReference f339761g;

    public b6(WeakReference weakReference, ft2.g2 g2Var) {
        this.f339758d = weakReference;
        this.f339759e = g2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        ft2.g2 g2Var;
        EditText editText;
        ProgressDialog progressDialog;
        WeakReference weakReference = this.f339758d;
        if (weakReference == null || (g2Var = this.f339759e) == null) {
            return;
        }
        s5 s5Var = (s5) weakReference.get();
        if (s5Var != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "show category.", null);
            s5Var.f340031e = g2Var;
            s5Var.notifyDataSetChanged();
        }
        WeakReference weakReference2 = this.f339760f;
        if (weakReference2 != null && (progressDialog = (ProgressDialog) weakReference2.get()) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "tipDialog dismiss.", null);
            progressDialog.dismiss();
        }
        WeakReference weakReference3 = this.f339761g;
        if (weakReference3 == null || (editText = (EditText) weakReference3.get()) == null) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SmartGalleryUI", "show keyboard.", null);
        editText.requestFocus();
        ((InputMethodManager) editText.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
    }
}
