package com.tencent.liteapp.ui;

import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes12.dex */
public class f0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Method f27673d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ic.c f27674e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object[] f27675f;

    public f0(WxaLiteAppTransparentUI wxaLiteAppTransparentUI, Method method, ic.c cVar, Object[] objArr) {
        this.f27673d = method;
        this.f27674e = cVar;
        this.f27675f = objArr;
    }

    @Override // java.lang.Runnable
    public void run() throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        try {
            this.f27673d.invoke(this.f27674e, this.f27675f);
        } catch (IllegalAccessException | InvocationTargetException unused) {
        }
    }
}
