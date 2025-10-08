package com.tencent.mm.ui.chatting.component;

import android.app.Activity;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.event.pending.UIPendingEventNotifier;
import java.util.LinkedHashMap;
import java.util.Map;

@ym.c(exportInterface = hx4.l.class)
/* loaded from: classes6.dex */
public final class s0 extends a implements ym.e, hx4.l {

    /* renamed from: f */
    public UIPendingEventNotifier f188059f;

    /* renamed from: e */
    public final ws4.b f188058e = new r0(this);

    /* renamed from: g */
    public final Map f188060g = new LinkedHashMap();

    /* renamed from: h */
    public final Map f188061h = new LinkedHashMap();

    @Override // com.tencent.mm.ui.chatting.component.a, com.tencent.mm.ui.chatting.component.dd
    public void F() {
        super.F();
        this.f188059f = null;
    }

    @Override // com.tencent.mm.ui.chatting.component.a, ym.l
    public void a() {
        if (this.f188059f == null && (this.f186947d.g() instanceof AppCompatActivity)) {
            ws4.b bVar = this.f188058e;
            Activity activityG = this.f186947d.g();
            kotlin.jvm.internal.o.e(activityG, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
            this.f188059f = new UIPendingEventNotifier(1000L, bVar, (AppCompatActivity) activityG);
        }
    }
}
