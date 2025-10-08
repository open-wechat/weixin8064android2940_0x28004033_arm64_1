package f42;

import android.view.View;
import android.widget.Button;
import com.tencent.mm.plugin.finder.edit.FinderLiveFixRatioPhoneEditPluginLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class l implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveFixRatioPhoneEditPluginLayout f225866d;

    /* renamed from: e */
    public final /* synthetic */ Button f225867e;

    public l(FinderLiveFixRatioPhoneEditPluginLayout finderLiveFixRatioPhoneEditPluginLayout, Button button) {
        this.f225866d = finderLiveFixRatioPhoneEditPluginLayout;
        this.f225867e = button;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = FinderLiveFixRatioPhoneEditPluginLayout.f99536x;
        this.f225866d.getPhotoControlUI().f290274m.performClick();
        this.f225867e.setVisibility(4);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/edit/FinderLiveFixRatioPhoneEditPluginLayout$setLiveEditLayout$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
