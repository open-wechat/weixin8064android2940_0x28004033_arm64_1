package com.tencent.mm.plugin.game.ui.chat_tab;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ ea.i f132791d;

    /* renamed from: e */
    public final /* synthetic */ int f132792e;

    public a(b bVar, ea.i iVar, int i16) {
        this.f132791d = iVar;
        this.f132792e = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        ea.i iVar = this.f132791d;
        View viewFindViewById = iVar.f219940f.findViewById(R.id.nvn);
        TextView textView = (TextView) iVar.f219940f.findViewById(R.id.nvo);
        if (this.f132792e == 0) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/game/ui/chat_tab/ChatCustomTabActionBar$1$1", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        textView.setVisibility(8);
    }
}
