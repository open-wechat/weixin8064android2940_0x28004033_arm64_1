package sh1;

import android.app.Activity;
import android.widget.ListView;
import com.tencent.mm.plugin.backup.roambackup.ui.pkg.SelectContactUI;

/* loaded from: classes7.dex */
public final class q3 implements com.tencent.mm.ui.contact.k4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SelectContactUI f356366d;

    public q3(SelectContactUI selectContactUI) {
        this.f356366d = selectContactUI;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public ListView M3() {
        ListView listView = this.f356366d.f87430f;
        if (listView != null) {
            return listView;
        }
        kotlin.jvm.internal.o.o("searchResultLv");
        throw null;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public String P5(com.tencent.mm.ui.contact.item.d dVar) {
        return "";
    }

    @Override // com.tencent.mm.ui.contact.k4
    public Activity getActivity() {
        return this.f356366d;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean m5(com.tencent.mm.ui.contact.item.d dVar) {
        return false;
    }

    @Override // com.tencent.mm.ui.contact.k4
    public boolean t4(com.tencent.mm.ui.contact.item.d dVar) {
        ph1.u uVar;
        if (dVar == null || (uVar = this.f356366d.f87443v) == null) {
            return false;
        }
        return uVar.isSelected(dVar.f193927r);
    }
}
