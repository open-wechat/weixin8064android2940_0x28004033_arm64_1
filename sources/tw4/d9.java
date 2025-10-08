package tw4;

import android.view.View;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class d9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TalkRoomPopupNav f367603d;

    public d9(TalkRoomPopupNav talkRoomPopupNav) {
        this.f367603d = talkRoomPopupNav;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/TalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        i9 i9Var = this.f367603d.f186091d;
        if (i9Var != null) {
            i9Var.b();
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/TalkRoomPopupNav$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
