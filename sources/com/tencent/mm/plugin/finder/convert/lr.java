package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;

/* loaded from: classes6.dex */
public final class lr implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ mr f98295d;

    public lr(mr mrVar) {
        this.f98295d = mrVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/convert/FinderProfileEmojiAllPackConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        j45.t.e(intent, true);
        intent.setClassName(view.getContext(), "com.tencent.mm.plugin.emoji.ui.EmojiDesignerPackInfoUI");
        mr mrVar = this.f98295d;
        intent.putExtra("uin", mrVar.f98353e);
        intent.putExtra(TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, mrVar.f98355g);
        intent.putExtra("needStaticsInfo", mrVar.f98354f);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        linkedHashMap.put("sdkRequestID", mrVar.f98356h);
        linkedHashMap.put("emoticonEnterScene", 57);
        intent.putExtra("key_biz_passthrough_info", new lf0.g(linkedHashMap).toString());
        Context context = view.getContext();
        ArrayList arrayList2 = new ArrayList();
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/finder/convert/FinderProfileEmojiAllPackConvert$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList2.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/finder/convert/FinderProfileEmojiAllPackConvert$onBindViewHolder$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        ie0.a.h(this, "com/tencent/mm/plugin/finder/convert/FinderProfileEmojiAllPackConvert$onBindViewHolder$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
