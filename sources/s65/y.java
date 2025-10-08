package s65;

import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonBoardExpandStruct;
import com.tencent.mm.view.EmojiPanelSlideIndicatorView;
import java.util.ArrayList;

/* loaded from: classes10.dex */
public final class y implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ EmojiPanelSlideIndicatorView f352715d;

    public y(EmojiPanelSlideIndicatorView emojiPanelSlideIndicatorView) {
        this.f352715d = emojiPanelSlideIndicatorView;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/view/EmojiPanelSlideIndicatorView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        f0 controller = this.f352715d.getController();
        if (controller != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiPanelDragIndicator", "onClicked", null);
            com.tencent.mm.pluginsdk.ui.m1 m1Var = controller.f352417e;
            if (m1Var != null) {
                m1Var.d();
            }
            EmoticonBoardExpandStruct emoticonBoardExpandStruct = new EmoticonBoardExpandStruct();
            emoticonBoardExpandStruct.f53260d = System.currentTimeMillis();
            if (controller.f352431s == 0) {
                controller.e(controller.f352428p, 500);
                emoticonBoardExpandStruct.f53261e = 1L;
            } else {
                controller.e(0, 500);
                emoticonBoardExpandStruct.f53261e = 2L;
            }
            emoticonBoardExpandStruct.f53262f = (controller.f352432t != null ? r1.f271883a : 0) + 1;
            emoticonBoardExpandStruct.k();
            com.tencent.mm.pluginsdk.ui.m1 m1Var2 = controller.f352417e;
            if (m1Var2 != null) {
                m1Var2.f(controller.f352431s == controller.f352428p);
            }
        }
        ie0.a.h(this, "com/tencent/mm/view/EmojiPanelSlideIndicatorView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
