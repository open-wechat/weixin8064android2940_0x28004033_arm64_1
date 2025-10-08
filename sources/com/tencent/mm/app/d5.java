package com.tencent.mm.app;

import java.util.Iterator;

/* loaded from: classes11.dex */
public class d5 extends com.tencent.matrix.lifecycle.h {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ c5 f50697a;

    public d5(c5 c5Var) {
        this.f50697a = c5Var;
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onEnterForeground() {
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        final String str2 = com.tencent.matrix.lifecycle.owners.f0.f34148q;
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.app.d5$$b
            @Override // java.lang.Runnable
            public final void run() {
                c5 c5Var = this.f50700d.f50697a;
                final String str3 = str2;
                c5Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcForegroundDelegate", "onProcessForeground", null);
                c5Var.f50674a = true;
                synchronized (c5Var.f50675b) {
                    for (e5 e5Var : c5Var.f50675b) {
                        if (e5Var != null) {
                            e5Var.d6(str3);
                        }
                    }
                }
                zq.g.b(f5.class, new zq.o() { // from class: com.tencent.mm.app.c5$$a
                    @Override // zq.o
                    public final boolean a(zq.n nVar) {
                        ((iu2.l) ((f5) nVar)).getClass();
                        String str4 = str3;
                        com.tencent.mm.sdk.platformtools.m2.j("GameChatroomProcListener", "procForegroundDelegate, onProcessForeground(%s)", str4);
                        if (bu2.n.f18077c != null) {
                            return false;
                        }
                        bu2.n.f18077c = str4;
                        return false;
                    }
                });
            }
        });
    }

    @Override // com.tencent.matrix.lifecycle.h
    public void onExitForeground() {
        String str = com.tencent.matrix.lifecycle.owners.f0.f34132a;
        final String str2 = com.tencent.matrix.lifecycle.owners.f0.f34148q;
        ((rd5.t0) rd5.t0.f344539d).B(new Runnable() { // from class: com.tencent.mm.app.d5$$a
            @Override // java.lang.Runnable
            public final void run() {
                c5 c5Var = this.f50698d.f50697a;
                String str3 = str2;
                c5Var.getClass();
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ProcForegroundDelegate", "onProcessBackground", null);
                c5Var.f50674a = false;
                synchronized (c5Var.f50675b) {
                    for (e5 e5Var : c5Var.f50675b) {
                        if (e5Var != null) {
                            e5Var.S0(str3);
                        }
                    }
                }
                Iterator it = ((zq.e) ((zq.c) zq.g.f(f5.class)).all()).iterator();
                while (true) {
                    zq.f fVar = (zq.f) it;
                    if (!fVar.hasNext()) {
                        return;
                    }
                    zq.q qVar = (zq.q) fVar.next();
                    if (zq.g.d(zq.g.f446839c, qVar)) {
                        ((f5) ((zq.n) qVar.get())).getClass();
                    }
                }
            }
        });
    }
}
