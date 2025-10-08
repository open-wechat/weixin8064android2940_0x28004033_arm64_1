package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;

/* loaded from: classes10.dex */
public final class e extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234526d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        super(0);
        this.f234526d = mySafeDeviceDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Boolean.valueOf(this.f234526d.getIntent().getBooleanExtra("INTENT_Device_IsOnline", false));
    }
}
