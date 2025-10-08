package com.tencent.mm.plugin.webwx.ui;

import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;

/* loaded from: classes7.dex */
public final class n extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ LoginDeviceListUI f177856d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(LoginDeviceListUI loginDeviceListUI) {
        super(0);
        this.f177856d = loginDeviceListUI;
    }

    @Override // di5.a
    public Object invoke() {
        return (RecyclerView) this.f177856d.findViewById(R.id.f42107ip0);
    }
}
