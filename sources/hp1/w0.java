package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class w0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f264116d;

    public w0(CollectMainUI collectMainUI) {
        this.f264116d = collectMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = CollectMainUI.Y1;
        CollectMainUI collectMainUI = this.f264116d;
        collectMainUI.e7();
        collectMainUI.Z.a();
        collectMainUI.h7();
    }
}
