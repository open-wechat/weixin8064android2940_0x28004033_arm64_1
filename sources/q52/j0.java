package q52;

import android.view.View;
import com.tencent.mm.autogen.events.StartAppBrandUIFromOuterEvent;
import com.tencent.mm.plugin.finder.view.FinderPostAnnounceItemsView;
import dl.jx;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class j0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderPostAnnounceItemsView f333225d;

    public j0(FinderPostAnnounceItemsView finderPostAnnounceItemsView) {
        this.f333225d = finderPostAnnounceItemsView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$2$3$content0$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        StartAppBrandUIFromOuterEvent startAppBrandUIFromOuterEvent = new StartAppBrandUIFromOuterEvent();
        jx jxVar = startAppBrandUIFromOuterEvent.f52195g;
        jxVar.f213336a = "gh_4ee148a6ecaa@app";
        jxVar.f213343h = "wxdfda2588e999a42d";
        jxVar.f213337b = "pages/auth-condition/index.html?type=person&isDirectly=true&personAuthtype=12";
        jxVar.f213339d = 1201;
        jxVar.f213341f = this.f333225d.getContext();
        startAppBrandUIFromOuterEvent.e();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/helper/FinderOriginSheetHelper$initNoticeView$2$2$3$content0$1$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
