package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.content.res.Resources;
import android.widget.ImageView;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import wq4.q84;

/* loaded from: classes4.dex */
public class i0 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArtistHeader f158740d;

    public i0(ArtistHeader artistHeader) {
        this.f158740d = artistHeader;
    }

    @Override // java.lang.Runnable
    public void run() throws Resources.NotFoundException, NumberFormatException {
        SnsMethodCalculate.markStartTimeMs("run", "com.tencent.mm.plugin.sns.ui.ArtistHeader$2");
        com.tencent.mm.plugin.sns.model.i1 i1VarNa = com.tencent.mm.plugin.sns.model.l4.Na();
        ArtistHeader artistHeader = this.f158740d;
        q84 q84Var = ArtistHeader.b(artistHeader).f398065h.f398912d;
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        ImageView imageView = artistHeader.f156470g;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        SnsMethodCalculate.markStartTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        Context context = artistHeader.f156473m;
        SnsMethodCalculate.markEndTimeMs("access$600", "com.tencent.mm.plugin.sns.ui.ArtistHeader");
        i1VarNa.o(q84Var, imageView, context.hashCode(), true, com.tencent.mm.storage.w6.f183865k, false, "", new h0(this));
        SnsMethodCalculate.markEndTimeMs("run", "com.tencent.mm.plugin.sns.ui.ArtistHeader$2");
    }
}
