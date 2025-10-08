package w34;

import android.view.View;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import com.tencent.mm.ui.widget.dialog.h2;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h2 f388852d;

    public h(TalkRoomUI talkRoomUI, h2 h2Var) {
        this.f388852d = h2Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f388852d.dismiss();
        ie0.a.h(this, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$10", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
