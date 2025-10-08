package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class qr implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192204d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f192205e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.q f192206f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ wr f192207g;

    public qr(wr wrVar, com.tencent.mm.storage.i8 i8Var, String str, com.tencent.mm.ui.chatting.adapter.q qVar) {
        this.f192207g = wrVar;
        this.f192204d = i8Var;
        this.f192205e = str;
        this.f192206f = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        nt0.x7.c();
        nt0.d8 d8VarC = nt0.x7.c();
        com.tencent.mm.storage.i8 i8Var = this.f192204d;
        long msgId = i8Var.getMsgId();
        boolean zContains = ((ArrayList) ((q24.l) d8VarC).f332702g).contains(Long.valueOf(msgId));
        wr wrVar = this.f192207g;
        if (!zContains && i16 == 0 && i17 == 0 && ((oh3.l0) n1Var).O().equals(this.f192205e)) {
            com.tencent.mm.storage.i8 i8VarP1 = com.tencent.mm.storage.i8.P1(i8Var);
            i8VarP1.m1(i8Var.Q0());
            i8VarP1.setMsgId(-1L);
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) wrVar.f192999s.f315255c.a(hx4.e2.class))).l0().i(this.f192206f.getAdapterPosition(), i8VarP1);
        }
        nt0.n8.e().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, wrVar.f193000t);
        wrVar.f193000t = null;
    }
}
