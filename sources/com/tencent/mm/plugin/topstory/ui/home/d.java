package com.tencent.mm.plugin.topstory.ui.home;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;
import java.util.List;
import wq4.lk2;
import wq4.nk2;
import wq4.x96;

/* loaded from: classes9.dex */
public final class d extends UIComponent {

    /* renamed from: h */
    public static final c f164965h = new c(null);

    /* renamed from: i */
    public static final oh5.g f164966i = oh5.h.a(b.f164953d);

    /* renamed from: d */
    public x96 f164967d;

    /* renamed from: e */
    public List f164968e;

    /* renamed from: f */
    public lk2 f164969f;

    /* renamed from: g */
    public nk2 f164970g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final void B3(x96 homeContext) {
        lk2 lk2Var;
        com.tencent.mm.protobuf.g gVar;
        kotlin.jvm.internal.o.g(homeContext, "homeContext");
        this.f164967d = homeContext;
        com.tencent.mm.protobuf.g gVar2 = homeContext.H;
        nk2 nk2Var = null;
        byte[] bArr = gVar2 != null ? gVar2.f181696a : null;
        if (bArr != null) {
            try {
                lk2Var = new lk2();
                lk2Var.parseFrom(bArr);
            } catch (Throwable th6) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStoryDataUIC", th6, "parse redDotInfo err", new Object[0]);
            }
        } else {
            lk2Var = null;
        }
        this.f164969f = lk2Var;
        byte[] bArr2 = (lk2Var == null || (gVar = lk2Var.f404136f) == null) ? null : gVar.f181696a;
        if (bArr2 != null) {
            try {
                nk2 nk2Var2 = new nk2();
                nk2Var2.parseFrom(bArr2);
                nk2Var = nk2Var2;
            } catch (Throwable th7) {
                com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.TopStoryDataUIC", th7, "parse redDotExtInfo err", new Object[0]);
            }
        }
        this.f164970g = nk2Var;
    }
}
