package com.tencent.mm.ui.tools;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.opensdk.constants.Build;
import com.tencent.mm.opensdk.constants.ConstantsAPI;
import com.tencent.mm.opensdk.modelmsg.SendMessageToWX;
import com.tencent.mm.opensdk.modelmsg.WXMediaMessage;
import com.tencent.mm.ui.transmit.SelectConversationUI;
import com.tencent.mm.ui.transmit.SendAppMessageWrapperUI;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes9.dex */
public class d8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ WXMediaMessage f197085d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bitmap f197086e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ c8 f197087f;

    public d8(c8 c8Var, WXMediaMessage wXMediaMessage, Bitmap bitmap) {
        this.f197087f = c8Var;
        this.f197085d = wXMediaMessage;
        this.f197086e = bitmap;
    }

    @Override // java.lang.Runnable
    public void run() throws IOException {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ShareImgUI", "load image from url success", null);
        Bitmap bitmap = this.f197086e;
        WXMediaMessage wXMediaMessage = this.f197085d;
        wXMediaMessage.setThumbImage(bitmap);
        SendMessageToWX.Req req = new SendMessageToWX.Req();
        req.transaction = null;
        req.message = wXMediaMessage;
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        bundle.putInt(ConstantsAPI.SDK_VERSION, Build.SDK_INT);
        bundle.putString(ConstantsAPI.APP_PACKAGE, "com.tencent.mm.openapi");
        bundle.putString("SendAppMessageWrapper_AppId", "wx4310bbd51be7d979");
        c8 c8Var = this.f197087f;
        ShareImgUI shareImgUI = c8Var.f197066b;
        AppCompatActivity context = shareImgUI.getContext();
        int i16 = ShareImgUI.f196908x;
        Intent intentC7 = shareImgUI.c7(context, SelectConversationUI.class);
        ShareImgUI shareImgUI2 = c8Var.f197066b;
        intentC7.putExtra("Select_Conv_NextStep", shareImgUI2.c7(shareImgUI2.getContext(), SendAppMessageWrapperUI.class).putExtras(bundle).putExtra("animation_pop_in", true));
        intentC7.addFlags(268435456).addFlags(32768);
        c8Var.f197066b.R6(intentC7);
        ShareImgUI shareImgUI3 = c8Var.f197066b;
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentC7);
        Collections.reverse(arrayList);
        ie0.a.d(shareImgUI3, arrayList.toArray(), "com/tencent/mm/ui/tools/ShareImgUI$8$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        shareImgUI3.startActivity((Intent) arrayList.get(0));
        ie0.a.f(shareImgUI3, "com/tencent/mm/ui/tools/ShareImgUI$8$1", "run", "()V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        c8Var.f197066b.finish();
    }
}
