package sh1;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.Button;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.RoamBackupRecoverReport28098Struct;
import com.tencent.mm.plugin.backup.roambackup.ui.component.DialogActionBar;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class s2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ PackageManagerUI f356384d;

    public s2(PackageManagerUI packageManagerUI) {
        this.f356384d = packageManagerUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoamReport28098", "start simple report for pageAction=" + com.tencent.mm.plugin.backup.roambackup.x1.L, null);
        RoamBackupRecoverReport28098Struct roamBackupRecoverReport28098Struct = new RoamBackupRecoverReport28098Struct();
        roamBackupRecoverReport28098Struct.f57142d = 8L;
        roamBackupRecoverReport28098Struct.f57143e = 2L;
        roamBackupRecoverReport28098Struct.k();
        int i16 = PackageManagerUI.f87419n;
        PackageManagerUI packageManagerUI = this.f356384d;
        packageManagerUI.getClass();
        ph1.h1 h1Var = new ph1.h1(packageManagerUI);
        View viewInflate = LayoutInflater.from(packageManagerUI.getContext()).inflate(R.layout.dq0, (ViewGroup) null);
        DialogActionBar dialogActionBar = (DialogActionBar) viewInflate.findViewById(R.id.rie);
        dialogActionBar.setTitle(R.string.my2);
        dialogActionBar.setCancelClose(new m2(h1Var));
        MMClearEditText mMClearEditText = (MMClearEditText) viewInflate.findViewById(R.id.rf2);
        zg1.c cVar = zg1.c.f444641a;
        com.tencent.wechat.aff.affroam.g gVar = packageManagerUI.f87421f;
        if (gVar == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        String strA = cVar.a(gVar);
        mMClearEditText.setHint(strA);
        com.tencent.wechat.aff.affroam.g gVar2 = packageManagerUI.f87421f;
        if (gVar2 == null) {
            kotlin.jvm.internal.o.o("pkgInfo");
            throw null;
        }
        String str = gVar2.f202442f;
        kotlin.jvm.internal.o.f(str, "getPackageName(...)");
        if (!wk5.i0.w(str, "WXGBACKUPPACKAGEPREFIX_", false)) {
            char[] charArray = strA.toCharArray();
            kotlin.jvm.internal.o.f(charArray, "toCharArray(...)");
            mMClearEditText.setText(charArray, 0, charArray.length);
        }
        ((Button) viewInflate.findViewById(R.id.rf1)).setOnClickListener(new p2(mMClearEditText, packageManagerUI, h1Var));
        h1Var.setContentView(viewInflate);
        Window window = h1Var.getWindow();
        kotlin.jvm.internal.o.d(window);
        window.setSoftInputMode(52);
        h1Var.show();
        mMClearEditText.requestFocus();
        mMClearEditText.setSelection(mMClearEditText.getText().length());
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$onCreate$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
