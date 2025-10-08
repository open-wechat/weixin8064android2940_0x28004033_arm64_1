package cl3;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.plugin.repairer.ui.RepairerShowMsgXmlUI;

/* loaded from: classes.dex */
public final class t4 implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RepairerShowMsgXmlUI f24966d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f24967e;

    public t4(RepairerShowMsgXmlUI repairerShowMsgXmlUI, String str) {
        this.f24966d = repairerShowMsgXmlUI;
        this.f24967e = str;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        kotlin.jvm.internal.o.g(it, "it");
        RepairerShowMsgXmlUI repairerShowMsgXmlUI = this.f24966d;
        com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1((Context) repairerShowMsgXmlUI.getContext(), 0, false);
        i1Var.f198461i = new r4(repairerShowMsgXmlUI);
        i1Var.f198469q = new s4(repairerShowMsgXmlUI, this.f24967e);
        i1Var.u();
        return true;
    }
}
