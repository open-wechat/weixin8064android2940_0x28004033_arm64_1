package com.tencent.mm.ui.chatting;

import android.os.Looper;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class p9 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f189841d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ d02.b f189842e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ Object f189843f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ q9 f189844g;

    public p9(q9 q9Var, com.tencent.mm.pluginsdk.model.app.d dVar, d02.b bVar, Object obj) {
        this.f189844g = q9Var;
        this.f189841d = dVar;
        this.f189842e = bVar;
        this.f189843f = obj;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.pluginsdk.model.app.d dVar = this.f189841d;
        if (i16 == 0 && fVar != null) {
            dVar.field_offset = fVar.field_finishedLength;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
        }
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            dVar.field_status = 199L;
            dVar.field_offset = dVar.field_totalLen;
            com.tencent.mm.pluginsdk.model.app.l5.aa().update(dVar, new String[0]);
            d02.b bVar = this.f189842e;
            bVar.f207338d.C1(3);
            ((com.tencent.mm.storage.k8) nt0.n8.b().v()).sb(bVar.f207338d.getMsgId(), bVar.f207338d);
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new o9(this));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
