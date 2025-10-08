package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.ProgressBar;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import java.util.ArrayList;
import wq4.q84;

/* loaded from: classes4.dex */
public class g0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Context f158600d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ ArtistHeader f158601e;

    public g0(ArtistHeader artistHeader, Context context) {
        this.f158601e = artistHeader;
        this.f158600d = context;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws Resources.NotFoundException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1");
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/sns/ui/ArtistHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        ArtistHeader artistHeader = this.f158601e;
        if (ArtistHeader.a(artistHeader) != null && ArtistHeader.a(artistHeader).isShowing()) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ArtistHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1");
            return;
        }
        if (ArtistHeader.b(artistHeader) == null) {
            ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ArtistHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1");
            return;
        }
        View viewInflate = LayoutInflater.from(artistHeader.getContext()).inflate(R.layout.d3s, (ViewGroup) null);
        com.tencent.mm.ui.widget.dialog.h2 h2Var = new com.tencent.mm.ui.widget.dialog.h2(artistHeader.getContext(), R.style.f50313wc);
        SnsMethodCalculate.markStartTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        artistHeader.f156469f = h2Var;
        SnsMethodCalculate.markEndTimeMs("access$002", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        viewInflate.setOnClickListener(new e0(this));
        ArtistHeader.a(artistHeader).setCanceledOnTouchOutside(true);
        ArtistHeader.a(artistHeader).setContentView(viewInflate);
        ArtistHeader.a(artistHeader).show();
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.gxg);
        SnsMethodCalculate.markStartTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        artistHeader.f156470g = imageView;
        SnsMethodCalculate.markEndTimeMs("access$202", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        ProgressBar progressBar = (ProgressBar) viewInflate.findViewById(R.id.gxh);
        SnsMethodCalculate.markStartTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        artistHeader.f156471h = progressBar;
        SnsMethodCalculate.markEndTimeMs("access$302", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        View viewFindViewById = viewInflate.findViewById(R.id.gxi);
        SnsMethodCalculate.markStartTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        artistHeader.f156472i = viewFindViewById;
        SnsMethodCalculate.markEndTimeMs("access$402", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        q84 q84Var = ArtistHeader.b(artistHeader).f398065h.f398912d;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        ImageView imageView2 = artistHeader.f156470g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        i1VarNa.o(q84Var, imageView2, this.f158600d.hashCode(), true, com.tencent.mm.storage.w6.f183865k, false, "", new f0(this));
        ie0.a.h(this, "com/tencent/mm/plugin/sns/ui/ArtistHeader$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
        SnsMethodCalculate.markEndTimeMs("onClick", "com.tencent.mm.plugin.sns.ui.ArtistHeader$1");
    }
}
