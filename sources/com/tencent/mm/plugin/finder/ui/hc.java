package com.tencent.mm.plugin.finder.ui;

import android.content.res.Resources;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.FinderFeedUiActionEvent;

/* loaded from: classes9.dex */
public final class hc implements sf2.k5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ pc f121640a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f121641b;

    public hc(pc pcVar, String str) {
        this.f121640a = pcVar;
        this.f121641b = str;
    }

    @Override // sf2.k5
    public void a(String coverUrl, int i16, int i17, String str) throws Resources.NotFoundException {
        kotlin.jvm.internal.o.g(coverUrl, "coverUrl");
        pc pcVar = this.f121640a;
        qp2.f fVar = pcVar.f121920b;
        if (fVar != null) {
            fVar.b();
        }
        String str2 = this.f121641b;
        if (str2 == null) {
            str2 = "";
        }
        pcVar.getClass();
        FinderFeedUiActionEvent finderFeedUiActionEvent = new FinderFeedUiActionEvent();
        dl.hb hbVar = finderFeedUiActionEvent.f51623g;
        hbVar.f213017b = 50000;
        hbVar.f213021f = str2;
        hbVar.f213020e = i16;
        finderFeedUiActionEvent.e();
        if (i17 == 0) {
            ah0.v.V(gc.f121611d);
            tw4.u7.h(pcVar.f121919a, pcVar.b(R.string.eon));
            return;
        }
        if (i17 != -5000 || com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            str = pcVar.b(R.string.f9c);
        } else {
            kotlin.jvm.internal.o.d(str);
        }
        tw4.u7.g(pcVar.f121919a, str);
    }
}
