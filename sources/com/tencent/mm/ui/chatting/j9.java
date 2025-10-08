package com.tencent.mm.ui.chatting;

import android.os.Looper;
import java.io.ByteArrayOutputStream;
import java.util.HashSet;

/* loaded from: classes7.dex */
public class j9 implements dm.j {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f189651d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f189652e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ HashSet f189653f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Object f189654g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ d02.b f189655h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ q9 f189656i;

    public j9(q9 q9Var, com.tencent.mm.storage.i8 i8Var, String str, HashSet hashSet, Object obj, d02.b bVar) {
        this.f189656i = q9Var;
        this.f189651d = i8Var;
        this.f189652e = str;
        this.f189653f = hashSet;
        this.f189654g = obj;
        this.f189655h = bVar;
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String str, int i16, dm.f fVar, dm.g gVar, boolean z16) {
        boolean z17;
        String str2 = this.f189652e;
        com.tencent.mm.storage.i8 i8Var = this.f189651d;
        boolean z18 = true;
        if (i16 == 0 && gVar != null && gVar.field_retCode == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.FavMsgHandle", "oreh downloadTpUrl done msgId:%d, mediaId:%s, path:%s", Long.valueOf(i8Var.getMsgId()), str, str2);
            z17 = true;
        } else {
            z17 = false;
        }
        if (i16 == 0 && (gVar == null || gVar.field_retCode == 0)) {
            z18 = z17;
        } else {
            Object[] objArr = new Object[5];
            objArr[0] = Long.valueOf(i8Var.getMsgId());
            objArr[1] = str;
            objArr[2] = str2;
            objArr[3] = Integer.valueOf(i16);
            objArr[4] = Integer.valueOf(gVar == null ? 0 : gVar.field_retCode);
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.FavMsgHandle", "oreh downloadTpUrl error msgId:%d, mediaId:%s, path:%s, err:(%d,%d)", objArr);
        }
        if (!z18) {
            return 0;
        }
        HashSet hashSet = this.f189653f;
        hashSet.remove(str);
        if (hashSet.isEmpty()) {
            new com.tencent.mm.sdk.platformtools.q3(Looper.getMainLooper()).post(new i9(this));
        }
        return 0;
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return new byte[0];
    }
}
