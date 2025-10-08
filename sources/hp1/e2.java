package hp1;

import com.tencent.mm.plugin.collect.ui.CollectMainUI;

/* loaded from: classes10.dex */
public class e2 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ CollectMainUI f263912d;

    public e2(CollectMainUI collectMainUI) {
        this.f263912d = collectMainUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        int[] iArr = new int[2];
        this.f263912d.f90999z.getLocationInWindow(iArr);
        CollectMainUI.Y1 = iArr[1];
    }
}
