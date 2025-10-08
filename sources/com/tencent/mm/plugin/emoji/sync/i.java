package com.tencent.mm.plugin.emoji.sync;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;

/* loaded from: classes10.dex */
public class i implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f92256d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ j f92257e;

    public i(j jVar, Context context) {
        this.f92257e = jVar;
        this.f92256d = context;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = w4.i(this.f92256d);
        m2.j("MicroMsg.BKGLoader.BKGLoaderManager", "[cpan] network change type:%d", Integer.valueOf(i16));
        k kVar = this.f92257e.f92258a;
        if (kVar.f92269k == i16) {
            return;
        }
        if (kVar.f92259a || w4.y(a3.f181960a)) {
            k kVar2 = this.f92257e.f92258a;
            if (!kVar2.f92261c) {
                kVar2.f();
            }
        } else {
            k kVar3 = this.f92257e.f92258a;
            synchronized (kVar3) {
                kVar3.f92260b = false;
                kVar3.f92261c = false;
                kVar3.f92259a = false;
                kVar3.c();
                l lVar = kVar3.f92262d;
                if (lVar != null) {
                    lVar.a();
                }
            }
        }
        this.f92257e.f92258a.f92269k = i16;
    }
}
