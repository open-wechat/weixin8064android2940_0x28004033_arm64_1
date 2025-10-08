package com.tencent.mm.ui;

/* loaded from: classes12.dex */
public class ja implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ka f195832d;

    public ja(ka kaVar) {
        this.f195832d = kaVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ka kaVar = this.f195832d;
        kaVar.f195866d.onMenuItemClick(new tw4.h4(kaVar.f195867e.f199261t, 0, 0));
    }
}
