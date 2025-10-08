package ql2;

import android.app.Activity;
import com.tencent.mm.storage.y2;
import d05.u;
import dz0.w6;
import oh5.f0;
import rg0.j1;
import to2.l0;
import tw4.u7;

/* loaded from: classes2.dex */
public final class o extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final o f338017d = new o();

    public o() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        j1.u().d().x(y2.USERINFO_NEVER_SCROLL_IN_LIVE_SQUARE_CNT_BOOLEAN_SYNC, Boolean.TRUE);
        j1.u().d().x(y2.USERINFO_FIRST_SHOW_NEARBY_LIVE_SQUARE_SCROLL_GUIDE_CNT_INT_SYNC, 0);
        ((l0) u.f207372a.e(w6.class).a(l0.class)).I3();
        if (activity != null) {
            u7.makeText(activity, "\u5df2\u6e05\u9664\uff0c\u53ef\u91cd\u65b0\u6d4b\u8bd5", 0).show();
        }
        return f0.f319900a;
    }
}
