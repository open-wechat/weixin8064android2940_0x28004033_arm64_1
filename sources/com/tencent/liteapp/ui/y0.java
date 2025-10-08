package com.tencent.liteapp.ui;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class y0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Method f27769d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic.c f27770e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f27771f;

    public y0(WxaLiteAppUI wxaLiteAppUI, Method method, ic.c cVar, Object[] objArr) {
        this.f27769d = method;
        this.f27770e = cVar;
        this.f27771f = objArr;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f27769d.invoke(this.f27770e, this.f27771f);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
