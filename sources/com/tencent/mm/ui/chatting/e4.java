package com.tencent.mm.ui.chatting;

import android.app.Activity;
import android.content.DialogInterface;
import android.content.Intent;
import android.net.Uri;
import com.tencent.mm.plugin.recordvideo.background.provider.WeSeeProvider;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes4.dex */
public class e4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f188492d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f188493e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f188494f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f188495g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f188496h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ d4 f188497i;

    public e4(d4 d4Var, boolean z16, String str, int i16, String str2, boolean z17) {
        this.f188497i = d4Var;
        this.f188492d = z16;
        this.f188493e = str;
        this.f188494f = i16;
        this.f188495g = str2;
        this.f188496h = z17;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        bi3.b bVar = WeSeeProvider.f146435g;
        bVar.a();
        boolean z16 = this.f188492d;
        int i17 = this.f188494f;
        String str = this.f188493e;
        d4 d4Var = this.f188497i;
        if (!z16) {
            bVar.b(str, System.currentTimeMillis());
            Intent intent = new Intent();
            if (!this.f188496h) {
                intent.putExtra("KRightBtn", true);
            }
            intent.putExtra("rawUrl", this.f188495g);
            oq4.l.j(d4Var.f188446j.g(), "webview", ".ui.tools.WebViewUI", intent, null);
            d4.K(8, i17, d4Var.f188448l);
            return;
        }
        d4.K(11, i17, d4Var.f188448l);
        Intent intent2 = new Intent();
        intent2.setAction("android.intent.action.VIEW");
        intent2.setData(Uri.parse(str));
        intent2.setPackage("com.tencent.weishi");
        intent2.setFlags(268435456);
        Activity activityG = d4Var.f188446j.g();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(activityG, arrayList.toArray(), "com/tencent/mm/ui/chatting/ChattingFooterEventImpl$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        activityG.startActivity((Intent) arrayList.get(0));
        ie0.a.f(activityG, "com/tencent/mm/ui/chatting/ChattingFooterEventImpl$10", "onClick", "(Landroid/content/DialogInterface;I)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
