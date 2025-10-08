package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;

/* loaded from: classes3.dex */
public final class j0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkControlIconLayout f287470d;

    public j0(MultiTalkControlIconLayout multiTalkControlIconLayout) {
        this.f287470d = multiTalkControlIconLayout;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "mic btn state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        this.f287470d.setChecked(bool.booleanValue());
    }
}
