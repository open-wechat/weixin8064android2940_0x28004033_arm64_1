package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class s4 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f181421d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MiniQBReaderUI f181422e;

    public s4(MiniQBReaderUI miniQBReaderUI, int i16) {
        this.f181422e = miniQBReaderUI;
        this.f181421d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = MiniQBReaderUI.Q;
        this.f181422e.P6(this.f181421d);
    }
}
