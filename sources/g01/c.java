package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;

/* loaded from: classes10.dex */
public final class c extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234522d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        super(0);
        this.f234522d = mySafeDeviceDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        String stringExtra = this.f234522d.getIntent().getStringExtra("INTENT_Device_Type");
        return stringExtra == null ? "" : stringExtra;
    }
}
