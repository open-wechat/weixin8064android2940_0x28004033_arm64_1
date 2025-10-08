package rm1;

import android.view.View;
import com.tencent.mm.plugin.card.ui.v2.CardHomePageNewUI;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public final class b extends com.tencent.mm.pluginsdk.ui.span.x0 {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(CardHomePageNewUI cardHomePageNewUI, int i16, int i17, com.tencent.mm.pluginsdk.ui.span.y listener) {
        super(i16, i17);
        kotlin.jvm.internal.o.g(listener, "listener");
        this.mClickListener = listener;
    }

    @Override // com.tencent.mm.pluginsdk.ui.span.x0, android.text.style.ClickableSpan
    public void onClick(View widget) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(widget);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(widget, "widget");
        com.tencent.mm.pluginsdk.ui.span.y yVar = this.mClickListener;
        if (yVar != null) {
            yVar.a(widget, null);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/card/ui/v2/CardHomePageNewUI$CardSpan", "com/tencent/mm/pluginsdk/ui/span/PressableClickSpan", "onClick", "(Landroid/view/View;)V");
    }
}
