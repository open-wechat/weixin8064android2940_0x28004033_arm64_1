package oz2;

import com.tencent.mm.plugin.label.ui.ContactLabelSelectUI;

/* loaded from: classes10.dex */
public class f3 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f323308d;

    public f3(h3 h3Var) {
        this.f323308d = h3Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Label.ContactLabelSelectUI", "can not drag.", null);
        ContactLabelSelectUI contactLabelSelectUI = this.f323308d.f323326b;
        contactLabelSelectUI.M = false;
        contactLabelSelectUI.C.notifyDataSetChanged();
    }
}
