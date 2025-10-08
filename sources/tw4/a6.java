package tw4;

import com.tencent.mm.ui.base.MMSlideDelView;

/* loaded from: classes7.dex */
public class a6 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ MMSlideDelView f367569d;

    public a6(MMSlideDelView mMSlideDelView) {
        this.f367569d = mMSlideDelView;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f367569d.setPressed(true);
    }
}
