package ko1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.clean.ui.fileindexui.StorageDisableAlertUI;

/* loaded from: classes.dex */
public final class n6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ StorageDisableAlertUI f292325d;

    public n6(StorageDisableAlertUI storageDisableAlertUI) {
        this.f292325d = storageDisableAlertUI;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int i16 = StorageDisableAlertUI.f90400i;
        StorageDisableAlertUI storageDisableAlertUI = this.f292325d;
        storageDisableAlertUI.getClass();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.StorageDisableAlertUI", "showDialogView", null);
        com.tencent.mm.ui.widget.dialog.v1 v1Var = new com.tencent.mm.ui.widget.dialog.v1(storageDisableAlertUI);
        storageDisableAlertUI.f90404h = v1Var;
        v1Var.i(false);
        com.tencent.mm.ui.widget.dialog.v1 v1Var2 = storageDisableAlertUI.f90404h;
        if (v1Var2 == null) {
            kotlin.jvm.internal.o.o("dialog");
            throw null;
        }
        v1Var2.H = false;
        View viewInflate = LayoutInflater.from(storageDisableAlertUI).inflate(R.layout.e0v, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.sri);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.srk);
        TextView textView3 = (TextView) viewInflate.findViewById(R.id.srg);
        TextView textView4 = (TextView) viewInflate.findViewById(R.id.srf);
        textView.setText(storageDisableAlertUI.getString(R.string.nbr, (String) eo.q0.f222342a.c().f319917f));
        double d16 = storageDisableAlertUI.f90401e;
        if (d16 < 0.0d) {
            textView2.setVisibility(8);
        } else if (d16 < 1.0d) {
            textView2.setText(storageDisableAlertUI.getString(R.string.nbt));
        } else {
            StringBuilder sb6 = new StringBuilder();
            sb6.append((long) storageDisableAlertUI.f90401e);
            sb6.append('%');
            textView2.setText(storageDisableAlertUI.getString(R.string.nbs, sb6.toString()));
        }
        ql3.f.INSTANCE.c(25984, 201, "", "", "", Double.valueOf(storageDisableAlertUI.f90401e));
        textView3.setOnClickListener(new q6(storageDisableAlertUI));
        textView4.setOnClickListener(new r6(storageDisableAlertUI));
        com.tencent.mm.ui.widget.dialog.v1 v1Var3 = storageDisableAlertUI.f90404h;
        if (v1Var3 == null) {
            kotlin.jvm.internal.o.o("dialog");
            throw null;
        }
        v1Var3.k(viewInflate);
        com.tencent.mm.ui.widget.dialog.v1 v1Var4 = storageDisableAlertUI.f90404h;
        if (v1Var4 == null) {
            kotlin.jvm.internal.o.o("dialog");
            throw null;
        }
        v1Var4.q();
        ht4.b1.f264821d = true;
        if (vs4.c.a()) {
            textView.setOnLongClickListener(new s6(storageDisableAlertUI));
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
        }
    }
}
