package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;

/* loaded from: classes6.dex */
public class i3 implements com.tencent.mm.ui.widget.dialog.t1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Runnable f323332a;

    public i3(ContactLabelSelectUI contactLabelSelectUI, Runnable runnable) {
        this.f323332a = runnable;
    }

    @Override // com.tencent.mm.ui.widget.dialog.t1
    public void a(boolean z16, String str) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "showTextToast, has shown tip", null);
        Runnable runnable = this.f323332a;
        if (runnable != null) {
            runnable.run();
        }
    }
}
