package ou2;

import android.view.View;
import com.tencent.mm.plugin.game.chatroom.view.flow.FlowView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class c implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FlowView f322511d;

    public c(FlowView flowView, int i16) {
        this.f322511d = flowView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/flow/FlowView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FlowView.f130705r;
        this.f322511d.getClass();
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/view/flow/FlowView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
