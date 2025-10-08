package tm;

import android.view.View;
import com.tencent.mm.chatroom.ui.preference.StillNotifyMessageManagerFollowMemberPreference;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class b implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ StillNotifyMessageManagerFollowMemberPreference f365753d;

    public b(StillNotifyMessageManagerFollowMemberPreference stillNotifyMessageManagerFollowMemberPreference) {
        this.f365753d = stillNotifyMessageManagerFollowMemberPreference;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/preference/StillNotifyMessageManagerFollowMemberPreference$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        di5.a aVar = this.f365753d.R;
        if (aVar != null) {
            aVar.invoke();
        }
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/preference/StillNotifyMessageManagerFollowMemberPreference$onCreateView$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
