package com.tencent.mm.pluginsdk.ui;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class t0 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ u0 f180876d;

    /* renamed from: e */
    public final /* synthetic */ v0 f180877e;

    /* renamed from: f */
    public final /* synthetic */ int f180878f;

    public t0(u0 u0Var, v0 v0Var, int i16) {
        this.f180876d = u0Var;
        this.f180877e = v0Var;
        this.f180878f = i16;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        androidx.recyclerview.widget.c2 adapter;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        u0 u0Var = this.f180876d;
        u0Var.getClass();
        StringBuilder sb6 = new StringBuilder("remove() called with: data = ");
        v0 data = this.f180877e;
        sb6.append(data);
        sb6.append(", position = ");
        int i16 = this.f180878f;
        sb6.append(i16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FilePreviewItemConvert", sb6.toString(), null);
        q0 q0Var = u0Var.f181554e;
        if (q0Var != null) {
            kotlin.jvm.internal.o.g(data, "data");
            int i17 = FileSelectorPreviewUI.f179468n;
            FileSelectorPreviewUI fileSelectorPreviewUI = ((w0) q0Var).f181572a;
            fileSelectorPreviewUI.getClass();
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FileSelectorPreviewUI", "remove() called with: data = " + data + ", position = " + i16, null);
            nt0.k2.d().c("KEY_DARA_CENTER_FILE_SELECTOR_SELECTED_FILE_LIST", true).i("INTENT_KEY_DATA_LIST", fileSelectorPreviewUI.f179472h);
            fileSelectorPreviewUI.f179472h.remove(data);
            WxRecyclerView wxRecyclerView = fileSelectorPreviewUI.f179469e;
            if (wxRecyclerView != null && (adapter = wxRecyclerView.getAdapter()) != null) {
                adapter.notifyDataSetChanged();
            }
            TextView textView = fileSelectorPreviewUI.f179470f;
            if (textView != null) {
                textView.setVisibility(x8.L0(fileSelectorPreviewUI.f179472h) ? 0 : 8);
            }
            fileSelectorPreviewUI.L6();
            if (x8.L0(fileSelectorPreviewUI.f179472h)) {
                fileSelectorPreviewUI.finish();
            }
        }
        ie0.a.h(this, "com/tencent/mm/pluginsdk/ui/FilePreviewItemConvert$onBindViewHolder$3", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
