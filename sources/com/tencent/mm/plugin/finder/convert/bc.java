package com.tencent.mm.plugin.finder.convert;

import android.view.View;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes2.dex */
public final class bc implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f97439d;

    public bc(BaseFinderFeed baseFinderFeed) {
        this.f97439d = baseFinderFeed;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException, IllegalAccessException, IllegalArgumentException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshPostProgress$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        dl2.t.f214868a.d(this.f97439d, true);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderFeedFullConvert$refreshPostProgress$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
