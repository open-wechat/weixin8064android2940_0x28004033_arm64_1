package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;

/* loaded from: classes10.dex */
public class d2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ e2 f323290d;

    public d2(e2 e2Var) {
        this.f323290d = e2Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "can not drag.", null);
        ContactLabelManagerUI contactLabelManagerUI = this.f323290d.f323300b;
        contactLabelManagerUI.f134763J = false;
        contactLabelManagerUI.B.notifyDataSetChanged();
    }
}
