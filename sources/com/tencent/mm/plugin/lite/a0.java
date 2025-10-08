package com.tencent.mm.plugin.lite;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Map;

/* loaded from: classes12.dex */
public class a0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f134911d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Map f134912e;

    public a0(w wVar, String str, Map map) {
        this.f134911d = str;
        this.f134912e = map;
    }

    @Override // java.lang.Runnable
    public void run() {
        Iterator it = ((HashSet) w.f135848p).iterator();
        while (it.hasNext()) {
            ((i40.a0) it.next()).onStoreSetData(this.f134911d, this.f134912e);
        }
    }
}
