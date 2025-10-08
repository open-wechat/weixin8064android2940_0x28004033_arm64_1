package hy2;

import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Map;

/* loaded from: classes9.dex */
public class o0 implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String[] f265663d;

    public o0(p0 p0Var, String[] strArr) {
        this.f265663d = strArr;
    }

    @Override // java.lang.Runnable
    public void run() {
        int iA;
        String str = vj0.b.D() + "/Download/2017-07-28_19-43-39.apk";
        String str2 = vj0.b.D() + "/Download/39-50-diff.apk";
        String str3 = vj0.b.D() + "/Download/new_50.apk";
        String[] strArr = this.f265663d;
        if (strArr.length >= 3 && !x8.K0(strArr[2])) {
            str = strArr[2];
        }
        if (strArr.length >= 4 && !x8.K0(strArr[3])) {
            str2 = strArr[3];
        }
        if (strArr.length >= 5 && !x8.K0(strArr[4])) {
            str3 = strArr[4];
        }
        String str4 = (strArr.length < 6 || x8.K0(strArr[5])) ? "ab099f75f740be5d88e178d662a36779" : strArr[5];
        if (w6.k(str3)) {
            iA = 0;
        } else {
            long jCurrentTimeMillis = System.currentTimeMillis();
            iA = fy2.e.a(str, str2, str3, str4);
            m2.j("MicroMsg.Tinker.TinkerBootsCommand", "merge apk use :%d retCode\uff1a%d", Long.valueOf((System.currentTimeMillis() - jCurrentTimeMillis) / 1000), Integer.valueOf(iA));
        }
        if (iA == 0) {
            m2.j("MicroMsg.Tinker.TinkerBootsCommand", "show dialog for install", null);
            m2.j("MicroMsg.Tinker.TinkerBootsCommand", "New Apk md5:%s", w6.q(str3));
            Context context = a3.f181960a;
            Map map = ly2.e.f301311a;
            Intent intent = new Intent("android.intent.action.VIEW");
            intent.addFlags(268435456);
            intent.setDataAndType(Uri.fromFile(new File(str3)), "application/vnd.android.package-archive");
            ArrayList arrayList = new ArrayList();
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/hp/util/UpdateUtil", "install", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/hp/util/UpdateUtil", "install", "(Landroid/content/Context;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            m2.j("MicroMsg.Tinker.TinkerBootsCommand", "md5 is equal.", null);
        } else {
            m2.j("MicroMsg.Tinker.TinkerBootsCommand", "merge apk failed.", null);
        }
        ly2.e.u();
    }
}
