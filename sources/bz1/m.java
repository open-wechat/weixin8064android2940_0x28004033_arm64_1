package bz1;

import android.database.Cursor;
import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.feature.avatar.w;
import com.tencent.mm.modelavatar.b1;
import com.tencent.mm.plugin.ext.key.AESUtil;
import com.tencent.mm.plugin.ext.provider.ExtControlProviderSearchContact;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.storage.k8;
import java.io.ByteArrayOutputStream;
import nt0.n8;
import rt.a0;

/* loaded from: classes9.dex */
public class m implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ Cursor f18714d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ xo4.b f18715e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ ExtControlProviderSearchContact f18716f;

    public m(ExtControlProviderSearchContact extControlProviderSearchContact, Cursor cursor, xo4.b bVar) {
        this.f18716f = extControlProviderSearchContact;
        this.f18714d = cursor;
        this.f18715e = bVar;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r7v0 */
    /* JADX WARN: Type inference failed for: r7v3, types: [com.tencent.mm.modelavatar.e, java.lang.Object[]] */
    /* JADX WARN: Type inference failed for: r7v9 */
    @Override // java.lang.Runnable
    public void run() {
        ByteArrayOutputStream byteArrayOutputStream;
        byte[] byteArray;
        char c16;
        Cursor cursor = this.f18714d;
        ExtControlProviderSearchContact extControlProviderSearchContact = this.f18716f;
        extControlProviderSearchContact.getClass();
        xu4.e eVar = new xu4.e(ExtControlProviderSearchContact.f94377p);
        ?? r76 = 0;
        try {
            if (cursor.moveToFirst()) {
                int i16 = 0;
                while (true) {
                    int i17 = 1;
                    i16++;
                    d3 d3Var = new d3();
                    d3Var.convertFrom(cursor);
                    if (!d3.E4(d3Var.h1())) {
                        ((w) ((a0) n0.c(a0.class))).getClass();
                        Bitmap bitmapF = b1.aa().f(d3Var.h1(), true, 0, r76);
                        if (bitmapF != null) {
                            byteArrayOutputStream = new ByteArrayOutputStream();
                            bitmapF.compress(Bitmap.CompressFormat.PNG, 100, byteArrayOutputStream);
                        } else {
                            m2.s("MicroMsg.ExtControlProviderSearchContact", "get useravatar is null", r76);
                            byteArrayOutputStream = r76;
                        }
                        i8[] i8VarArrZ6 = ((k8) n8.b().v()).z6(d3Var.h1(), 1);
                        if (i8VarArrZ6 == null || i8VarArrZ6.length != 1) {
                            m2.s("MicroMsg.ExtControlProviderSearchContact", "get msginfo failed", null);
                            Object[] objArr = new Object[6];
                            objArr[0] = AESUtil.b((int) d3Var.f61774x2);
                            objArr[1] = d3Var.l2();
                            if (byteArrayOutputStream == null) {
                                c16 = 2;
                                byteArray = null;
                            } else {
                                byteArray = byteArrayOutputStream.toByteArray();
                                c16 = 2;
                            }
                            objArr[c16] = byteArray;
                            objArr[3] = "";
                            objArr[4] = "0";
                            objArr[5] = 0;
                            eVar.a(objArr);
                        } else {
                            Object[] objArr2 = new Object[6];
                            objArr2[0] = AESUtil.b((int) d3Var.f61774x2);
                            objArr2[1] = d3Var.l2();
                            objArr2[2] = byteArrayOutputStream == null ? null : byteArrayOutputStream.toByteArray();
                            objArr2[3] = i8VarArrZ6[0].getType() == 1 ? i8VarArrZ6[0].j() : "";
                            objArr2[4] = AESUtil.b(i8VarArrZ6[0].getMsgId());
                            i8 i8Var = i8VarArrZ6[0];
                            if (i8Var.getType() == 34) {
                                i17 = 2;
                            } else if (i8Var.getType() != 1) {
                                i17 = 3;
                            }
                            objArr2[5] = Integer.valueOf(i17);
                            eVar.a(objArr2);
                        }
                    }
                    if (!cursor.moveToNext() || i16 >= 15) {
                        break;
                    } else {
                        r76 = 0;
                    }
                }
            }
            cursor.close();
        } catch (Exception e16) {
            m2.e("MicroMsg.ExtControlProviderSearchContact", e16.getMessage(), null);
            m2.n("MicroMsg.ExtControlProviderSearchContact", e16, "", new Object[0]);
            if (cursor != null) {
                cursor.close();
            }
            eVar.close();
            eVar = null;
        }
        extControlProviderSearchContact.f94379o = eVar;
        this.f18715e.a();
    }
}
