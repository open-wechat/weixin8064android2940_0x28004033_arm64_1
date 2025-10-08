package com.tencent.mm.zoomimage.subsampling.internal;

import android.graphics.Bitmap;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

/* loaded from: classes7.dex */
public final class v0 implements AutoCloseable {

    /* renamed from: d, reason: collision with root package name */
    public final wa5.k f201739d;

    /* renamed from: e, reason: collision with root package name */
    public final va5.h f201740e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f201741f;

    /* renamed from: g, reason: collision with root package name */
    public final List f201742g;

    /* renamed from: h, reason: collision with root package name */
    public final Object f201743h;

    /* renamed from: i, reason: collision with root package name */
    public int f201744i;

    /* renamed from: m, reason: collision with root package name */
    public final va5.c f201745m;

    public v0(wa5.k logger, va5.h regionDecoder) {
        kotlin.jvm.internal.o.g(logger, "logger");
        kotlin.jvm.internal.o.g(regionDecoder, "regionDecoder");
        this.f201739d = logger;
        this.f201740e = regionDecoder;
        ArrayList arrayList = new ArrayList();
        this.f201742g = arrayList;
        this.f201743h = new Object();
        this.f201745m = (va5.c) ((oh5.n) ((d) regionDecoder).f201556i).getValue();
        arrayList.add(regionDecoder);
        this.f201744i++;
        logger.a(new r0(this));
    }

    public final Bitmap a(wa5.e srcRect, int i16) {
        boolean z16;
        va5.h dVar;
        kotlin.jvm.internal.o.g(srcRect, "srcRect");
        synchronized (this.f201743h) {
            z16 = this.f201741f;
        }
        if (!(!z16)) {
            throw new IllegalStateException(("TileDecoder is closed. " + this.f201740e).toString());
        }
        t0 t0Var = new t0(srcRect, i16);
        synchronized (this.f201743h) {
            dVar = ((ArrayList) this.f201742g).isEmpty() ^ true ? (va5.h) ((ArrayList) this.f201742g).remove(0) : null;
        }
        if (dVar == null) {
            this.f201744i++;
            this.f201739d.a(new u0(this));
            d dVar2 = (d) this.f201740e;
            dVar = new d(dVar2.f201551d, dVar2.f201552e, (va5.c) ((oh5.n) dVar2.f201556i).getValue());
        }
        Bitmap bitmap = (Bitmap) t0Var.invoke(dVar);
        synchronized (this.f201743h) {
            if (this.f201741f) {
                try {
                    ((d) dVar).close();
                } catch (RuntimeException e16) {
                    throw e16;
                } catch (Exception unused) {
                }
            } else {
                ((ArrayList) this.f201742g).add(dVar);
            }
        }
        return bitmap;
    }

    @Override // java.lang.AutoCloseable
    public void close() {
        boolean z16;
        synchronized (this.f201743h) {
            z16 = this.f201741f;
        }
        if (z16) {
            return;
        }
        this.f201741f = true;
        this.f201739d.a(new s0(this));
        synchronized (this.f201743h) {
            Iterator it = ((ArrayList) this.f201742g).iterator();
            while (it.hasNext()) {
                va5.h hVar = (va5.h) it.next();
                kotlin.jvm.internal.o.g(hVar, "<this>");
                try {
                    ((d) hVar).close();
                } catch (RuntimeException e16) {
                    throw e16;
                } catch (Exception unused) {
                }
            }
            ((ArrayList) this.f201742g).clear();
        }
    }

    public String toString() {
        return "TileDecoder(" + this.f201740e + ')';
    }
}
