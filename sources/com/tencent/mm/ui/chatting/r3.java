package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.os.Looper;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class r3 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rn0.q f190082d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f190083e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Context f190084f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f190085g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f190086h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ boolean f190087i;

    public r3(rn0.q qVar, com.tencent.mm.pluginsdk.model.app.d dVar, Context context, String str, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        this.f190082d = qVar;
        this.f190083e = dVar;
        this.f190084f = context;
        this.f190085g = str;
        this.f190086h = i8Var;
        this.f190087i = z16;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.pluginsdk.model.app.d dVar;
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            if (!com.tencent.mm.sdk.platformtools.x8.K0(this.f190082d.f347503z) && (dVar = this.f190083e) != null) {
                dVar.field_status = 199L;
                dVar.field_offset = dVar.field_totalLen;
                com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
                com.tencent.mm.storage.i8 i8VarCh = sn0.g0.ch(dVar.field_msgInfoTalker, dVar.field_msgInfoId);
                i8VarCh.C1(3);
                ((com.tencent.mm.storage.k8) nt0.n8.b().v()).vb(i8VarCh.getMsgId(), i8VarCh, true);
            }
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new q3(this));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
