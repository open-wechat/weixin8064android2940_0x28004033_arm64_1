package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import java.util.List;

/* loaded from: classes9.dex */
public class v implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f132878d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ List f132879e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f132880f;

    public v(w wVar, int i16, List list) {
        this.f132880f = wVar;
        this.f132878d = i16;
        this.f132879e = list;
    }

    @Override // java.lang.Runnable
    public void run() {
        w wVar = this.f132880f;
        int i16 = this.f132878d;
        if (i16 > 0) {
            View viewFindViewById = wVar.f132883a.getRootView().findViewById(R.id.glj);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            View viewFindViewById2 = wVar.f132883a.getRootView().findViewById(R.id.glj);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/mm/plugin/game/ui/chat_tab/GameHotMsgView$3$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        List list = this.f132879e;
        if (list.size() <= 15) {
            z zVar = wVar.f132883a.f132687b2;
            zVar.f132905d = i16;
            LinkedList linkedList = (LinkedList) zVar.f132906e;
            linkedList.clear();
            if (!x8.L0(list)) {
                linkedList.addAll(list);
            }
            zVar.notifyDataSetChanged();
            return;
        }
        z zVar2 = wVar.f132883a.f132687b2;
        List listSubList = list.subList(0, 15);
        zVar2.f132905d = i16;
        LinkedList linkedList2 = (LinkedList) zVar2.f132906e;
        linkedList2.clear();
        if (!x8.L0(listSubList)) {
            linkedList2.addAll(listSubList);
        }
        zVar2.notifyDataSetChanged();
    }
}
