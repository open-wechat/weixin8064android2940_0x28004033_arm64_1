package a94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppTransparentUI;
import tw4.e1;

/* loaded from: classes12.dex */
public class d implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TingPostLiteAppTransparentUI f1800d;

    public d(TingPostLiteAppTransparentUI tingPostLiteAppTransparentUI) {
        this.f1800d = tingPostLiteAppTransparentUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1.m(this.f1800d, R.string.mf2, 0, new c(this));
    }
}
