package com.tencent.mm.plugin.appbrand.ui;

import android.os.Message;
import com.tencent.mm.msgsubscription.SubscribeMsgRequestResult;

/* loaded from: classes13.dex */
public class y implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ AppBrandAuthorizeUI f85112d;

    public y(AppBrandAuthorizeUI appBrandAuthorizeUI) {
        this.f85112d = appBrandAuthorizeUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Message.obtain(this.f85112d.R, 2, (SubscribeMsgRequestResult) obj).sendToTarget();
        return null;
    }
}
