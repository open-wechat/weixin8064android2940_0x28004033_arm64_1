package com.tencent.mm.toolkit.frontia.core;

import android.os.Bundle;
import android.text.TextUtils;

/* loaded from: classes7.dex */
public abstract class b {

    /* renamed from: b */
    public final byte[] f184840b = new byte[0];

    /* renamed from: a */
    public final StringBuffer f184839a = new StringBuffer(String.valueOf(-1));

    public b() {
        new Bundle();
    }

    public b a(String str) {
        if (!TextUtils.isEmpty(str)) {
            StringBuffer stringBuffer = this.f184839a;
            stringBuffer.append(" --> ");
            stringBuffer.append(str);
        }
        return this;
    }

    public b b(int i16) {
        synchronized (this.f184840b) {
        }
        a(String.valueOf(i16));
        return this;
    }
}
