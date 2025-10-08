package com.tencent.mm.ui.chatting;

import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes7.dex */
public class y7 implements f4.i {

    /* renamed from: a, reason: collision with root package name */
    public boolean f193320a = false;

    /* renamed from: b, reason: collision with root package name */
    public ia f193321b = null;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ ChattingUI f193322c;

    public y7(ChattingUI chattingUI) {
        this.f193322c = chattingUI;
    }

    @Override // f4.i
    public Object get() {
        if (!this.f193320a) {
            int i16 = ChattingUI.f186630p;
            for (UIComponent uIComponent : this.f193322c.activeUIComponents(true)) {
                if (uIComponent instanceof ia) {
                    this.f193321b = (ia) uIComponent;
                }
            }
        }
        this.f193320a = true;
        return this.f193321b;
    }
}
