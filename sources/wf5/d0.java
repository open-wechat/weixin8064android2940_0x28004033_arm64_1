package wf5;

import android.content.Context;
import android.content.DialogInterface;
import com.tencent.xweb.WebView;
import gg5.w3;
import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

/* loaded from: classes6.dex */
public class d0 implements DialogInterface.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ e0 f391790d;

    public d0(e0 e0Var) {
        this.f391790d = e0Var;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        e0 e0Var = this.f391790d;
        Context context = e0Var.f391791d.getContext();
        WebView webView = e0Var.f391791d.f391836c;
        File externalCacheDir = context.getExternalCacheDir();
        StringBuilder sb6 = new StringBuilder();
        sb6.append(externalCacheDir.getAbsolutePath());
        String str = File.separator;
        sb6.append(str);
        sb6.append("xweb_dump");
        sb6.append(str);
        String string = sb6.toString();
        File file = new File(string);
        if (!file.exists()) {
            file.mkdir();
        }
        Date date = new Date();
        String str2 = string + new SimpleDateFormat("yyyy-MM-dd-HH_mm_ss").format(date);
        File file2 = new File(str2);
        if (!file2.exists()) {
            file2.mkdir();
        }
        String str3 = str2 + str + "main.html";
        String str4 = str2 + str + "resource";
        if (webView != null) {
            boolean zSavePage = webView.savePage(str3, str4, 1);
            w3.f("XWebSavePageHelper", "savePage, result:" + zSavePage + ", mainFile:" + str3);
            if (!zSavePage) {
                return;
            }
        }
        fe5.c.a(new i0(str2));
    }
}
