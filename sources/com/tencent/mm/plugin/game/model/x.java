package com.tencent.mm.plugin.game.model;

import java.util.Iterator;
import java.util.Set;

/* loaded from: classes9.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f132071d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f132072e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f132073f;

    public x(b0 b0Var, int i16, String str, boolean z16) {
        this.f132071d = i16;
        this.f132072e = str;
        this.f132073f = z16;
    }

    @Override // java.lang.Runnable
    public void run() {
        Set set = b0.f131795b;
        synchronized (set) {
            Iterator it = set.iterator();
            while (it.hasNext()) {
                ((z) it.next()).a(this.f132071d, this.f132072e, this.f132073f);
            }
        }
    }
}
