package com.tencent.mm.plugin.traceroute.ui;

import android.content.Intent;
import android.view.View;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.sdk.platformtools.k2;
import java.util.ArrayList;
import vr.v1;

/* loaded from: classes.dex */
public class k implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ NetworkDiagnoseIntroUI f165352d;

    public k(NetworkDiagnoseIntroUI networkDiagnoseIntroUI) {
        this.f165352d = networkDiagnoseIntroUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        NetworkDiagnoseIntroUI networkDiagnoseIntroUI = this.f165352d;
        intent.putExtra(FFmpegMetadataRetriever.METADATA_KEY_TITLE, networkDiagnoseIntroUI.getString(R.string.hlr));
        intent.putExtra("rawUrl", networkDiagnoseIntroUI.getString(R.string.k4f, k2.d(), k2.e()));
        intent.putExtra("showShare", false);
        ((ur.d) ((v1) n0.c(v1.class))).f375172d.z(intent, networkDiagnoseIntroUI.getContext());
        ie0.a.h(this, "com/tencent/mm/plugin/traceroute/ui/NetworkDiagnoseIntroUI$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
