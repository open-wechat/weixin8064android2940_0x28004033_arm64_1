package lk4;

import android.view.View;
import com.tencent.mm.plugin.webview.ui.tools.game.menu.GameMenuImageButton;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ c f298584d;

    public b(GameMenuImageButton gameMenuImageButton, c cVar) {
        this.f298584d = cVar;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/ui/tools/game/menu/GameMenuImageButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        c cVar = this.f298584d;
        if (cVar != null) {
            cVar.a();
        }
        ie0.a.h(this, "com/tencent/mm/plugin/webview/ui/tools/game/menu/GameMenuImageButton$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
