package com.tencent.mm.ui.chatting.component;

import android.graphics.Bitmap;
import java.io.ByteArrayOutputStream;

/* loaded from: classes7.dex */
public class n2 implements d30.y {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ String f187805a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ com.tencent.mm.storage.i8 f187806b;

    public n2(o2 o2Var, String str, com.tencent.mm.storage.i8 i8Var) {
        this.f187805a = str;
        this.f187806b = i8Var;
    }

    @Override // d30.y
    public void a(Bitmap bitmap, byte[] bArr) {
        com.tencent.mm.storage.i8 i8Var = this.f187806b;
        Object[] objArr = new Object[2];
        objArr[0] = this.f187805a;
        Object objValueOf = "null";
        objArr[1] = bitmap == null ? "null" : Integer.valueOf(bitmap.getByteCount());
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "downloadCoverImg callBack cover:%s, result:%s", objArr);
        if (bitmap == null || bitmap.isRecycled()) {
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "downloadCoverImg result is not null", null);
        try {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
            bitmap.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
            byte[] byteArray = byteArrayOutputStream.toByteArray();
            Object[] objArr2 = new Object[1];
            if (byteArray != null) {
                objValueOf = Integer.valueOf(byteArray.length);
            }
            objArr2[0] = objValueOf;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "downloadCoverImg bytes\uff1a%s", objArr2);
            if (byteArray == null || byteArray.length <= 0) {
                return;
            }
            String strB = com.tencent.mm.pluginsdk.model.app.t0.B(i8Var, byteArray, false, Bitmap.CompressFormat.PNG, false);
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", "downloadCoverImg thumbData path:" + strB, null);
            if (com.tencent.mm.sdk.platformtools.x8.K0(strB)) {
                return;
            }
            ((cs.g) ((ds.n0) bv4.n0.c(ds.n0.class))).da(String.valueOf(i8Var.P0()), strB);
        } catch (Exception e16) {
            com.tencent.mm.sdk.platformtools.m2.n("MicroMsg.ChattingUI.ChattingBizHalfScreenComponent", e16, "", new Object[0]);
        }
    }
}
