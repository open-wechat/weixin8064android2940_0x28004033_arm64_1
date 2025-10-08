package kl0;

import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.xlog.app.XLogSetup;

/* loaded from: classes4.dex */
public final class v extends kotlin.jvm.internal.q implements di5.r {

    /* renamed from: d, reason: collision with root package name */
    public static final v f291297d = new v();

    public v() {
        super(4);
    }

    @Override // di5.r
    public Object E(Object obj, Object obj2, Object obj3, Object obj4) {
        ((Number) obj).intValue();
        int iIntValue = ((Number) obj2).intValue();
        String str = (String) obj3;
        String str2 = (String) obj4;
        if (XLogSetup.hasInit && kotlin.jvm.internal.o.b(XLogSetup.isLogcatOpen, Boolean.FALSE)) {
            String str3 = "LOGCAT-" + str;
            if (iIntValue != 2 && iIntValue != 3) {
                if (iIntValue == 4) {
                    m2.j(str3, str2, null);
                } else if (iIntValue == 5) {
                    m2.s(str3, str2, null);
                } else if (iIntValue != 6) {
                    m2.e("LOGCAT-" + iIntValue + '-' + str, str2, null);
                } else {
                    m2.e(str3, str2, null);
                }
            }
        }
        return 0;
    }
}
