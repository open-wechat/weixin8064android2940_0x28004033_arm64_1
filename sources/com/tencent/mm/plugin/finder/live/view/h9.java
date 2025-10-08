package com.tencent.mm.plugin.finder.live.view;

import android.view.View;
import com.tencent.mm.ipcinvoker.type.IPCString;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class h9 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f109994d;

    public h9(String str) {
        this.f109994d = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordPlayWidget$createWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.ipcinvoker.d0.e(com.tencent.mm.sdk.platformtools.a3.f181961b, new IPCString(this.f109994d), d9.class, g9.f109972d, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/view/FinderLiveProductRecordPlayWidget$createWidget$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
