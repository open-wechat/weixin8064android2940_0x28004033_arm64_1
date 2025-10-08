package k92;

import com.tencent.mm.plugin.finder.assist.j9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import wq4.jo1;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public static final f f287813a = new f();

    /* renamed from: b, reason: collision with root package name */
    public static final String f287814b;

    static {
        StringBuilder sb6 = new StringBuilder();
        j9 j9Var = j9.f96800a;
        sb6.append(j9.f96803d);
        sb6.append("InteractiveGift/");
        f287814b = sb6.toString();
    }

    public final String a(jo1 gift) {
        kotlin.jvm.internal.o.g(gift, "gift");
        String string = gift.getString(20);
        String string2 = gift.getString(0);
        if (!(string == null || string.length() == 0)) {
            if (!(string2 == null || string2.length() == 0)) {
                return f287814b + z2.a(string + '_' + string2) + ".zip";
            }
        }
        m2.s("Finder.FinderInteractiveGiftLoader", "getInteractiveGiftPath invalid url:" + string + ", id:" + string2, null);
        return null;
    }
}
