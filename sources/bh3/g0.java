package bh3;

import com.tencent.mm.plugin.qqmail.ui.ComposeUI;
import java.util.List;

/* loaded from: classes6.dex */
public class g0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h0 f15992d;

    public g0(h0 h0Var) {
        this.f15992d = h0Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        h0 h0Var = this.f15992d;
        ComposeUI composeUI = h0Var.f16012e.f16021a;
        List list = ComposeUI.f145617p1;
        composeUI.M6();
        h0Var.f16011d.requestFocus();
        h0Var.f16012e.f16021a.showVKB();
    }
}
