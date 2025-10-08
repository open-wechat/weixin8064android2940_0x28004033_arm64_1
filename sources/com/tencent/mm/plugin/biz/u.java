package com.tencent.mm.plugin.biz;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.a3;
import oh5.f0;

/* loaded from: classes.dex */
public final class u extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ Context f88471d;

    /* renamed from: e */
    public final /* synthetic */ w f88472e;

    /* renamed from: f */
    public final /* synthetic */ String f88473f;

    /* renamed from: g */
    public final /* synthetic */ Intent f88474g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u(Context context, w wVar, String str, Intent intent) {
        super(1);
        this.f88471d = context;
        this.f88472e = wVar;
        this.f88473f = str;
        this.f88474g = intent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (((Boolean) obj).booleanValue()) {
            Context context = this.f88471d;
            if ((context instanceof Activity) && ((Activity) context).isFinishing()) {
                context = a3.f181960a;
            }
            kotlin.jvm.internal.o.d(context);
            this.f88472e.f(context, this.f88473f, this.f88474g);
        }
        return f0.f319900a;
    }
}
