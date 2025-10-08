package com.tencent.mm.plugin.appbrand.jsapi.media;

import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes8.dex */
public abstract class a8 implements r1 {

    /* renamed from: d */
    public volatile boolean f76876d;

    /* renamed from: e */
    public final Object f76877e = new Object();

    /* renamed from: f */
    public Set f76878f;

    public abstract boolean a();

    public final z7 b(boolean z16, p1 p1Var, boolean z17) {
        z7 z7Var;
        synchronized (this.f76877e) {
            z7Var = new z7(p1Var != null ? p1Var.hashCode() : 0, z16, p1Var);
            if (z17) {
                Set hashSet = this.f76878f;
                if (hashSet == null) {
                    hashSet = new HashSet();
                    this.f76878f = hashSet;
                }
                hashSet.add(z7Var);
            }
        }
        return z7Var;
    }

    public abstract String c();

    public final void d() {
        Set setEmptySet;
        com.tencent.mm.sdk.platformtools.m2.j(c(), "onAudioFocusPause", null);
        this.f76876d = false;
        synchronized (this.f76877e) {
            Set set = this.f76878f;
            setEmptySet = set == null ? Collections.emptySet() : new HashSet(set);
        }
        kotlin.jvm.internal.o.d(setEmptySet);
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            p1 p1Var = ((z7) it.next()).f77325c;
            if (p1Var != null) {
                p1Var.onPause();
            }
        }
    }

    public final void e() {
        Set setEmptySet;
        com.tencent.mm.sdk.platformtools.m2.j(c(), "onAudioFocusResume", null);
        this.f76876d = true;
        synchronized (this.f76877e) {
            Set set = this.f76878f;
            setEmptySet = set == null ? Collections.emptySet() : new HashSet(set);
        }
        kotlin.jvm.internal.o.d(setEmptySet);
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            p1 p1Var = ((z7) it.next()).f77325c;
            if (p1Var != null) {
                p1Var.onResume();
            }
        }
    }

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.r1
    public final q1 e7(p1 p1Var) {
        if (this.f76876d) {
            return b(true, p1Var, true);
        }
        if (!g()) {
            return b(false, p1Var, false);
        }
        this.f76876d = true;
        return b(true, p1Var, true);
    }

    public final void f() {
        Set setEmptySet;
        com.tencent.mm.sdk.platformtools.m2.j(c(), "onAudioFocusStop", null);
        this.f76876d = false;
        synchronized (this.f76877e) {
            Set set = this.f76878f;
            setEmptySet = set == null ? Collections.emptySet() : new HashSet(set);
        }
        kotlin.jvm.internal.o.d(setEmptySet);
        Iterator it = setEmptySet.iterator();
        while (it.hasNext()) {
            p1 p1Var = ((z7) it.next()).f77325c;
            if (p1Var != null) {
                p1Var.onStop();
            }
        }
    }

    public abstract boolean g();

    @Override // com.tencent.mm.plugin.appbrand.jsapi.media.r1
    public final boolean v1(q1 session) {
        boolean z16;
        kotlin.jvm.internal.o.g(session, "session");
        if (!(session instanceof z7)) {
            com.tencent.mm.sdk.platformtools.m2.e(c(), "abandonFocus, unknown session", null);
            return false;
        }
        z7 z7Var = (z7) session;
        synchronized (this.f76877e) {
            Set set = this.f76878f;
            if (set != null) {
                ((HashSet) set).remove(z7Var);
            }
            Set set2 = this.f76878f;
            if (set2 == null || ((HashSet) set2).isEmpty()) {
                this.f76878f = null;
                z16 = true;
            } else {
                z16 = false;
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j(c(), "abandonFocusForSession, need do real abandonFocus: " + z16, null);
        if (!z16) {
            return true;
        }
        if (!a()) {
            return false;
        }
        this.f76876d = false;
        synchronized (this.f76877e) {
            Set set3 = this.f76878f;
            if (set3 != null) {
                ((HashSet) set3).clear();
            }
            this.f76878f = null;
        }
        return true;
    }
}
