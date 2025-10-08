package com.tencent.liteapp.ui;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class q implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Method f27739d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic.c f27740e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f27741f;

    public q(WxaLiteAppBaseView wxaLiteAppBaseView, Method method, ic.c cVar, Object[] objArr) {
        this.f27739d = method;
        this.f27740e = cVar;
        this.f27741f = objArr;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f27739d.invoke(this.f27740e, this.f27741f);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
