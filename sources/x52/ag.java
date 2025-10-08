package x52;

import android.app.Activity;

/* loaded from: classes.dex */
public final class ag extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final ag f420071d = new ag();

    public ag() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        com.tencent.mm.sdk.platformtools.r4.G().putBoolean("MMKVFinderLiveInputPluginLocationGuideShow", false);
        if (activity != null) {
            tw4.u7.makeText(activity, "\u5df2\u6e05\u9664\uff0c\u53ef\u91cd\u65b0\u6d4b\u8bd5", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
