package com.tencent.mm.plugin.textstatus.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.FragmentActivity;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public final class nb implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextStatusHistoryUI f164201d;

    public nb(TextStatusHistoryUI textStatusHistoryUI) {
        this.f164201d = textStatusHistoryUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        Bundle bundle;
        Intent intent;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$3$onLoadMoreEnd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent2 = new Intent();
        TextStatusHistoryUI textStatusHistoryUI = this.f164201d;
        FragmentActivity activity = textStatusHistoryUI.getActivity();
        if (activity == null || (intent = activity.getIntent()) == null || (bundle = intent.getExtras()) == null) {
            bundle = new Bundle();
        }
        Intent intentPutExtras = intent2.putExtras(bundle);
        kotlin.jvm.internal.o.f(intentPutExtras, "putExtras(...)");
        intentPutExtras.putExtra("story_only", true);
        oq4.l.j(textStatusHistoryUI.getContext(), "", "com.tencent.mm.ui.AlbumUI", intentPutExtras, null);
        f64.o.f(f64.o.f226133a, 15L, null, null, 0L, null, 0L, 62, null);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusHistoryUI$initView$3$onLoadMoreEnd$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
