package w34;

import android.view.View;
import com.tencent.mm.plugin.talkroom.ui.TalkRoomUI;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class z implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TalkRoomUI f388866d;

    public z(TalkRoomUI talkRoomUI) {
        this.f388866d = talkRoomUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f388866d.onBackPressed();
        ie0.a.h(this, "com/tencent/mm/plugin/talkroom/ui/TalkRoomUI$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
