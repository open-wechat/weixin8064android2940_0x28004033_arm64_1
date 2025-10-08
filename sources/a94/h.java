package a94;

import com.tencent.mm.R;
import com.tencent.mm.plugin.ting.ui.TingPostLiteAppUI;
import tw4.e1;

/* loaded from: classes12.dex */
public class h implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ TingPostLiteAppUI f1803d;

    public h(TingPostLiteAppUI tingPostLiteAppUI) {
        this.f1803d = tingPostLiteAppUI;
    }

    @Override // java.lang.Runnable
    public void run() {
        e1.m(this.f1803d, R.string.mf2, 0, new g(this));
    }
}
