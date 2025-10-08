package com.tencent.mm.pluginsdk.model;

import android.content.Context;

/* loaded from: classes10.dex */
public abstract class f2 {

    /* renamed from: a, reason: collision with root package name */
    public static final String f179009a;

    static {
        StringBuilder sb6 = new StringBuilder("content://");
        sb6.append(com.tencent.mm.sdk.platformtools.a3.f181961b + ".plugin.gwallet.queryprovider");
        f179009a = sb6.toString();
    }

    public static void a(Context context, String[] strArr, s70.e eVar) {
        if (eVar == null || strArr == null || strArr.length == 0) {
            throw new IllegalArgumentException();
        }
        new e2(context, strArr, eVar).execute(new Void[0]);
    }
}
