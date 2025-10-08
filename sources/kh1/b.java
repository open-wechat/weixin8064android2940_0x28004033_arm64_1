package kh1;

import android.os.ParcelFileDescriptor;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z2;
import java.io.FileOutputStream;
import java.io.InputStream;
import java.io.OutputStream;
import org.json.JSONObject;

/* loaded from: classes7.dex */
public final class b {
    public b(kotlin.jvm.internal.i iVar) {
    }

    public final boolean a(String backupPath, i fileOps) {
        kotlin.jvm.internal.o.g(backupPath, "backupPath");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        boolean zB = fileOps.b(backupPath, ".wechat-deviceId");
        m2.j("DeviceMeta", "[checkMetaExist] backupPath=" + backupPath + ", isExist=" + zB, null);
        return zB;
    }

    public final c b(byte[] bArr) {
        String str = new String(bArr, wk5.c.f393260a);
        try {
            JSONObject jSONObject = new JSONObject(str);
            if (jSONObject.has("digest") && jSONObject.has("data")) {
                String string = jSONObject.getString("data");
                String string2 = jSONObject.getString("digest");
                String strA = z2.a("wechat-microMsg" + string);
                if (!kotlin.jvm.internal.o.b(string2, strA)) {
                    m2.s("DeviceMeta", "Device meta file is corruption. md5=" + strA + ", md5FromFile=" + string2, null);
                    return null;
                }
                JSONObject jSONObject2 = new JSONObject(string);
                String string3 = jSONObject2.getString("deviceId");
                kotlin.jvm.internal.o.d(string3);
                if (string3.length() == 0) {
                    throw new RuntimeException("DeviceId must not be null.");
                }
                String strOptString = jSONObject2.optString("accessMode", "SAF");
                kotlin.jvm.internal.o.f(strOptString, "optString(...)");
                return new c(string3, strOptString);
            }
            m2.s("DeviceMeta", "Device meta file is corruption. Fail to find data or digest", null);
            return null;
        } catch (Throwable th6) {
            m2.n("DeviceMeta", th6, "Parse device meta info failed! content=".concat(str), new Object[0]);
            return null;
        }
    }

    public final c c(String backupPath, i fileOps) {
        c cVarB;
        InputStream inputStreamC;
        kotlin.jvm.internal.o.g(backupPath, "backupPath");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        m2.j("DeviceMeta", "Try to read deviceId from uri=".concat(backupPath), null);
        try {
            inputStreamC = fileOps.c(backupPath, ".wechat-deviceId");
        } catch (Exception e16) {
            m2.n("DeviceMeta", e16, "An error occurs while reading meta", new Object[0]);
        }
        if (inputStreamC != null) {
            try {
                byte[] bArrC = ai5.a.c(inputStreamC);
                m2.j("DeviceMeta", "len of bytes = " + bArrC.length, null);
                cVarB = c.f289462c.b(bArrC);
                ai5.b.a(inputStreamC, null);
            } finally {
            }
        } else {
            cVarB = null;
        }
        m2.j("DeviceMeta", "deviceMeta = " + cVarB, null);
        return cVarB;
    }

    public final boolean d(ih1.d device, i fileOps) {
        kotlin.jvm.internal.o.g(device, "device");
        kotlin.jvm.internal.o.g(fileOps, "fileOps");
        c cVarC = c(device.f270025e, fileOps);
        m2.j("DeviceMeta", "[writeMetaToPath] origin meta = " + cVarC, null);
        OutputStream outputStreamD = fileOps.d(device.f270025e, ".wechat-deviceId");
        if (outputStreamD == null) {
            return false;
        }
        try {
            c cVar = new c(device.f270021a, fileOps.a(cVarC != null ? cVarC.f289464b : null));
            outputStreamD.write(c.a(cVar));
            if (outputStreamD instanceof ParcelFileDescriptor.AutoCloseOutputStream) {
                ((ParcelFileDescriptor.AutoCloseOutputStream) outputStreamD).getFD().sync();
            } else if (outputStreamD instanceof FileOutputStream) {
                ((FileOutputStream) outputStreamD).getFD().sync();
            }
            m2.j("DeviceMeta", "Save device meta successful. meta=" + cVar, null);
            ai5.b.a(outputStreamD, null);
            return true;
        } catch (Throwable th6) {
            try {
                throw th6;
            } catch (Throwable th7) {
                ai5.b.a(outputStreamD, th6);
                throw th7;
            }
        }
    }
}
