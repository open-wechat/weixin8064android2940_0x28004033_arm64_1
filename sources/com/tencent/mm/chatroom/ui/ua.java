package com.tencent.mm.chatroom.ui;

import android.view.View;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/* loaded from: classes7.dex */
public class ua implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ab f61559d;

    public ua(ab abVar) {
        this.f61559d = abVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        ab abVar = this.f61559d;
        abVar.notifyDataSetChanged();
        List list = abVar.f61102i;
        if (list == null || list.size() != 0) {
            abVar.f61105o.f61031e.setVisibility(0);
            View view = abVar.f61105o.f61033g;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        abVar.f61105o.f61031e.setVisibility(8);
        View view2 = abVar.f61105o.f61033g;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/chatroom/ui/SelectMemberUI$SelectMemberAdapter$2", "run", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
