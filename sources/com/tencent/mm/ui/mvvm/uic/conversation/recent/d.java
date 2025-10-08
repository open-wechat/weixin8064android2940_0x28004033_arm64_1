package com.tencent.mm.ui.mvvm.uic.conversation.recent;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;

/* loaded from: classes.dex */
public final class d extends rb3.a {

    /* renamed from: d */
    public final oh5.g f196138d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f196138d = oh5.h.a(new c(activity, this));
    }

    @Override // rb3.a
    public qb3.f I3() {
        return (r25.m) ((oh5.n) this.f196138d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
    }
}
