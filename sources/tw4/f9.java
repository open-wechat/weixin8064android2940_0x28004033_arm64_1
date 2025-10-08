package tw4;

import android.view.View;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class f9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TalkRoomPopupNav f367623d;

    public f9(TalkRoomPopupNav talkRoomPopupNav) {
        this.f367623d = talkRoomPopupNav;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/TalkRoomPopupNav$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        this.f367623d.k(300L);
        ie0.a.h(this, "com/tencent/mm/ui/base/TalkRoomPopupNav$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
