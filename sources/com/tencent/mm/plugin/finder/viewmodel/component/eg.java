package com.tencent.mm.plugin.finder.viewmodel.component;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.ui.component.UIComponent;

/* loaded from: classes2.dex */
public final class eg extends UIComponent {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public eg(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public final boolean B3() {
        if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.H().p()).intValue() != 1) {
            return false;
        }
        return (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_GUIDE_INT, 0) < 2 && rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_DIALOG_GUIDE_INT, 0) <= 0 && nt0.kc.a() - rg0.j1.u().d().t(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_GUIDE_LAST_TIME_LONG, 0L) > 172800000) || ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118966bb).getValue()).p()).intValue() != 0;
    }

    public final boolean C3() {
        if (((Number) com.tencent.mm.plugin.finder.storage.a20.f118939a.H().p()).intValue() != 1) {
            return false;
        }
        return (rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_DIALOG_GUIDE_INT, 0) <= 0 && rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_FULL_FINGER_LIKE_FEED_GUIDE_INT, 0) <= 0) || ((Number) ((o32.g) ((oh5.n) com.tencent.mm.plugin.finder.storage.a20.f118966bb).getValue()).p()).intValue() != 0;
    }
}
