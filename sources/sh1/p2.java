package sh1;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.PackageManagerUI;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class p2 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MMClearEditText f356350d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ PackageManagerUI f356351e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ph1.h1 f356352f;

    public p2(MMClearEditText mMClearEditText, PackageManagerUI packageManagerUI, ph1.h1 h1Var) {
        this.f356350d = mMClearEditText;
        this.f356351e = packageManagerUI;
        this.f356352f = h1Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$changePackageName$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        String string = this.f356350d.getText().toString();
        if ((string.length() > 0) && string.length() <= 16) {
            StringBuilder sb6 = new StringBuilder("Try to change name from");
            PackageManagerUI packageManagerUI = this.f356351e;
            com.tencent.wechat.aff.affroam.g gVar = packageManagerUI.f87421f;
            if (gVar == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            sb6.append(gVar.f202442f);
            sb6.append(" to ");
            sb6.append(string);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.PackageManagerUI", sb6.toString(), null);
            com.tencent.wechat.aff.affroam.g gVar2 = packageManagerUI.f87421f;
            if (gVar2 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            boolean zB = kotlin.jvm.internal.o.b(gVar2.f202442f, string);
            ph1.h1 h1Var = this.f356352f;
            if (zB) {
                h1Var.hide();
                ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$changePackageName$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
                return;
            }
            String string2 = packageManagerUI.getString(R.string.mvy);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            com.tencent.mm.ui.widget.dialog.r3 r3VarG = com.tencent.mm.ui.widget.dialog.r3.g(packageManagerUI, string2, false, 3, null);
            com.tencent.wechat.aff.affroam.g gVar3 = packageManagerUI.f87421f;
            if (gVar3 == null) {
                kotlin.jvm.internal.o.o("pkgInfo");
                throw null;
            }
            o2 o2Var = new o2(r3VarG, packageManagerUI, string, h1Var);
            com.tencent.wechat.aff.affroam.g gVar4 = new com.tencent.wechat.aff.affroam.g();
            gVar4.parseFrom(gVar3.getData());
            gVar4.f202442f = string;
            com.tencent.mm.plugin.backup.roambackup.q0.f87256a.s(gVar4, o2Var);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/backup/roambackup/ui/pkg/PackageManagerUI$changePackageName$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
