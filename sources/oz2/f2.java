package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelManagerUI;

/* loaded from: classes6.dex */
public class f2 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f323307a;

    public f2(ContactLabelManagerUI contactLabelManagerUI, Runnable runnable) {
        this.f323307a = runnable;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelManagerUI", "showTextToast, has shown tip", null);
        Runnable runnable = this.f323307a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
