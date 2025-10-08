package o02;

import android.app.Service;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.webkit.JavascriptInterface;
import bv4.n0;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.sdk.platformtools.y1;
import com.tencent.mm.vfs.a3;
import com.tencent.mm.vfs.e8;
import com.tencent.mm.vfs.z2;
import com.tencent.mm.vfs.z7;
import java.util.ArrayList;
import java.util.List;
import vr.v1;

/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public final Context f315855a;

    /* renamed from: b, reason: collision with root package name */
    public final n02.a f315856b;

    public a(Context context, n02.a aVar) {
        this.f315855a = context;
        this.f315856b = aVar;
    }

    @JavascriptInterface
    public void doImgPreview(String str) {
        z7 z7Var = new z7(Uri.parse(str));
        String str2 = z7Var.f199965f;
        if (str2 != null) {
            String strK = e8.k(str2, false, false);
            if (!str2.equals(strK)) {
                z7Var = new z7(z7Var.f199963d, z7Var.f199964e, strK, z7Var.f199966g, z7Var.f199967h);
            }
        }
        z2 z2VarO = a3.f199467a.o(z7Var, null);
        if (!(!z2VarO.a() ? false : z2VarO.f199952a.B(z2VarO.f199953b))) {
            m2.j("MicroMsg.offline.FavOfflineJavaObj", "doImgPreview() currentPath:%s no exist", str);
            return;
        }
        if (y1.c(z7Var.toString())) {
            return;
        }
        m2.j("MicroMsg.offline.FavOfflineJavaObj", "doImgPreview() currentPath:%s", str);
        n02.a aVar = this.f315856b;
        List listO1 = x8.O1(aVar.field_imgPaths, ",");
        ArrayList arrayList = new ArrayList();
        boolean z16 = false;
        int i16 = 0;
        for (int i17 = 0; i17 < listO1.size(); i17++) {
            String str3 = aVar.field_imgDirPath + "/" + ((String) listO1.get(i17));
            if (!y1.c(str3)) {
                arrayList.add(str3);
                if (!z16 && !x8.K0(str) && str.endsWith((String) listO1.get(i17))) {
                    z16 = true;
                } else if (!z16) {
                    i16++;
                }
            }
        }
        String[] strArr = new String[arrayList.size()];
        for (int i18 = 0; i18 < arrayList.size(); i18++) {
            strArr[i18] = (String) arrayList.get(i18);
            String str4 = (String) arrayList.get(i18);
            String strSubstring = z7Var.f199965f;
            int iLastIndexOf = strSubstring.lastIndexOf("/");
            if (iLastIndexOf >= 0) {
                strSubstring = strSubstring.substring(iLastIndexOf + 1);
            }
            if (x8.D0(str4, strSubstring)) {
                i16 = i18;
            }
        }
        Intent intent = new Intent();
        intent.putExtra("nowUrlPath", str);
        intent.putExtra("nowUrl", strArr[i16]);
        intent.putExtra("urlList", strArr);
        intent.putExtra("type", -255);
        intent.putExtra("isFromWebView", true);
        intent.putExtra("currentPos", i16);
        intent.putExtra("shouldShowScanQrCodeMenu", false);
        Context context = this.f315855a;
        if (context instanceof Service) {
            intent.addFlags(268435456);
        }
        Bundle bundle = new Bundle();
        bundle.putInt("stat_scene", 4);
        bundle.putString("stat_url", "");
        intent.putExtra("_stat_obj", bundle);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.q(intent, context);
    }
}
