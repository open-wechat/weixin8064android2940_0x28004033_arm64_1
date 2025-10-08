package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public final class qu implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ uu f160395d;

    public qu(uu uuVar) {
        this.f160395d = uuVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$createView$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper$createView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        SnsMethodCalculate.markStartTimeMs("access$goToStarList", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        uu uuVar = this.f160395d;
        uuVar.getClass();
        SnsMethodCalculate.markStartTimeMs("goToStarList", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        Intent intent = new Intent();
        intent.putExtra("KEY_USER_NAME", uuVar.f160725b);
        intent.putExtra("KEY_IS_SELF", uuVar.f160726c);
        intent.putExtra("KEY_SNS_SOURCE", uuVar.f160729f);
        Activity activity = uuVar.f160724a;
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.sns.ui.SnsUserUI");
        SnsMethodCalculate.markStartTimeMs("getAlbumSessionId", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        String str = ((SnsUserUI) activity).K;
        SnsMethodCalculate.markEndTimeMs("getAlbumSessionId", "com.tencent.mm.plugin.sns.ui.SnsUserUI");
        intent.putExtra("INTENT_ALBUM_COMMENT_SESSION_ID", str);
        intent.setClass(activity, SnsStarListUI.class);
        Activity activity2 = uuVar.f160724a;
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList2.add(23);
        arrayList2.add(intent);
        Collections.reverse(arrayList2);
        ie0.a.k(activity2, arrayList2.toArray(), "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper", "goToStarList", "()V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        SnsMethodCalculate.markEndTimeMs("goToStarList", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        SnsMethodCalculate.markEndTimeMs("access$goToStarList", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper");
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/SnsUserStarSlotHelper$createView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.SnsUserStarSlotHelper$createView$1");
    }
}
