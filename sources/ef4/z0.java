package ef4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.wallet.wecoin.ui.WeCoinEncashView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class z0 implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WeCoinEncashView f221129d;

    public z0(WeCoinEncashView weCoinEncashView) {
        this.f221129d = weCoinEncashView;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$initKeyBoardView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        this.f221129d.handleKeyboardTouchEvent(motionEvent);
        ie0.a.i(false, this, "com/tencent/mm/plugin/wallet/wecoin/ui/WeCoinEncashView$initKeyBoardView$3", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return false;
    }
}
