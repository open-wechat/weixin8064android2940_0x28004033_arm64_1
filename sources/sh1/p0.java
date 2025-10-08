package sh1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.CheckPackageContentUI;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ CheckPackageContentUI f356345d;

    public p0(CheckPackageContentUI checkPackageContentUI) {
        this.f356345d = checkPackageContentUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.W, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 9L;
        roamBackupRecoverReport28098Struct.f57143e = 5L;
        roamBackupRecoverReport28098Struct.k();
        int i16 = CheckPackageContentUI.f87380x;
        CheckPackageContentUI checkPackageContentUI = this.f356345d;
        checkPackageContentUI.getClass();
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(checkPackageContentUI, 0, 0, false);
        View viewInflate = LayoutInflater.from(checkPackageContentUI).inflate(R.layout.dq1, (ViewGroup) null);
        TextView textView = (TextView) viewInflate.findViewById(R.id.riu);
        w wVar = checkPackageContentUI.f87389q;
        if (wVar == null) {
            kotlin.jvm.internal.o.o("conversationAdapter");
            throw null;
        }
        if (wVar.v()) {
            textView.setText(R.string.mfg);
        } else {
            textView.setText(R.string.mfi);
        }
        ((Button) viewInflate.findViewById(R.id.ris)).setOnClickListener(new r0(o3Var));
        ((Button) viewInflate.findViewById(R.id.rit)).setOnClickListener(new s0(o3Var, checkPackageContentUI));
        o3Var.k(viewInflate, 0, 0);
        o3Var.A();
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/CheckPackageContentUI$onCreate$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
