package com.tencent.mm.plugin.magicbrush.jsapi.base;

import com.tencent.mm.ipcinvoker.j;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.ipcinvoker.type.IPCString;
import com.tencent.mm.plugin.magicbrush.base.MBJsEventBase;
import com.tencent.mm.plugin.magicbrush.jsapi.base.CallbackType;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l23.a0;
import l23.c0;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b&\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/magicbrush/jsapi/base/d;", "Lcom/tencent/mm/ipcinvoker/j;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/RequestType;", "Lcom/tencent/mm/plugin/magicbrush/jsapi/base/CallbackType;", "<init>", "()V", "mb-jsapi_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public abstract class d implements j {

    /* renamed from: d, reason: collision with root package name */
    public r f139308d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f139309e;

    /* renamed from: f, reason: collision with root package name */
    public String f139310f;

    /* renamed from: g, reason: collision with root package name */
    public c0 f139311g;

    public final synchronized void a(a0 data) {
        o.g(data, "data");
        if (this.f139309e) {
            m2.s("MicroMsg.SimpleMainProcessTask", "hy: task already released!", null);
            return;
        }
        this.f139309e = true;
        r rVar = this.f139308d;
        if (rVar != null) {
            rVar.a(new CallbackType.FinalCallback(new IPCString(data.toString())));
        } else {
            o.o("mCallback");
            throw null;
        }
    }

    public final synchronized void b(MBJsEventBase event) {
        o.g(event, "event");
        r rVar = this.f139308d;
        if (rVar == null) {
            o.o("mCallback");
            throw null;
        }
        rVar.a(new CallbackType.Event(event));
    }

    public abstract void c(a0 a0Var);

    public final a0 d(int i16, String str) {
        c0 c0Var = this.f139311g;
        if (c0Var != null) {
            return c0Var.h(i16, str);
        }
        o.o("mFakeJsApi");
        throw null;
    }

    public final a0 e() {
        c0 c0Var = this.f139311g;
        if (c0Var != null) {
            return c0Var.k();
        }
        o.o("mFakeJsApi");
        throw null;
    }

    @Override // com.tencent.mm.ipcinvoker.j
    public void invoke(Object obj, r callback) {
        RequestType data = (RequestType) obj;
        o.g(data, "data");
        o.g(callback, "callback");
        String value = data.f139305d.f64406d;
        o.f(value, "value");
        this.f139310f = value;
        String value2 = data.f139306e.f64406d;
        o.f(value2, "value");
        a0 a0Var = new a0(value2);
        this.f139308d = callback;
        this.f139311g = new w23.d(this);
        c(a0Var);
    }
}
