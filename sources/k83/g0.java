package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;

/* loaded from: classes3.dex */
public final class g0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkControlIconLayout f287389d;

    public g0(MultiTalkControlIconLayout multiTalkControlIconLayout) {
        this.f287389d = multiTalkControlIconLayout;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "cameraEnable state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        this.f287389d.setIconEnabled(bool.booleanValue());
    }
}
