package cc5;

import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.sdk.platformtools.m2;
import kotlin.jvm.internal.o;
import org.json.JSONObject;
import wk5.i0;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f22923a = new a();

    public final void a(String str, String str2, String str3, String shareScene, String shareType, String isFastShare, JSONObject jSONObject, String str4) {
        o.g(shareScene, "shareScene");
        o.g(shareType, "shareType");
        o.g(isFastShare, "isFastShare");
        m2.j("Finder.FinderLiveShareReporter", "[report25775] liveId:" + str + ", feedId:" + str2 + ", username:" + str3 + ", shareScene:" + shareScene + ", shareType: " + shareType + "isFastShare:" + isFastShare + ", shareExtra:" + jSONObject + " sessionBuffer: " + str4, null);
        String strR = i0.r(String.valueOf(jSONObject), ",", ";", false);
        long jCurrentTimeMillis = System.currentTimeMillis();
        g0 g0Var = g0.INSTANCE;
        Object[] objArr = new Object[10];
        objArr[0] = String.valueOf(jCurrentTimeMillis);
        if (str == null) {
            str = "";
        }
        objArr[1] = str;
        if (str2 == null) {
            str2 = "";
        }
        objArr[2] = str2;
        if (str3 == null) {
            str3 = "";
        }
        objArr[3] = str3;
        objArr[4] = shareScene;
        objArr[5] = shareType;
        objArr[6] = isFastShare;
        objArr[7] = strR;
        objArr[8] = Long.valueOf(jCurrentTimeMillis);
        objArr[9] = str4;
        g0Var.c(25775, objArr);
    }
}
