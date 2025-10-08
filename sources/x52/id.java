package x52;

import android.app.Activity;

/* loaded from: classes3.dex */
public final class id extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final id f420278d = new id();

    public id() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        com.tencent.mm.storage.r2 r2VarD = rg0.j1.u().d();
        com.tencent.mm.storage.y2 y2Var = com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_LIVE_GUIDE_BOOLEAN_SYNC;
        Boolean bool = Boolean.FALSE;
        r2VarD.x(y2Var, bool);
        rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_HAS_SHOW_LIVE_REAL_HISTORY_GUIDE_BOOLEAN_SYNC, bool);
        if (activity != null) {
            tw4.u7.makeText(activity, "\u5df2\u6e05\u9664\uff0c\u53ef\u91cd\u65b0\u6d4b\u8bd5", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
