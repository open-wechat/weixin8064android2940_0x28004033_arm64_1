package bh3;

import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.List;

/* loaded from: classes6.dex */
public class e0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f0 f15973d;

    public e0(f0 f0Var) {
        this.f15973d = f0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        f0 f0Var = this.f15973d;
        ComposeUI composeUI = f0Var.f15986e.f16021a;
        List list = ComposeUI.f145617p1;
        composeUI.M6();
        f0Var.f15985d.requestFocus();
        f0Var.f15986e.f16021a.showVKB();
    }
}
