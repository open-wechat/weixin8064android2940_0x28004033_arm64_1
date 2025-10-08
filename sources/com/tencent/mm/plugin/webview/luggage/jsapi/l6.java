package com.tencent.mm.plugin.webview.luggage.jsapi;

import android.app.ProgressDialog;
import android.content.Context;
import android.os.Bundle;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.plugin.webview.model.WebViewJSSDKFileItem;
import com.tencent.mm.pointers.PInt;
import com.tencent.mm.pointers.PString;
import com.tencent.mm.ui.MMActivity;

/* loaded from: classes12.dex */
public class l6 {

    /* renamed from: g */
    public static ProgressDialog f172353g;

    /* renamed from: a */
    public MMActivity f172354a;

    /* renamed from: b */
    public com.tencent.mm.plugin.webview.luggage.e0 f172355b;

    /* renamed from: c */
    public String f172356c;

    /* renamed from: d */
    public String f172357d;

    /* renamed from: e */
    public boolean f172358e;

    /* renamed from: f */
    public g6 f172359f;

    public static void a(Context context, WebViewJSSDKFileItem webViewJSSDKFileItem, String str, String str2, int i16, int i17, int i18, boolean z16, f6 f6Var) {
        y5 y5Var = new y5(str2, f6Var);
        int i19 = !webViewJSSDKFileItem.f172716t ? 1 : 0;
        PString pString = new PString();
        PInt pInt = new PInt();
        PInt pInt2 = new PInt();
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        long jY4 = com.tencent.mm.modelimage.c2.ya().y4(null, "", webViewJSSDKFileItem.f172706g, i19, 0, 0, pString, pInt, pInt2);
        ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
        com.tencent.mm.modelimage.e0 e0VarI2 = com.tencent.mm.modelimage.c2.ya().i2(Long.valueOf(jY4));
        String str3 = webViewJSSDKFileItem.f172706g;
        String strBa = ((y40.b) ((p53.t0) bv4.n0.c(p53.t0.class))).Ba(null, v55.t.f378974a.d(e0VarI2.l()), e0VarI2.f66880e, "", "");
        webViewJSSDKFileItem.f172706g = strBa;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaFileHelp", "Image Inserted: %s", strBa);
        boolean zC = com.tencent.mm.plugin.webview.modeltools.z.Ia().c(str, str2, i16, i17, i18, y5Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaFileHelp", "add cdn upload task result : %b", Boolean.valueOf(zC));
        webViewJSSDKFileItem.f172706g = str3;
        if (!zC) {
            f6Var.a(false, "", "");
        } else if (z16) {
            f172353g = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.lbc), true, true, new z5(y5Var, str2, f6Var));
        }
    }

    public static void b(Context context, String str, String str2, int i16, int i17, int i18, boolean z16, f6 f6Var) {
        a6 a6Var = new a6(str2, f6Var);
        boolean zC = com.tencent.mm.plugin.webview.modeltools.z.Ia().c(str, str2, i16, i17, i18, a6Var);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.UploadMediaFileHelp", "add cdn upload task result : %b", Boolean.valueOf(zC));
        if (!zC) {
            f6Var.a(false, "", "");
        } else if (z16) {
            com.tencent.mm.ui.widget.dialog.r3 r3VarP = tw4.e1.P(context, context.getString(R.string.yv), context.getString(R.string.lbc), true, true, new b6(a6Var, str2, f6Var));
            f172353g = r3VarP;
            r3VarP.setOnKeyListener(new e6(context));
        }
    }

    public final void c() {
        if (this.f172358e) {
            Bundle bundle = new Bundle();
            bundle.putString("local_id", this.f172357d);
            bundle.putString(ConstantsKinda.INTENT_LITEAPP_APPID, this.f172356c);
            bundle.putBoolean("show_progress_tips", this.f172358e);
            lj4.g.a(this.f172354a, bundle, i6.class, new w5(this));
            return;
        }
        LuggageUploadMediaFileManager$UploadMediaFileTask luggageUploadMediaFileManager$UploadMediaFileTask = new LuggageUploadMediaFileManager$UploadMediaFileTask();
        luggageUploadMediaFileManager$UploadMediaFileTask.f172211g = this.f172357d;
        luggageUploadMediaFileManager$UploadMediaFileTask.f172212h = this.f172356c;
        luggageUploadMediaFileManager$UploadMediaFileTask.f172216o = new x5(this, luggageUploadMediaFileManager$UploadMediaFileTask);
        luggageUploadMediaFileManager$UploadMediaFileTask.d();
    }

    public final void d() {
        if (this.f172355b.f172155t != null) {
            Bundle bundle = new Bundle();
            bundle.putBoolean("close_window_confirm_dialog_switch", true);
            bundle.putString("close_window_confirm_dialog_title_cn", this.f172354a.getString(R.string.l6l));
            bundle.putString("close_window_confirm_dialog_title_eng", this.f172354a.getString(R.string.l6l));
            bundle.putString("close_window_confirm_dialog_ok_cn", this.f172354a.getString(R.string.l6i));
            bundle.putString("close_window_confirm_dialog_ok_eng", this.f172354a.getString(R.string.l6i));
            bundle.putString("close_window_confirm_dialog_cancel_cn", this.f172354a.getString(R.string.l6j));
            bundle.putString("close_window_confirm_dialog_cancel_eng", this.f172354a.getString(R.string.l6j));
            this.f172355b.f172155t.setCloseWindowConfirmInfo(bundle);
        }
        c();
    }
}
