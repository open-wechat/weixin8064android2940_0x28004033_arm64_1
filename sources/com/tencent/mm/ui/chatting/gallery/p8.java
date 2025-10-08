package com.tencent.mm.ui.chatting.gallery;

import com.tencent.mm.autogen.mmdata.rpt.TPVideoPlayReportStruct;

/* loaded from: classes4.dex */
public final class p8 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TPVideoPlayReportStruct f189250d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ aw0.t2 f189251e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p8(TPVideoPlayReportStruct tPVideoPlayReportStruct, aw0.t2 t2Var) {
        super(1);
        this.f189250d = tPVideoPlayReportStruct;
        this.f189251e = t2Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        dm.n it = (dm.n) obj;
        kotlin.jvm.internal.o.g(it, "it");
        String str = it.field_fileId;
        TPVideoPlayReportStruct tPVideoPlayReportStruct = this.f189250d;
        tPVideoPlayReportStruct.f58129f = tPVideoPlayReportStruct.b("FileId", str, true);
        tPVideoPlayReportStruct.f58130g = tPVideoPlayReportStruct.b("MediaId", it.field_mediaId, true);
        tPVideoPlayReportStruct.f58144u = it.f214969v;
        int i16 = this.f189251e.I;
        tPVideoPlayReportStruct.f58145v = i16;
        int i17 = it.M1;
        tPVideoPlayReportStruct.f58146w = i17 <= 0 ? 1L : ((float) i16) < (((float) i17) / 100.0f) * ((float) it.f214979x1) ? 2L : 3L;
        tPVideoPlayReportStruct.f58131h = it.field_totalLen;
        return oh5.f0.f319900a;
    }
}
