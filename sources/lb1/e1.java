package lb1;

import com.tencent.mm.ui.widget.MMSwitchBtn;

/* loaded from: classes.dex */
public final class e1 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f297111a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f297112b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ String f297113c;

    public e1(MMSwitchBtn mMSwitchBtn, String str, String str2) {
        this.f297111a = mMSwitchBtn;
        this.f297112b = str;
        this.f297113c = str2;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppBrand.PhoneNumberAddView", "onStatusChange, isChecked: " + z16, null);
        this.f297111a.setContentDescription(z16 ? this.f297112b : this.f297113c);
    }
}
