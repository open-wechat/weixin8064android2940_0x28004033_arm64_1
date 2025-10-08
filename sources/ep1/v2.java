package ep1;

import android.view.animation.Animation;
import com.tencent.mm.plugin.collect.ui.WalletCollectQrCodeUI;
import java.util.LinkedList;

/* loaded from: classes10.dex */
public class v2 implements Animation.AnimationListener {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b0 f222874a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ int f222875b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ x2 f222876c;

    public v2(x2 x2Var, b0 b0Var, int i16) {
        this.f222876c = x2Var;
        this.f222874a = b0Var;
        this.f222875b = i16;
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationEnd(Animation animation) throws Throwable {
        x2 x2Var = this.f222876c;
        x2Var.f222904e.f222680a0.setVisibility(8);
        b0 b0Var = this.f222874a;
        String str = b0Var.f222754e;
        int i16 = 0;
        while (true) {
            if (i16 >= ((LinkedList) x2Var.f222903d.f222671w).size()) {
                break;
            }
            if (((b0) ((LinkedList) x2Var.f222903d.f222671w).get(i16)).f222754e.equals(b0Var.f222754e)) {
                ((b0) ((LinkedList) x2Var.f222903d.f222671w).get(i16)).f222675s = true;
                String str2 = b0Var.f222754e;
                break;
            }
            i16++;
        }
        WalletCollectQrCodeUI walletCollectQrCodeUI = x2Var.f222906g;
        int i17 = this.f222875b;
        walletCollectQrCodeUI.q7(i17);
        x2Var.f222900a = false;
        x2Var.a(i17);
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationRepeat(Animation animation) {
    }

    @Override // android.view.animation.Animation.AnimationListener
    public void onAnimationStart(Animation animation) {
    }
}
