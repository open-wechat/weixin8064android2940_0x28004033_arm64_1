package k83;

import com.tencent.mm.plugin.multitalk.ui.widget.MultiTalkControlIconLayout;

/* loaded from: classes3.dex */
public final class f0 implements androidx.lifecycle.k0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MultiTalkControlIconLayout f287375d;

    public f0(MultiTalkControlIconLayout multiTalkControlIconLayout) {
        this.f287375d = multiTalkControlIconLayout;
    }

    @Override // androidx.lifecycle.k0
    public void onChanged(Object obj) {
        Boolean bool = (Boolean) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MT.ControlPanelLogic", "camera btn state: " + bool, null);
        kotlin.jvm.internal.o.d(bool);
        this.f287375d.setChecked(bool.booleanValue());
    }
}
