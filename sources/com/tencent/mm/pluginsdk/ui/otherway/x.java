package com.tencent.mm.pluginsdk.ui.otherway;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.ui.widget.dialog.c4;

/* loaded from: classes3.dex */
public final class x implements n70.e0 {

    /* renamed from: a */
    public final /* synthetic */ c4 f180604a;

    /* renamed from: b */
    public final /* synthetic */ Intent f180605b;

    /* renamed from: c */
    public final /* synthetic */ Context f180606c;

    public x(c4 c4Var, Intent intent, Context context) {
        this.f180604a = c4Var;
        this.f180605b = intent;
        this.f180606c = context;
    }

    public void a(int i16, String str) {
        zs4.b.g(new w(this.f180604a, this.f180605b, this, this.f180606c, str));
    }
}
