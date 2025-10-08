package com.tencent.mm.plugin.finder.live.widget;

import android.content.ClipboardManager;
import android.content.Context;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class iw implements View.OnLongClickListener {

    /* renamed from: d */
    public final /* synthetic */ jw f112119d;

    /* renamed from: e */
    public final /* synthetic */ Context f112120e;

    public iw(jw jwVar, Context context) {
        this.f112119d = jwVar;
        this.f112120e = context;
    }

    @Override // android.view.View.OnLongClickListener
    public final boolean onLongClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/widget/FinderLiveStatisticsWidget$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z", this, array);
        StringBuilder sb6 = new StringBuilder();
        jw jwVar = this.f112119d;
        sb6.append((Object) jwVar.f112235a.getText());
        sb6.append("cdnUrl:");
        sb6.append(jwVar.f112237c);
        sb6.append('\n');
        String string = sb6.toString();
        Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("clipboard");
        kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
        ((ClipboardManager) systemService).setText(string);
        co.a.makeText(this.f112120e, "copy done", 0).show();
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/widget/FinderLiveStatisticsWidget$1", "android/view/View$OnLongClickListener", "onLongClick", "(Landroid/view/View;)Z");
        return true;
    }
}
