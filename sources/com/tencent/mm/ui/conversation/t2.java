package com.tencent.mm.ui.conversation;

import android.app.Activity;
import android.content.Intent;
import android.widget.AdapterView;
import android.widget.ListView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public class t2 implements AdapterView.OnItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final r3 f195218d;

    /* renamed from: e, reason: collision with root package name */
    public final ListView f195219e;

    /* renamed from: f, reason: collision with root package name */
    public final Activity f195220f;

    public t2(r3 r3Var, ListView listView, Activity activity) {
        this.f195218d = r3Var;
        this.f195219e = listView;
        this.f195220f = activity;
    }

    public final void a(Intent intent) {
        System.currentTimeMillis();
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.BizTimeReport", "markStartOpen", null);
        if (((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).ma()) {
            ((av.a2) ((yt.h3) bv4.n0.c(yt.h3.class))).ga(this.f195220f, intent);
            return;
        }
        Activity activity = this.f195220f;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(activity, arrayList.toArray(), "com/tencent/mm/ui/conversation/ConversationClickListener", "gotoBizTimeLine", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activity.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activity, "com/tencent/mm/ui/conversation/ConversationClickListener", "gotoBizTimeLine", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:167:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:176:0x07b8  */
    /* JADX WARN: Removed duplicated region for block: B:206:0x09fb  */
    /* JADX WARN: Removed duplicated region for block: B:246:? A[RETURN, SYNTHETIC] */
    @Override // android.widget.AdapterView.OnItemClickListener
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onItemClick(android.widget.AdapterView r37, android.view.View r38, int r39, long r40) {
        /*
            Method dump skipped, instructions count: 2828
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.conversation.t2.onItemClick(android.widget.AdapterView, android.view.View, int, long):void");
    }
}
