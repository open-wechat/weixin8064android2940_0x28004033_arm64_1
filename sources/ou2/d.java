package ou2;

import android.view.View;
import com.tencent.mm.plugin.game.chatroom.view.flow.FlowView;
import java.util.ArrayList;

/* loaded from: classes4.dex */
public class d implements View.OnLongClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlowView f322512d;

    public d(FlowView flowView, int i16) {
        this.f322512d = flowView;
    }

    @Override // android.view.View.OnLongClickListener
    public boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/view/flow/FlowView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        int i16 = FlowView.f130705r;
        this.f322512d.getClass();
        ie0.a.i(false, this, "com/tencent/mm/plugin/game/chatroom/view/flow/FlowView$2", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return false;
    }
}
