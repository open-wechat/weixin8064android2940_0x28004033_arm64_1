package lk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuView;
import java.util.ArrayList;
import tw4.h4;

/* loaded from: classes6.dex */
public class n implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameMenuView f298603d;

    public n(GameMenuView gameMenuView) {
        this.f298603d = gameMenuView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/game/menu/GameMenuView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        GameMenuView gameMenuView = this.f298603d;
        if (gameMenuView.f174740m != null) {
            gameMenuView.f174740m.a((h4) view.getTag());
        }
        d dVar = gameMenuView.f174741n;
        if (dVar != null) {
            ((k) dVar).f298590a.b();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/game/menu/GameMenuView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
