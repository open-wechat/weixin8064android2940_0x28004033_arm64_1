package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes7.dex */
public class rr implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f192316d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ wr f192317e;

    public rr(wr wrVar, com.tencent.mm.pluginsdk.model.app.d dVar) {
        this.f192317e = wrVar;
        this.f192316d = dVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        if (((oh3.l0) n1Var).O().equals(this.f192316d.field_mediaSvrId)) {
            com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
            wr wrVar = this.f192317e;
            s1VarE.s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, wrVar.f193000t);
            wrVar.f193000t = null;
        }
    }
}
