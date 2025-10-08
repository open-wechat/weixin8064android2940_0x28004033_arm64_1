package ng3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.tab.view.ProfileLiveNotifyTextLayout;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class a0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfileLiveNotifyTextLayout f311143d;

    public a0(ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout) {
        this.f311143d = profileLiveNotifyTextLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout = this.f311143d;
        di5.l onClickExpandBtn = profileLiveNotifyTextLayout.getOnClickExpandBtn();
        if (onClickExpandBtn != null) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
            onClickExpandBtn.invoke((TextView) view);
        }
        profileLiveNotifyTextLayout.b(profileLiveNotifyTextLayout.f145454e, profileLiveNotifyTextLayout.f145456g, profileLiveNotifyTextLayout.f145458i);
        ProfileLiveNotifyTextLayout.a(profileLiveNotifyTextLayout, profileLiveNotifyTextLayout.f145457h);
        ProfileLiveNotifyTextLayout.a(profileLiveNotifyTextLayout, profileLiveNotifyTextLayout.f145458i);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
