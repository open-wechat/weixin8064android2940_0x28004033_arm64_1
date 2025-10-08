package tw4;

import android.view.View;
import com.tencent.mm.ui.base.TalkRoomPopupNav;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class e9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f367617d;

    /* renamed from: e */
    public final /* synthetic */ TalkRoomPopupNav f367618e;

    public e9(TalkRoomPopupNav talkRoomPopupNav, String str) {
        this.f367618e = talkRoomPopupNav;
        this.f367617d = str;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/base/TalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        TalkRoomPopupNav talkRoomPopupNav = this.f367618e;
        talkRoomPopupNav.k(300L);
        i9 i9Var = talkRoomPopupNav.f186091d;
        if (i9Var != null) {
            i9Var.a(this.f367617d);
        }
        ie0.a.h(this, "com/tencent/mm/ui/base/TalkRoomPopupNav$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
