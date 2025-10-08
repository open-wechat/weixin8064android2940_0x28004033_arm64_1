package com.tencent.mm.plugin.fav.ui.detail;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes13.dex */
public class g0 implements n70.a0 {

    /* renamed from: a */
    public final /* synthetic */ Context f95130a;

    /* renamed from: b */
    public final /* synthetic */ String f95131b;

    /* renamed from: c */
    public final /* synthetic */ String f95132c;

    public g0(Context context, String str, String str2) {
        this.f95130a = context;
        this.f95131b = str;
        this.f95132c = str2;
    }

    @Override // n70.a0
    public void a(String str, String str2) {
        Context context = this.f95130a;
        co.a.makeText(context, context.getString(R.string.bm2, mt4.c.c(str2)), 1).show();
        ((rd5.t0) rd5.t0.f344539d).g(new f0(this, str2));
    }

    @Override // n70.a0
    public void b(String str, String str2) {
        co.a.makeText(this.f95130a, this.f95132c, 1).show();
    }
}
