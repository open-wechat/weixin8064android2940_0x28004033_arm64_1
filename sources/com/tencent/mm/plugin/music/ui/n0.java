package com.tencent.mm.plugin.music.ui;

import java.util.ArrayList;

/* loaded from: classes9.dex */
public class n0 implements Runnable {

    /* renamed from: d */
    public final int f141952d;

    /* renamed from: e */
    public final /* synthetic */ MusicMainUI f141953e;

    public n0(MusicMainUI musicMainUI, int i16) {
        this.f141953e = musicMainUI;
        this.f141952d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ca3.z zVar = (ca3.z) ((ca3.i) ka3.b.c(ca3.i.class));
        ArrayList arrayList = (ArrayList) zVar.f21339e;
        if (arrayList.size() != 0) {
            int size = (this.f141952d - 100000) % arrayList.size();
            if (size < 0) {
                size += arrayList.size();
            }
            if (size != zVar.f21338d) {
                zVar.f21338d = size;
                ((ca3.t) zVar.B()).n(null);
            }
        }
        ia3.a aVarZ = ((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).z();
        if (aVarZ == null) {
            return;
        }
        boolean zY0 = aVarZ.y0();
        MusicMainUI musicMainUI = this.f141953e;
        if (zY0) {
            musicMainUI.M6(aVarZ);
        }
        if (((ca3.z) ((ca3.i) ka3.b.c(ca3.i.class))).y()) {
            musicMainUI.f141889i.setCanSlide(true);
        }
        int i16 = MusicMainUI.f141884J;
        musicMainUI.O6(aVarZ);
    }
}
