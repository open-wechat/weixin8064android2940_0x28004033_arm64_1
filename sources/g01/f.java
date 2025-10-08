package g01;

import com.tencent.mm.plugin.account.security.ui.MySafeDeviceDetailUI;

/* loaded from: classes10.dex */
public final class f extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ MySafeDeviceDetailUI f234528d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(MySafeDeviceDetailUI mySafeDeviceDetailUI) {
        super(0);
        this.f234528d = mySafeDeviceDetailUI;
    }

    @Override // di5.a
    public Object invoke() {
        return Long.valueOf(this.f234528d.getIntent().getLongExtra("INTENT_Device_LastActiveTime", 0L));
    }
}
