package com.tencent.mm.ui;

import com.tencent.mm.accessibility.core.area.ExpandTouchDelegate;

/* loaded from: classes6.dex */
public class g implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ j f195516d;

    public g(j jVar) {
        this.f195516d = jVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        j jVar = this.f195516d;
        int width = jVar.f195783a.getWidth();
        int i16 = jVar.f195802t;
        if (width < i16) {
            int i17 = i16 - width;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ActionBarCustomArea", "expand back touch right:%s", Integer.valueOf(i17));
            ExpandTouchDelegate.INSTANCE.expand(jVar.f195783a, 0, 0, i17, 0);
        }
    }
}
