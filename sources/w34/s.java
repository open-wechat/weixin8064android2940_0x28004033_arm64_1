package w34;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import java.util.ArrayList;
import tw4.e1;

/* loaded from: classes7.dex */
public class s implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TalkRoomUI f388861d;

    public s(TalkRoomUI talkRoomUI) {
        this.f388861d = talkRoomUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TalkRoomUI talkRoomUI = this.f388861d;
        e1.t(talkRoomUI, talkRoomUI.getString(R.string.joh), talkRoomUI.getString(R.string.jog), new r(this), null);
        ie0.a.h(this, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
