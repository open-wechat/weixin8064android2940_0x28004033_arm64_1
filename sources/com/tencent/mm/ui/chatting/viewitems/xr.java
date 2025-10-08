package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.thumbplayer.api.TPOptionalID;

/* loaded from: classes7.dex */
public class xr implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ zr f193069d;

    public xr(zr zrVar) {
        this.f193069d = zrVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        com.tencent.mm.modelbase.s1 s1VarE = nt0.n8.e();
        zr zrVar = this.f193069d;
        s1VarE.s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, zrVar.f193224t);
        zrVar.f193224t = null;
    }
}
