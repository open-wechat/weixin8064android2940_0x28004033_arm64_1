package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes13.dex */
public final class oa implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ TextStatusEditPhotoPluginLayout f164219d;

    public oa(TextStatusEditPhotoPluginLayout textStatusEditPhotoPluginLayout) {
        this.f164219d = textStatusEditPhotoPluginLayout;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout$loadCurrentPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        int i16 = TextStatusEditPhotoPluginLayout.H;
        this.f164219d.getBackToRecordPlugin().onClick(view);
        ie0.a.h(this, "com/tencent/mm/plugin/textstatus/ui/TextStatusEditPhotoPluginLayout$loadCurrentPage$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
