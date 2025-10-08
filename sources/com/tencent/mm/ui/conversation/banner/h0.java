package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class h0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f194611d;

    public h0(k0 k0Var) {
        this.f194611d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/NetWarnBanner$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        k0 k0Var = this.f194611d;
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ((Context) k0Var.f438412g.get()).getString(R.string.wu));
        intent.putExtra("rawUrl", ((Context) k0Var.f438412g.get()).getString(R.string.h7h));
        intent.putExtra("neverGetA8Key", true);
        intent.putExtra("showShare", false);
        oq4.l.j((Context) k0Var.f438412g.get(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/NetWarnBanner$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
