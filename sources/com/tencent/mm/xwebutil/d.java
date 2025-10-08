package com.tencent.mm.xwebutil;

import android.webkit.ValueCallback;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes6.dex */
public class d implements ValueCallback {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ ValueCallback f201451a;

    public d(ValueCallback valueCallback) {
        this.f201451a = valueCallback;
    }

    @Override // android.webkit.ValueCallback
    public void onReceiveValue(Object obj) {
        Integer num = (Integer) obj;
        m2.j("XFilesReaderLogic", "readFileByXWeb onReceiveValue: " + num, null);
        int iIntValue = num.intValue();
        ValueCallback valueCallback = this.f201451a;
        if (iIntValue == 0) {
            valueCallback.onReceiveValue(0);
        } else {
            valueCallback.onReceiveValue(-102);
        }
    }
}
