package com.tencent.mm.plugin.finder.live.widget;

import com.tencent.mm.ui.widget.MMSwitchBtn;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class qb implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ wb f112905a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f112906b;

    public qb(wb wbVar, MMSwitchBtn mMSwitchBtn) {
        this.f112905a = wbVar;
        this.f112906b = mMSwitchBtn;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) throws JSONException {
        wb wbVar = this.f112905a;
        kotlinx.coroutines.flow.i2 i2Var = ((zd2.b2) wbVar.getBuContext().a(zd2.b2.class)).f443591m;
        MMSwitchBtn mMSwitchBtn = this.f112906b;
        ((kotlinx.coroutines.flow.g3) i2Var).i(Boolean.valueOf(mMSwitchBtn.f197967x));
        wbVar.d(mMSwitchBtn.f197967x);
        wb.f113515p.a(3, ((Boolean) ((kotlinx.coroutines.flow.g3) ((zd2.b2) wbVar.getBuContext().a(zd2.b2.class)).f443591m).getValue()).booleanValue() ? 1 : 0);
    }
}
