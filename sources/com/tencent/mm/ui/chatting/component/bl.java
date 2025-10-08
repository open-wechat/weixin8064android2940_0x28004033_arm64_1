package com.tencent.mm.ui.chatting.component;

import android.view.View;
import android.view.ViewStub;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class bl implements com.tencent.mm.pluginsdk.ui.chat.l4 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ vk f187152a;

    public bl(vk vkVar) {
        this.f187152a = vkVar;
    }

    public void a(Boolean bool) {
        boolean zBooleanValue = bool.booleanValue();
        vk vkVar = this.f187152a;
        if (zBooleanValue) {
            if (vkVar.D == null) {
                vkVar.D = ((ViewStub) vkVar.f186947d.c(R.id.p3g)).inflate();
            }
            View view = vkVar.D;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/component/VoiceComponent$5", "voiceInputMask", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/component/VoiceComponent$5", "voiceInputMask", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View view2 = vkVar.D;
        if (view2 == null || view2.getVisibility() != 0) {
            return;
        }
        View view3 = vkVar.D;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(view3, arrayList2.toArray(), "com/tencent/mm/ui/chatting/component/VoiceComponent$5", "voiceInputMask", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view3.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view3, "com/tencent/mm/ui/chatting/component/VoiceComponent$5", "voiceInputMask", "(Ljava/lang/Boolean;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }
}
