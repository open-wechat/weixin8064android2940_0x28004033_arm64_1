package xm2;

import android.content.Context;
import android.view.View;
import com.tencent.mm.plugin.finder.video.FinderRecordPluginLayout;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class d5 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ FinderRecordPluginLayout f424863d;

    public d5(FinderRecordPluginLayout finderRecordPluginLayout) {
        this.f424863d = finderRecordPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/video/FinderRecordPluginLayout$updateRecordTipByAudioPermission$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderRecordPluginLayout finderRecordPluginLayout = this.f424863d;
        finderRecordPluginLayout.H = true;
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        Context context = finderRecordPluginLayout.getContext();
        ((g70.f) jVar).getClass();
        pp4.u.g(context);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/video/FinderRecordPluginLayout$updateRecordTipByAudioPermission$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
