package com.tencent.mm.ui.chatting.component.appbrand;

import qw4.z;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ d f187001d;

    public c(d dVar) {
        this.f187001d = dVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        d dVar = this.f187001d;
        f fVar = dVar.f187002e;
        fVar.f187017t.f340776e = fVar.f187020d.v();
        f fVar2 = dVar.f187002e;
        z zVar = fVar2.f187017t;
        zVar.f340780i = false;
        int i16 = fVar2.f187005e;
        zVar.f340779h = i16;
        zVar.f340778g = fVar2.f187008h;
        zVar.f340775d = fVar2.f187007g;
        if (i16 == 2 || i16 == 3) {
            if (fVar2.f187014q) {
                zVar.e(1);
                return;
            } else {
                zVar.e(2);
                return;
            }
        }
        zVar.f340777f = fVar2.b();
        f fVar3 = dVar.f187002e;
        if (fVar3.f187014q) {
            fVar3.f187017t.e(5);
        } else {
            fVar3.f187017t.e(6);
        }
    }
}
