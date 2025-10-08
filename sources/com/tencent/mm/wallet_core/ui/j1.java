package com.tencent.mm.wallet_core.ui;

import android.content.Intent;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import tq4.tf;

/* loaded from: classes6.dex */
public class j1 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f200838d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextView f200839e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f200840f;

    public j1(String str, TextView textView, String str2) {
        this.f200838d = str;
        this.f200839e = textView;
        this.f200840f = str2;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/wallet_core/ui/WalletBaseUtil$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        m2.j("MicroMsg.WalletBaseUtil ", "hy: on click banner", null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f200838d);
        intent.putExtra("showShare", true);
        oq4.l.j(this.f200839e.getContext(), "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, null);
        tf.a(r1.e(this.f200840f), 1);
        ie0.a.h(this, "com/tencent/mm/wallet_core/ui/WalletBaseUtil$7", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
