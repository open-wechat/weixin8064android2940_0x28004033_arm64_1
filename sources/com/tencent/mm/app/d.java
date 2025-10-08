package com.tencent.mm.app;

import java.util.List;
import java.util.Objects;
import java.util.concurrent.Callable;
import org.json.JSONObject;

/* loaded from: classes11.dex */
public abstract class d {

    /* renamed from: a, reason: collision with root package name */
    public final String f50681a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f50682b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f50683c;

    /* renamed from: d, reason: collision with root package name */
    public final c f50684d;

    /* renamed from: e, reason: collision with root package name */
    public final b f50685e;

    /* renamed from: h, reason: collision with root package name */
    public volatile boolean f50688h;

    /* renamed from: f, reason: collision with root package name */
    public volatile Object f50686f = null;

    /* renamed from: g, reason: collision with root package name */
    public volatile Callable f50687g = null;

    /* renamed from: i, reason: collision with root package name */
    public volatile boolean f50689i = false;

    public d(List list, String str, boolean z16, boolean z17, c cVar, b bVar) {
        this.f50688h = false;
        if (list != null) {
            list.add(this);
        }
        this.f50681a = str;
        this.f50682b = z16;
        this.f50683c = z17;
        this.f50684d = cVar;
        this.f50685e = bVar;
        if (cVar == null && bVar == null) {
            return;
        }
        this.f50688h = true;
    }

    public final void a(StringBuilder sb6) {
        boolean z16;
        synchronized (this) {
            z16 = this.f50688h;
        }
        if (z16) {
            try {
                c cVar = this.f50684d;
                String str = this.f50681a;
                if (cVar != null) {
                    cVar.a(this, sb6, str);
                    return;
                }
                if (str != null && !str.isEmpty()) {
                    sb6.append(str);
                }
                sb6.append(c(true));
            } catch (Throwable unused) {
            }
        }
    }

    public final void b(JSONObject jSONObject, boolean z16, boolean z17) {
        boolean z18;
        boolean z19;
        synchronized (this) {
            z18 = this.f50688h;
        }
        if (z18) {
            if (z16 || !this.f50682b) {
                if (z17) {
                    synchronized (this) {
                        z19 = this.f50683c;
                    }
                    if (z19) {
                        return;
                    }
                }
                b bVar = this.f50685e;
                String str = this.f50681a;
                try {
                    if (bVar != null) {
                        JSONObject jSONObject2 = new JSONObject();
                        bVar.a(this, jSONObject2, str);
                        if (jSONObject2.length() > 0) {
                            jSONObject.put(str, jSONObject2);
                        }
                    } else {
                        c cVar = this.f50684d;
                        if (cVar != null) {
                            StringBuilder sb6 = new StringBuilder();
                            cVar.a(this, sb6, str);
                            jSONObject.put(str, sb6.toString());
                        } else if (str == null) {
                        } else {
                            jSONObject.put(str, c(true));
                        }
                    }
                } catch (Throwable unused) {
                }
            }
        }
    }

    public final synchronized Object c(boolean z16) {
        try {
            if (this.f50688h && this.f50687g != null && (!z16 || !this.f50689i)) {
                this.f50686f = this.f50687g.call();
                this.f50689i = true;
            }
        } catch (Throwable unused) {
        }
        return this.f50686f;
    }

    public final synchronized Object d(boolean z16, Object obj) {
        Object objC = c(z16);
        if (objC != null) {
            obj = objC;
        }
        return obj;
    }

    public final synchronized d e(Object obj) {
        this.f50686f = obj;
        this.f50687g = null;
        this.f50688h = true;
        return this;
    }

    public final synchronized d f(Callable callable) {
        Objects.requireNonNull(callable);
        this.f50686f = null;
        this.f50687g = callable;
        this.f50688h = true;
        return this;
    }
}
