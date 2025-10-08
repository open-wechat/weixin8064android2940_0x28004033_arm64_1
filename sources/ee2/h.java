package ee2;

import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.ev;

/* loaded from: classes3.dex */
public final class h implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f220624d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ r2 f220625e;

    public h(View view, r2 r2Var) {
        this.f220624d = view;
        this.f220625e = r2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        int[] iArr = new int[2];
        this.f220624d.getLocationOnScreen(iArr);
        r2 r2Var = this.f220625e;
        ev evVar = r2Var.F;
        if (evVar != null) {
            evVar.s1(iArr[1]);
        }
        ev evVar2 = r2Var.G;
        if (evVar2 != null) {
            evVar2.s1(iArr[1]);
        }
    }
}
