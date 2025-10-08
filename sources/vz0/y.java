package vz0;

import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.k2;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.List;

/* loaded from: classes.dex */
public final class y {
    public y(kotlin.jvm.internal.i iVar) {
    }

    public final int a() {
        String strF = k2.f(a3.f181960a);
        m2.j("LoginUtil", "getLanguageIndex: language:" + strF + ' ', null);
        if (strF.equals("zh_CN")) {
            strF = "zh_TW";
        }
        List list = z.f387277b;
        return list.contains(strF) ? list.indexOf(strF) : list.indexOf("en");
    }
}
