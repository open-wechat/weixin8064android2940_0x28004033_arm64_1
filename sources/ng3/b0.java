package ng3;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.plugin.profile.ui.tab.view.ProfileLiveNotifyTextLayout;
import java.util.ArrayList;

/* loaded from: classes13.dex */
public final class b0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ProfileLiveNotifyTextLayout f311149d;

    public b0(ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout) {
        this.f311149d = profileLiveNotifyTextLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ProfileLiveNotifyTextLayout profileLiveNotifyTextLayout = this.f311149d;
        di5.l onClickCollapseBtn = profileLiveNotifyTextLayout.getOnClickCollapseBtn();
        if (onClickCollapseBtn != null) {
            kotlin.jvm.internal.o.e(view, "null cannot be cast to non-null type android.widget.TextView");
            onClickCollapseBtn.invoke((TextView) view);
        }
        profileLiveNotifyTextLayout.b(profileLiveNotifyTextLayout.f145453d, profileLiveNotifyTextLayout.f145455f, profileLiveNotifyTextLayout.f145457h);
        ProfileLiveNotifyTextLayout.a(profileLiveNotifyTextLayout, profileLiveNotifyTextLayout.f145457h);
        ProfileLiveNotifyTextLayout.a(profileLiveNotifyTextLayout, profileLiveNotifyTextLayout.f145458i);
        ie0.a.h(this, "com/tencent/mm/plugin/profile/ui/tab/view/ProfileLiveNotifyTextLayout$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
