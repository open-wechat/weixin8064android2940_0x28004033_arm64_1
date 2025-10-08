package com.tencent.liteapp.ui;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class a0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ Method f27647d;

    /* renamed from: e */
    public final /* synthetic */ ic.c f27648e;

    /* renamed from: f */
    public final /* synthetic */ Object[] f27649f;

    public a0(WxaLiteAppFragment wxaLiteAppFragment, Method method, ic.c cVar, Object[] objArr) {
        this.f27647d = method;
        this.f27648e = cVar;
        this.f27649f = objArr;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f27647d.invoke(this.f27648e, this.f27649f);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
