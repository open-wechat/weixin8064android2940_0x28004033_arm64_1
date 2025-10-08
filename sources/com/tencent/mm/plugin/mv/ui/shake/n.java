package com.tencent.mm.plugin.mv.ui.shake;

/* loaded from: classes9.dex */
public class n implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public int f142139d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MusicMainUINew f142140e;

    public n(MusicMainUINew musicMainUINew) {
        this.f142140e = musicMainUINew;
        this.f142139d = musicMainUINew.f142089h.intValue();
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = this.f142139d + 100;
        this.f142139d = i16;
        MusicMainUINew musicMainUINew = this.f142140e;
        if (i16 >= musicMainUINew.f142103y) {
            de5.c cVar = musicMainUINew.B;
            if (cVar != null) {
                cVar.cancel(true);
                return;
            }
            return;
        }
        a0 a0Var = musicMainUINew.f142088g;
        if (a0Var != null) {
            ah0.v.V(new x(a0Var, i16));
        }
    }
}
