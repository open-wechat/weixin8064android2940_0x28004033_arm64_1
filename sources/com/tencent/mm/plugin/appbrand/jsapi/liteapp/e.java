package com.tencent.mm.plugin.appbrand.jsapi.liteapp;

import android.content.Context;
import com.tencent.mm.R;
import tw4.e1;

/* loaded from: classes8.dex */
public class e implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Object[] f76714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f76715e;

    public e(o oVar, Object[] objArr, Context context) {
        this.f76714d = objArr;
        this.f76715e = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        Object[] objArr = this.f76714d;
        if (objArr[1].equals(Boolean.TRUE)) {
            return;
        }
        Context context = this.f76715e;
        objArr[0] = e1.P(context, context.getString(R.string.f46545yv), this.f76715e.getString(R.string.f46576zq), true, false, new d(this));
    }
}
