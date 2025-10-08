package com.tencent.mm.ui.chatting.viewitems;

import com.tencent.thumbplayer.api.TPOptionalID;
import java.util.ArrayList;

/* loaded from: classes7.dex */
public class as implements com.tencent.mm.modelbase.u0 {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190616d;

    /* renamed from: e */
    public final /* synthetic */ String f190617e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.ui.chatting.adapter.q f190618f;

    /* renamed from: g */
    public final /* synthetic */ cs f190619g;

    public as(cs csVar, com.tencent.mm.storage.i8 i8Var, String str, com.tencent.mm.ui.chatting.adapter.q qVar) {
        this.f190619g = csVar;
        this.f190616d = i8Var;
        this.f190617e = str;
        this.f190618f = qVar;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        n1Var.getType();
        nt0.x7.c();
        nt0.d8 d8VarC = nt0.x7.c();
        com.tencent.mm.storage.i8 i8Var = this.f190616d;
        long msgId = i8Var.getMsgId();
        boolean zContains = ((ArrayList) ((q24.l) d8VarC).f332702g).contains(Long.valueOf(msgId));
        cs csVar = this.f190619g;
        if (!zContains && i16 == 0 && i17 == 0 && ((oh3.l0) n1Var).O().equals(this.f190617e)) {
            ((com.tencent.mm.ui.chatting.component.vk) ((hx4.e2) csVar.f190771s.f315255c.a(hx4.e2.class))).l0().j(this.f190618f.getAdapterPosition(), i8Var);
        }
        nt0.n8.e().s(TPOptionalID.OPTION_ID_BEFORE_BOOL_VIDEO_ENABLE_MEDIA_CODEC_RELEASE_OUTPUT_BUFFER_WITH_TIMESTAMP, csVar.f190772t);
        csVar.f190772t = null;
    }
}
