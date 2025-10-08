package com.tencent.mm.plugin.lite;

import java.util.HashSet;
import java.util.Iterator;

/* loaded from: classes12.dex */
public class z implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f135910d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f135911e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f135912f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f135913g;

    public z(w wVar, String str, int i16, String str2, Object obj) {
        this.f135910d = str;
        this.f135911e = i16;
        this.f135912f = str2;
        this.f135913g = obj;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = ((HashSet) w.f135848p).iterator();
        while (it.hasNext()) {
            ((i40.a0) it.next()).onStoreSendResult(this.f135910d, this.f135911e, this.f135912f, this.f135913g);
        }
    }
}
