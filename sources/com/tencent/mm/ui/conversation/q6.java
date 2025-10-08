package com.tencent.mm.ui.conversation;

/* loaded from: classes7.dex */
public class q6 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ MainUI f195145d;

    public q6(MainUI mainUI) {
        this.f195145d = mainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = 0;
        while (true) {
            MainUI mainUI = this.f195145d;
            if (i16 >= mainUI.f194433o.getChildCount()) {
                return;
            }
            b4 b4Var = (b4) mainUI.f194433o.getChildAt(i16).getTag();
            if (b4Var != null && com.tencent.mm.storage.d3.H3(b4Var.f194566n)) {
                mainUI.f194433o.setHighLightChildNew(i16);
                return;
            }
            i16++;
        }
    }
}
