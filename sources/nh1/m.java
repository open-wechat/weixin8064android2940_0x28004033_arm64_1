package nh1;

import com.tencent.mm.plugin.backup.roambackup.MmAoaManager;
import com.tencent.mm.ui.widget.dialog.e2;

/* loaded from: classes7.dex */
public final class m implements e2 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.plugin.backup.roambackup.k f311482a;

    public m(com.tencent.mm.plugin.backup.roambackup.k kVar) {
        this.f311482a = kVar;
    }

    @Override // com.tencent.mm.ui.widget.dialog.e2
    public final void onDismiss() {
        MmAoaManager.f87130a.g(this.f311482a);
    }
}
