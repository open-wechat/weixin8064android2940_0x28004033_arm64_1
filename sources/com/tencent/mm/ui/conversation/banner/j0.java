package com.tencent.mm.ui.conversation.banner;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public class j0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ k0 f194624d;

    public j0(k0 k0Var) {
        this.f194624d = k0Var;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/ui/conversation/banner/NetWarnBanner$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        k0 k0Var = this.f194624d;
        if (!x8.b1((Context) k0Var.f438412g.get(), k0Var.f194636w)) {
            Intent intent = new Intent();
            intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, ((Context) k0Var.f438412g.get()).getString(R.string.h7m));
            intent.putExtra("rawUrl", ((Context) k0Var.f438412g.get()).getString(R.string.h7h));
            intent.putExtra("showShare", false);
            oq4.l.j((Context) k0Var.f438412g.get(), "webview", ".ui.tools.WebViewUI", intent, null);
        }
        ie0.a.h(this, "com/tencent/mm/ui/conversation/banner/NetWarnBanner$5", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
