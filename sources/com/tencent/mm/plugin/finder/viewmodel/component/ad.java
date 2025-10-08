package com.tencent.mm.plugin.finder.viewmodel.component;

import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;

/* loaded from: classes2.dex */
public final class ad extends ha0 implements pp2.c6 {

    /* renamed from: e, reason: collision with root package name */
    public final sf2.c f125741e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ad(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125741e = sf2.c.f355275d;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public View B3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return holder.n(R.id.f41050ee0);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public sf2.c C3() {
        return this.f125741e;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void D3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        F3(holder);
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void F3(c75.s0 holder) {
        boolean z16;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.F3(holder);
        boolean z17 = true;
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.o("FinderFeedDescriptionUIC", "hideWithAnimation", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void G3(c75.s0 holder) {
        boolean z16;
        kotlin.jvm.internal.o.g(holder, "holder");
        super.G3(holder);
        boolean z17 = true;
        if (((Boolean) com.tencent.mm.plugin.finder.storage.a20.f118939a.G().p()).booleanValue()) {
            z16 = true;
        } else {
            String str = com.tencent.mm.sdk.platformtools.z.f182616a;
            z16 = false;
        }
        if (!z16 && !vs4.c.a()) {
            String str2 = com.tencent.mm.sdk.platformtools.z.f182616a;
            z17 = false;
        }
        if (z17) {
            com.tencent.mm.sdk.platformtools.m2.o("FinderFeedDescriptionUIC", "hideWithoutAnimate", new Object[0]);
        }
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public boolean I3(c75.s0 holder, boolean z16) {
        kotlin.jvm.internal.o.g(holder, "holder");
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.viewmodel.component.ha0
    public void L3(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        M3(true, holder);
    }
}
