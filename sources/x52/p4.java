package x52;

import android.app.Activity;
import java.util.HashSet;
import java.util.Set;

/* loaded from: classes4.dex */
public final class p4 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final p4 f420637d = new p4();

    public p4() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Activity activity = (Activity) obj;
        com.tencent.mm.sdk.platformtools.r4 r4VarG = com.tencent.mm.sdk.platformtools.r4.G();
        String str = y00.h0.f428584a;
        String str2 = y00.h0.f428585b;
        Set stringSet = r4VarG.getStringSet(str, new HashSet());
        if (stringSet != null) {
            stringSet.clear();
        }
        r4VarG.putStringSet(str, stringSet);
        r4VarG.remove(str2);
        if (activity != null) {
            tw4.u7.makeText(activity, "\u5df2\u6e05\u9664\uff0c\u53ef\u91cd\u65b0\u6d4b\u8bd5", 0).show();
        }
        return oh5.f0.f319900a;
    }
}
