package com.tencent.mm.plugin.appbrand.ipc;

import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public static final a f73980d = new a();

    public a() {
        super(0);
    }

    @Override // di5.a
    public Object invoke() {
        co.a.makeText(a3.f181960a, R.string.is, 0).show();
        try {
            oq4.l.u(a3.f181960a, "com.tencent.mm.ui.LauncherUI", new Intent().addFlags(268435456).addFlags(67108864), null);
        } catch (Exception unused) {
        }
        return oh5.f0.f319900a;
    }
}
