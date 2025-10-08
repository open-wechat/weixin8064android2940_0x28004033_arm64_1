package e45;

import android.graphics.BitmapFactory;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.i8;
import com.tencent.mm.vfs.w6;

/* loaded from: classes7.dex */
public final class b extends i10.i {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    @Override // i10.i
    public cn.a J3() {
        return new dx4.b();
    }

    @Override // i10.i
    public String K3() {
        String xml;
        bn4.b bVarK = ((dx4.b) O3()).k();
        return (bVarK == null || (xml = bVarK.toXml()) == null) ? "" : xml;
    }

    /* JADX WARN: Removed duplicated region for block: B:84:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:85:0x00d9  */
    /* JADX WARN: Removed duplicated region for block: B:88:0x00e7  */
    @Override // i10.i
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean S3(y25.c r11) {
        /*
            Method dump skipped, instructions count: 288
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: e45.b.S3(y25.c):boolean");
    }

    @Override // i10.i
    public void V3(String toUser) throws Throwable {
        kotlin.jvm.internal.o.g(toUser, "toUser");
        i8 i8VarQ3 = Q3();
        rn0.q qVarN3 = N3();
        if (qVarN3 != null) {
            byte[] bArrO = null;
            if (i8VarQ3 != null && i8VarQ3.I0() != null && !kotlin.jvm.internal.o.b(i8VarQ3.I0(), "")) {
                bv4.m mVarC = bv4.n0.c(p53.t0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                try {
                    bArrO = w6.O(p53.t0.P7((p53.t0) mVarC, i8VarQ3, i8VarQ3.I0(), false, 4, null), 0, -1);
                    if (!W3(bArrO)) {
                        return;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.ForwardAppBrandUIC", e16, "processAppMessageTransfer send to user: %s, exception", da5.f.f209631o);
                }
            }
            rn0.a aVar = (rn0.a) qVarN3.x(rn0.a.class);
            if (aVar == null) {
                aVar = new rn0.a();
            }
            aVar.K = false;
            aVar.P = pz4.x0.b(i8VarQ3);
            qVarN3.f(aVar);
            ((ww.w0) rn0.d1.a()).aa(qVarN3, qVarN3.f347415d, qVarN3.G, toUser, "", bArrO, true);
        }
    }

    public final boolean W3(byte[] bArr) {
        m2.j("MicroMsg.ForwardAppBrandUIC", "isImage called, data[0-4]:[%d,%d,%d,%d,%d]", Byte.valueOf(bArr[0]), Byte.valueOf(bArr[1]), Byte.valueOf(bArr[2]), Byte.valueOf(bArr[3]), Byte.valueOf(bArr[4]));
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = true;
        com.tencent.mm.graphics.e.b(bArr, 0, bArr.length, options);
        return options.outWidth >= 0 && options.outHeight >= 0;
    }
}
