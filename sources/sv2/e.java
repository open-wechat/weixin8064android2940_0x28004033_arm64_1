package sv2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.game.media.background.GameFakeVideoUI;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public class e implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameFakeVideoUI f359357d;

    public e(GameFakeVideoUI gameFakeVideoUI) {
        this.f359357d = gameFakeVideoUI;
    }

    @Override // android.view.View.OnTouchListener
    public boolean onTouch(View view, MotionEvent motionEvent) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/media/background/GameFakeVideoUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        GameFakeVideoUI gameFakeVideoUI = this.f359357d;
        gameFakeVideoUI.f131678n.d(gameFakeVideoUI.f131672e, gameFakeVideoUI.f131674g, false, new h(gameFakeVideoUI), null);
        ie0.a.i(true, this, "com/tencent/mm/plugin/game/media/background/GameFakeVideoUI$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
