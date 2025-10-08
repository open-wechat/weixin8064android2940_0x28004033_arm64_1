package com.tencent.mm.plugin.game.ui.message;

import android.database.Cursor;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;

/* loaded from: classes9.dex */
public class x implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Cursor f133200d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f133201e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ y f133202f;

    public x(y yVar, Cursor cursor, int i16) {
        this.f133202f = yVar;
        this.f133200d = cursor;
        this.f133201e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        y yVar = this.f133202f;
        InteractiveMsgMRecycleView interactiveMsgMRecycleView = yVar.f133207e;
        interactiveMsgMRecycleView.f133053a2 = new f0(interactiveMsgMRecycleView, yVar.f133206d, this.f133200d, this.f133201e);
        yVar.f133207e.setLayoutManager(new LinearLayoutManager(yVar.f133206d));
        InteractiveMsgMRecycleView interactiveMsgMRecycleView2 = yVar.f133207e;
        interactiveMsgMRecycleView2.setAdapter(interactiveMsgMRecycleView2.f133053a2);
        InteractiveMsgMRecycleView interactiveMsgMRecycleView3 = yVar.f133207e;
        f0 f0Var = interactiveMsgMRecycleView3.f133053a2;
        String str = interactiveMsgMRecycleView3.f133057e2;
        int i16 = 0;
        while (true) {
            LinkedList linkedList = (LinkedList) f0Var.f133101e;
            if (i16 >= linkedList.size()) {
                i16 = 0;
                break;
            } else if (str.equals(((com.tencent.mm.plugin.game.model.e1) linkedList.get(i16)).field_gameMsgId)) {
                break;
            } else {
                i16++;
            }
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(interactiveMsgMRecycleView3, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$5$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        interactiveMsgMRecycleView3.b1(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(interactiveMsgMRecycleView3, "com/tencent/mm/plugin/game/ui/message/InteractiveMsgMRecycleView$5$1", "run", "()V", "Undefined", "smoothScrollToPosition", "(I)V");
        yVar.f133207e.f133053a2.notifyDataSetChanged();
    }
}
