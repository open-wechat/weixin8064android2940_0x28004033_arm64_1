package y45;

import android.graphics.drawable.AnimationDrawable;
import com.tencent.mm.ui.widget.ThreeDotsLoadingView;

/* loaded from: classes8.dex */
public class c3 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ThreeDotsLoadingView f429799d;

    public c3(ThreeDotsLoadingView threeDotsLoadingView) {
        this.f429799d = threeDotsLoadingView;
    }

    @Override // java.lang.Runnable
    public void run() {
        int i16 = ThreeDotsLoadingView.f198049o;
        ThreeDotsLoadingView threeDotsLoadingView = this.f429799d;
        threeDotsLoadingView.getClass();
        threeDotsLoadingView.f198054h.setImageDrawable(threeDotsLoadingView.b(threeDotsLoadingView.f198050d, new float[]{0.4f, 0.3f, 0.5f}));
        threeDotsLoadingView.f198055i.setImageDrawable(threeDotsLoadingView.b(threeDotsLoadingView.f198050d, new float[]{0.5f, 0.4f, 0.3f}));
        threeDotsLoadingView.f198056m.setImageDrawable(threeDotsLoadingView.b(threeDotsLoadingView.f198050d, new float[]{0.3f, 0.5f, 0.4f}));
        ((AnimationDrawable) threeDotsLoadingView.f198054h.getDrawable()).start();
        ((AnimationDrawable) threeDotsLoadingView.f198055i.getDrawable()).start();
        ((AnimationDrawable) threeDotsLoadingView.f198056m.getDrawable()).start();
    }
}
