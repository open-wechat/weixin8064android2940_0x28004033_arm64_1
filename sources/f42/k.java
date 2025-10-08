package f42;

import android.view.View;
import com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFixRatioPhoneEditPluginLayout f225865d;

    public k(FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout) {
        this.f225865d = finderLiveFixRatioPhoneEditPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveFixRatioPhoneEditPluginLayout.f99536x;
        FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout = this.f225865d;
        finderLiveFixRatioPhoneEditPluginLayout.getEditPhotoWrapper().b();
        finderLiveFixRatioPhoneEditPluginLayout.getEditPhotoWrapper().c(new j(finderLiveFixRatioPhoneEditPluginLayout));
        ie0.a.h(this, "com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$4", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
