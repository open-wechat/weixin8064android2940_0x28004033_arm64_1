package com.tencent.mm.plugin.appbrand.menu.devtools;

import android.content.Context;
import android.widget.Toast;
import com.tencent.mm.plugin.appbrand.page.h7;

/* loaded from: classes6.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f80933d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f80934e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ h7 f80935f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(Context context, String str, h7 h7Var) {
        super(0);
        this.f80933d = context;
        this.f80934e = str;
        this.f80935f = h7Var;
    }

    @Override // di5.a
    public Object invoke() {
        Toast.makeText(this.f80933d, this.f80934e, 0).show();
        this.f80935f.T1().O();
        return oh5.f0.f319900a;
    }
}
