package tw4;

import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class k7 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ m7 f367709d;

    public k7(m7 m7Var) {
        this.f367709d = m7Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        dialogInterface.dismiss();
        Intent intent = new Intent("android.settings.APPLICATION_DETAILS_SETTINGS");
        m7 m7Var = this.f367709d;
        intent.setData(Uri.fromParts("package", m7Var.f367727a.getPackageName(), null));
        intent.addFlags(268435456);
        Context context = m7Var.f367727a;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/ui/base/MMToast$14$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/ui/base/MMToast$14$1", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ql3.f.INSTANCE.idkeyStat(462L, 23L, 1L, true);
    }
}
