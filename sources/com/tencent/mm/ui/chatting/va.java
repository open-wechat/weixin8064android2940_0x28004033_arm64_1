package com.tencent.mm.ui.chatting;

import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes7.dex */
public class va extends ia {
    public final oh5.g A;

    /* renamed from: z, reason: collision with root package name */
    public final oh5.g f190254z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public va(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f190254z = oh5.h.a(new ua(this));
        this.A = oh5.h.a(new ta(activity, this));
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public int M3() {
        return (int) (((Number) ((oh5.n) this.f190254z).getValue()).intValue() * 0.75f);
    }

    @Override // com.tencent.mm.ui.chatting.ia
    public int T3(int i16) {
        return i16;
    }

    @Override // com.tencent.mm.ui.chatting.ia, com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        super.onResume();
    }
}
