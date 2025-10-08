package com.tencent.mm.ui.chatting.viewitems;

import android.content.Intent;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class u1 implements dm.j {

    /* renamed from: d */
    public final /* synthetic */ nx4.c f192763d;

    /* renamed from: e */
    public final /* synthetic */ Intent f192764e;

    /* renamed from: f */
    public final /* synthetic */ com.tencent.mm.storage.i8 f192765f;

    /* renamed from: g */
    public final /* synthetic */ int f192766g;

    /* renamed from: h */
    public final /* synthetic */ oq4.g f192767h;

    /* renamed from: i */
    public final /* synthetic */ com.tencent.mm.pluginsdk.model.app.d f192768i;

    public u1(nx4.c cVar, Intent intent, com.tencent.mm.storage.i8 i8Var, int i16, oq4.g gVar, com.tencent.mm.pluginsdk.model.app.d dVar) {
        this.f192763d = cVar;
        this.f192764e = intent;
        this.f192765f = i8Var;
        this.f192766g = i16;
        this.f192767h = gVar;
        this.f192768i = dVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        com.tencent.mm.pluginsdk.model.app.d dVar;
        Object[] objArr = new Object[7];
        objArr[0] = str;
        objArr[1] = Integer.valueOf(i16);
        objArr[2] = fVar;
        objArr[3] = gVar;
        objArr[4] = Boolean.valueOf(fVar != null);
        objArr[5] = Boolean.valueOf(gVar != null);
        objArr[6] = Boolean.valueOf(z16);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMessageUtil", "summerbig cdnCallback mediaId:%s startRet:%d proginfo:[%s] res:[%s], progressing[%b], finish[%b], onlyCheckExist[%b]", objArr);
        if (gVar != null) {
            if (gVar.field_exist_whencheck) {
                this.f192763d.X(this.f192764e, this.f192766g, this.f192767h);
            } else if (this.f192765f.C2() || ((dVar = this.f192768i) != null && com.tencent.mm.ui.chatting.component.w3.b(this.f192765f, dVar.field_fileFullPath))) {
                ((rd5.t0) rd5.t0.f344539d).B(new s1(this));
            } else {
                ((rd5.t0) rd5.t0.f344539d).B(new t1(this));
            }
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
