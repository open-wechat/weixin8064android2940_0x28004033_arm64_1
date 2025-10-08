package com.tencent.tmsqmsp.oaid2;

import android.content.Context;
import com.tencent.mm.plugin.appbrand.jsapi.b6;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;

/* loaded from: classes8.dex */
public class w0 implements b {

    /* renamed from: b, reason: collision with root package name */
    private static Class f202289b;

    /* renamed from: c, reason: collision with root package name */
    private static Object f202290c;

    /* renamed from: d, reason: collision with root package name */
    private static Method f202291d;

    /* renamed from: e, reason: collision with root package name */
    private static Method f202292e;

    /* renamed from: a, reason: collision with root package name */
    private Context f202293a;

    public w0() throws ClassNotFoundException {
        try {
            t0.b("xm start");
            Class<?> cls = Class.forName("com.android.id.impl.IdProviderImpl");
            f202289b = cls;
            f202290c = cls.newInstance();
            f202291d = f202289b.getMethod(b6.NAME, Context.class);
            f202292e = f202289b.getMethod("getAAID", Context.class);
        } catch (Exception e16) {
            t0.c("xm reflect exception!".concat(String.valueOf(e16)));
        }
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void a(Context context, IVendorCallback iVendorCallback) {
        this.f202293a = context;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String d() {
        Method method;
        Object obj = f202290c;
        if (obj == null || (method = f202292e) == null) {
            return null;
        }
        return a(this.f202293a, obj, method);
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean e() {
        return (f202289b == null || f202290c == null) ? false : true;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void j() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public boolean k() {
        return true;
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public void l() {
    }

    @Override // com.tencent.tmsqmsp.oaid2.b
    public String a() {
        Method method;
        Object obj = f202290c;
        if (obj == null || (method = f202291d) == null) {
            return null;
        }
        return a(this.f202293a, obj, method);
    }

    private String a(Context context, Object obj, Method method) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
        if (obj == null || method == null) {
            return null;
        }
        try {
            Object objInvoke = method.invoke(obj, context);
            if (objInvoke != null) {
                return (String) objInvoke;
            }
            return null;
        } catch (Exception unused) {
            return null;
        }
    }
}
