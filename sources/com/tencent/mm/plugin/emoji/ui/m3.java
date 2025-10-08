package com.tencent.mm.plugin.emoji.ui;

import com.tencent.mm.ui.widget.button.WeButton;

/* loaded from: classes10.dex */
public final class m3 implements mq.b {

    /* renamed from: a */
    public final /* synthetic */ EmoticonCustomCreateResultView f92648a;

    public m3(EmoticonCustomCreateResultView emoticonCustomCreateResultView) {
        this.f92648a = emoticonCustomCreateResultView;
    }

    @Override // mq.b
    public void a(int i16) {
        if (i16 == 1) {
            EmoticonCustomCreateResultView emoticonCustomCreateResultView = this.f92648a;
            WeButton weButton = emoticonCustomCreateResultView.f92465i;
            if (weButton == null) {
                kotlin.jvm.internal.o.o("doneBtn");
                throw null;
            }
            weButton.setEnabled(true);
            WeButton weButton2 = emoticonCustomCreateResultView.f92464h;
            if (weButton2 != null) {
                weButton2.setEnabled(true);
            } else {
                kotlin.jvm.internal.o.o("sendBtn");
                throw null;
            }
        }
    }
}
