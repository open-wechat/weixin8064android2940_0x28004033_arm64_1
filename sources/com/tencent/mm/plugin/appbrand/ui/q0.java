package com.tencent.mm.plugin.appbrand.ui;

import android.os.Message;
import com.tencent.mm.msgsubscription.presenter.SubscribeMsgSettingData;

/* loaded from: classes13.dex */
public class q0 implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f84725d;

    public q0(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f84725d = appBrandAuthorizeUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Message.obtain(this.f84725d.R, 1, (SubscribeMsgSettingData) obj).sendToTarget();
        return null;
    }
}
