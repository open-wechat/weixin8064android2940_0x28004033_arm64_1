package com.tencent.mm.chatroom.ui;

import android.view.View;
import com.tencent.mm.ui.base.MMClearEditText;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes.dex */
public class l4 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ ModRemarkRoomNameUI f61358d;

    public l4(ModRemarkRoomNameUI modRemarkRoomNameUI) {
        this.f61358d = modRemarkRoomNameUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ModRemarkRoomNameUI modRemarkRoomNameUI = this.f61358d;
        MMClearEditText mMClearEditText = modRemarkRoomNameUI.f60886e;
        mMClearEditText.setText("");
        mMClearEditText.d();
        View view2 = modRemarkRoomNameUI.f60887f;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$2", "onClick", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ie0.a.h(this, "com/tencent/mm/chatroom/ui/ModRemarkRoomNameUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
