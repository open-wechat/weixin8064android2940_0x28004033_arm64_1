package m70;

import android.app.Activity;
import android.content.Context;
import android.os.Build;
import com.tencent.mm.platformtools.ExportFileUtil;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.concurrent.Executor;
import yy0.h0;

@cv4.b
/* loaded from: classes6.dex */
public class g extends bv4.w implements n70.b0, n70.d0 {
    public void aa(Context context, String str, n70.a0 a0Var) {
        Executor executor = ExportFileUtil.f68221a;
        if (w6.k(str)) {
            String strG = ExportFileUtil.g(str);
            w6.v(w6.s(strG));
            m2.j("MicroMsg.ExportFileUtil", "[+] Called exportImageWithPermissionRequest, src: %s, dest: %s", str, strG);
            ExportFileUtil.e(context, new yy0.e0(context, str), new yy0.f0(a0Var, str, strG));
            return;
        }
        m2.s("MicroMsg.ExportFileUtil", "[+] Called exportImageWithPermissionRequest srcNotFound: " + str, null);
        if (a0Var != null) {
            a0Var.b(str, "");
        }
    }

    public void da(Context context, String str, n70.a0 a0Var) {
        String strF = ExportFileUtil.f(str);
        w6.v(w6.s(strF));
        m2.j("MicroMsg.ExportFileUtil", "[+] Called exportToPublicDownloadDirWithPermissionRequest, src: %s, dest: %s", str, strF);
        ExportFileUtil.e(context, new yy0.u(context, str), new yy0.v(a0Var, str, strF));
    }

    public String fa(Context context, String str, String str2) {
        return ExportFileUtil.d(context, str, str2, null);
    }

    public void ga(Context context, String str, n70.a0 a0Var) {
        Executor executor = ExportFileUtil.f68221a;
        String strB = mt4.c.b("mp4");
        w6.v(w6.s(strB));
        m2.j("MicroMsg.ExportFileUtil", "[+] Called exportVideoWithPermissionRequest, src: %s, dest: %s", str, strB);
        ExportFileUtil.e(context, new yy0.g0(context, str), new h0(a0Var, str, strB));
    }

    public void ma(Context context, Runnable runnable, Runnable runnable2) {
        Executor executor = ExportFileUtil.f68221a;
        m2.j("MicroMsg.ExportFileUtil", "[+] Called requestStoragePermission, ctx: %s", context);
        if (!(context instanceof Activity)) {
            m2.e("MicroMsg.ExportFileUtil", "[-] Context [%s] is not an ui context, regard as user denied since we can't ask him.", null);
            ExportFileUtil.a(runnable2);
            return;
        }
        boolean z16 = true;
        if (Build.VERSION.SDK_INT < 29) {
            byte[] bArr = pp4.a0.f329704a;
            if (!(u3.j.a(a3.f181960a, "android.permission.WRITE_EXTERNAL_STORAGE") == 0)) {
                z16 = false;
            }
        }
        if (!z16) {
            pp4.u.j(context, 241, new yy0.y(runnable, runnable2), new String[]{"android.permission.WRITE_EXTERNAL_STORAGE"}, "", "");
        } else {
            m2.j("MicroMsg.ExportFileUtil", "[+] hasPermission = true", null);
            ExportFileUtil.a(runnable);
        }
    }
}
