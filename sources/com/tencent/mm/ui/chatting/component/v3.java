package com.tencent.mm.ui.chatting.component;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes7.dex */
public class v3 implements ym.j, ym.l {

    /* renamed from: d, reason: collision with root package name */
    public final HashSet f188230d = new HashSet();

    @Override // ym.l
    public void C() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.C();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingEnterAnimEnd]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ym.l
    public void G() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.G();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingExitAnimEnd]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ym.l
    public void H() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.H();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingExitAnimStart]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ym.l
    public void a() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.a();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingInit]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    public void b(ym.l lVar) {
        this.f188230d.add(lVar);
    }

    public void c(ym.l lVar) {
        this.f188230d.remove(lVar);
    }

    @Override // ym.l
    public void w() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.w();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingResume]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ym.l
    public void x() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.x();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingPause]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }

    @Override // ym.l
    public void y() {
        long jCurrentTimeMillis = System.currentTimeMillis();
        Iterator it = new HashSet(this.f188230d).iterator();
        while (it.hasNext()) {
            ym.l lVar = (ym.l) it.next();
            System.currentTimeMillis();
            lVar.y();
            System.currentTimeMillis();
            com.tencent.mm.sdk.platformtools.m2.g();
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingLifecycleObserver", "[onChattingEnterAnimStart]cost:%sms", Long.valueOf(System.currentTimeMillis() - jCurrentTimeMillis));
    }
}
