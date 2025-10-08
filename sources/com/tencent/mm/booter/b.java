package com.tencent.mm.booter;

import com.tencent.mm.autogen.events.RecordStateChangeEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.p5;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import nt0.l7;
import nt0.m7;

/* loaded from: classes13.dex */
public class b implements l7 {

    /* renamed from: c */
    public static l7 f60392c;

    /* renamed from: d */
    public static volatile b f60393d;

    /* renamed from: a */
    public final List f60394a = new ArrayList();

    /* renamed from: b */
    public IListener f60395b;

    public b() {
        ((p5) bv4.n0.c(p5.class)).aa(new a(this));
        if (this.f60395b == null) {
            final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
            this.f60395b = new IListener<RecordStateChangeEvent>(b0Var) { // from class: com.tencent.mm.booter.BackgroundPlayer$2
                @Override // com.tencent.mm.sdk.event.IListener
                public boolean callback(IEvent iEvent) {
                    int i16 = ((RecordStateChangeEvent) iEvent).f52014g.f213303a;
                    b bVar = this.f60325d;
                    if (i16 == 0) {
                        bVar.a();
                        return false;
                    }
                    if (i16 != 1) {
                        return false;
                    }
                    bVar.b();
                    return false;
                }
            };
        }
        this.f60395b.alive();
    }

    public static l7 c() {
        if (f60392c == null) {
            f60392c = d();
        }
        return f60392c;
    }

    public static b d() {
        if (f60393d == null) {
            synchronized (b.class) {
                if (f60393d == null) {
                    f60393d = new b();
                }
            }
        }
        return f60393d;
    }

    public void a() {
        List list = this.f60394a;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((m7) it.next()).c();
        }
    }

    public void b() {
        List list = this.f60394a;
        if (list == null) {
            return;
        }
        Iterator it = ((ArrayList) list).iterator();
        while (it.hasNext()) {
            ((m7) it.next()).b();
        }
    }
}
