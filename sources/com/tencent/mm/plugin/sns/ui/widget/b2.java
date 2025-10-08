package com.tencent.mm.plugin.sns.ui.widget;

import android.view.View;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b2 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ String f161237d;

    /* renamed from: e */
    public final /* synthetic */ SnsCommentEmoticonDetailUI f161238e;

    public b2(String str, SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        this.f161237d = str;
        this.f161238e = snsCommentEmoticonDetailUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$3");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = SnsCommentEmoticonDetailUI.f161027n;
        SnsMethodCalculate.markStartTimeMs("access$getIEmojiInfo$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI = this.f161238e;
        IEmojiInfo iEmojiInfo = snsCommentEmoticonDetailUI.f161033m;
        SnsMethodCalculate.markEndTimeMs("access$getIEmojiInfo$p", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        kotlin.jvm.internal.o.d(iEmojiInfo);
        vj.u uVar = new vj.u(this.f161237d, iEmojiInfo);
        uVar.f383170a = 79;
        ((t3) ((p6) bv4.n0.c(p6.class))).aa(snsCommentEmoticonDetailUI.getContext(), uVar);
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI$onCreate$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI$onCreate$3");
    }
}
