package com.tencent.mm.plugin.finder.viewmodel.component;

import android.os.Looper;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import com.tencent.mm.ui.component.UIComponent;
import java.util.LinkedHashSet;
import java.util.concurrent.ConcurrentHashMap;

/* loaded from: classes.dex */
public final class t60 extends UIComponent implements pp2.ga {

    /* renamed from: d, reason: collision with root package name */
    public final com.tencent.mm.sdk.platformtools.q3 f127869d;

    static {
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_REPORT_LAST_TIME_REPORT_DYNACFG_VER_LONG;
        new LinkedHashSet();
        new ConcurrentHashMap();
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f127869d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119022f7).getValue()).p()).intValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        this.f127869d.removeCallbacksAndMessages(null);
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t60(Fragment fragment) {
        super(fragment);
        kotlin.jvm.internal.o.g(fragment, "fragment");
        this.f127869d = new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper());
        com.tencent.mm.plugin.finder.storage.a20 a20Var = com.tencent.mm.plugin.finder.storage.a20.f118939a;
        ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f119022f7).getValue()).p()).intValue();
    }
}
