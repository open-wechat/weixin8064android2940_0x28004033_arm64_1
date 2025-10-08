package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;

/* loaded from: classes10.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234524d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        super(0);
        this.f234524d = mySafeDeviceDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f234524d.getIntent().getStringExtra("INTENT_Device_Uid");
        return stringExtra == null ? "" : stringExtra;
    }
}
