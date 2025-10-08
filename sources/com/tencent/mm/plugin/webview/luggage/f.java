package com.tencent.mm.plugin.webview.luggage;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;

/* loaded from: classes.dex */
public class f implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ DownloadProgressImageView f172174d;

    public f(DownloadProgressImageView downloadProgressImageView) {
        this.f172174d = downloadProgressImageView;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/webview/luggage/DownloadProgressImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        intent.putExtra("view_task", true);
        intent.putExtra("from_scene", 3);
        ((ss1.q) ((ts1.s) bv4.n0.c(ts1.s.class))).sa(this.f172174d.getContext(), intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/webview/luggage/DownloadProgressImageView$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
