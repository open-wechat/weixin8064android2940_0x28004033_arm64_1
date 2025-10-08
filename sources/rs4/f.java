package rs4;

import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.R;
import com.tencent.mm.sandbox.updater.AppUpdaterUI;
import com.tencent.mm.sdk.platformtools.w9;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class f implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m f349258d;

    public f(m mVar) {
        this.f349258d = mVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        Intent intent = new Intent("android.intent.action.VIEW", Uri.parse("https://" + w9.a(R.string.fyt) + "/"));
        intent.addFlags(268435456);
        AppUpdaterUI appUpdaterUI = this.f349258d.f349304a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(appUpdaterUI, arrayList.toArray(), "com/tencent/mm/sandbox/updater/AppUpdaterUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        appUpdaterUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(appUpdaterUI, "com/tencent/mm/sandbox/updater/AppUpdaterUI$1$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
