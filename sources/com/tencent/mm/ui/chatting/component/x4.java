package com.tencent.mm.ui.chatting.component;

import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class x4 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f188324d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.i8 f188325e;

    /* renamed from: f */
    public final /* synthetic */ HashSet f188326f;

    /* renamed from: g */
    public final /* synthetic */ c5 f188327g;

    public x4(c5 c5Var, com.tencent.mm.pluginsdk.model.app.d dVar, com.tencent.mm.storage.i8 i8Var, HashSet hashSet) {
        this.f188327g = c5Var;
        this.f188324d = dVar;
        this.f188325e = i8Var;
        this.f188326f = hashSet;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f188324d;
        if (i16 == 0 && fVar != null) {
            dVar.field_offset = fVar.field_finishedLength;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
        }
        c5 c5Var = this.f188327g;
        HashSet hashSet = this.f188326f;
        com.tencent.mm.storage.i8 i8Var = this.f188325e;
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadTpFileAndFav success msgID:%d", Long.valueOf(i8Var.getMsgId()));
            dVar.field_status = 199L;
            dVar.field_offset = dVar.field_totalLen;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
            i8Var.C1(3);
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(i8Var.getMsgId(), i8Var);
            hashSet.remove(Long.valueOf(i8Var.getMsgId()));
            c5Var.a(hashSet);
        }
        if (i16 != 0 || (gVar != null && gVar.field_retCode != 0)) {
            Object[] objArr = new Object[3];
            objArr[0] = Long.valueOf(i8Var.getMsgId());
            objArr[1] = Integer.valueOf(i16);
            objArr[2] = Integer.valueOf(gVar == null ? 0 : gVar.field_retCode);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingMoreBtnBarHelper", "oreh downloadTpFileAndFav success msgID:%d, error(%d,%d)", objArr);
            hashSet.remove(Long.valueOf(i8Var.getMsgId()));
            c5Var.a(hashSet);
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
