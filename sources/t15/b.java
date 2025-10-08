package t15;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import co.a;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXFileObject;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.matrix.ManualDumpActivity;
import com.tencent.mm.ui.matrix.MatrixBaseLeakResultUI;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class b implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ String f360241d;

    /* renamed from: e */
    public final /* synthetic */ c f360242e;

    public b(c cVar, String str) {
        this.f360242e = cVar;
        this.f360241d = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        c cVar = this.f360242e;
        cVar.f360244d.dismiss();
        MatrixBaseLeakResultUI matrixBaseLeakResultUI = cVar.f360245e;
        int i16 = ManualDumpActivity.f195959t;
        matrixBaseLeakResultUI.getClass();
        String str = this.f360241d;
        if (str == null || str.length() == 0) {
            m2.e("MicroMsg.ManualDumpActivity", "dealWithFile fail, filePath is empty", null);
            a.makeText((Context) matrixBaseLeakResultUI, R.string.j4_, 1).show();
            matrixBaseLeakResultUI.finish();
            return;
        }
        if (!x8.E0(str)) {
            m2.e("MicroMsg.ManualDumpActivity", "dealWithFile fail, filePath is refer to private file.", null);
            a.makeText((Context) matrixBaseLeakResultUI, R.string.j4_, 1).show();
            matrixBaseLeakResultUI.finish();
            return;
        }
        long jL = w6.l(str);
        m2.j("MicroMsg.ManualDumpActivity", "filelength: [%d]", Long.valueOf(jL));
        if (jL == 0) {
            m2.e("MicroMsg.ManualDumpActivity", "dealWithFile fail, fileLength is 0", null);
            a.makeText((Context) matrixBaseLeakResultUI, R.string.j4_, 1).show();
            matrixBaseLeakResultUI.finish();
            return;
        }
        WXMediaMessage wXMediaMessage = new WXMediaMessage(new WXFileObject(str));
        z7 z7VarA = z7.a(str);
        String str2 = z7VarA.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7VarA = new z7(z7VarA.f199963d, z7VarA.f199964e, strK, z7VarA.f199966g, z7VarA.f199967h);
            }
        }
        String strSubstring = z7VarA.f199965f;
        int iLastIndexOf = strSubstring.lastIndexOf("/");
        if (iLastIndexOf >= 0) {
            strSubstring = strSubstring.substring(iLastIndexOf + 1);
        }
        wXMediaMessage.title = strSubstring;
        wXMediaMessage.description = x8.e0(jL);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        Intent className = new Intent().setClassName((Context) matrixBaseLeakResultUI, "com.tencent.mm.ui.transmit.SelectConversationUI");
        className.putExtra("Select_Conv_NextStep", new Intent().setClassName((Context) matrixBaseLeakResultUI, "com.tencent.mm.ui.transmit.SendAppMessageWrapperUI").putExtras(bundle).putExtra("animation_pop_in", true));
        ArrayList arrayList = new ArrayList();
        arrayList.add(className);
        Collections.reverse(arrayList);
        ie0.a.d(matrixBaseLeakResultUI, arrayList.toArray(), "com/tencent/mm/ui/matrix/ManualDumpActivity", "sendHprofFile", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        matrixBaseLeakResultUI.startActivity((Intent) arrayList.get(0));
        ie0.a.f(matrixBaseLeakResultUI, "com/tencent/mm/ui/matrix/ManualDumpActivity", "sendHprofFile", "(Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
