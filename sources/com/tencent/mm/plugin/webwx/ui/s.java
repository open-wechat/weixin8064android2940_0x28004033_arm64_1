package com.tencent.mm.plugin.webwx.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public final class s implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q53.k f177870d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k0 f177871e;

    public s(q53.k kVar, k0 k0Var) {
        this.f177870d = kVar;
        this.f177871e = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f177870d.f333354z + "&lang=" + k2.d());
        intent.putExtra("showShare", false);
        intent.putExtra("neverGetA8Key", false);
        oq4.l.j(this.f177871e.f177829d, "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/webwx/ui/LoginDeviceViewHolder$fillContent$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
