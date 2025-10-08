package com.tencent.mm.plugin.appbrand.appcache;

import android.content.Context;
import com.tencent.mm.R;

/* loaded from: classes6.dex */
public class f9 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f71148d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f71149e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f71150f;

    public f9(g9 g9Var, String str, int i16, String str2) {
        this.f71148d = str;
        this.f71149e = i16;
        this.f71150f = str2;
    }

    @Override // java.lang.Runnable
    public void run() {
        com.tencent.mm.plugin.appbrand.task.s0 s0VarB = com.tencent.mm.plugin.appbrand.task.s0.B();
        int i16 = this.f71149e;
        String str = this.f71148d;
        s0VarB.s(str, i16);
        Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
        Object[] objArr = new Object[1];
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        String str2 = this.f71150f;
        if (str2 != null) {
            str = str2;
        }
        objArr[0] = str;
        co.a.makeText(context, context.getString(R.string.f46221p7, objArr), 1).show();
    }
}
