package com.tencent.mm.ipcinvoker.wx_extension;

import android.os.Parcel;
import android.os.SystemClock;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;

/* loaded from: classes6.dex */
public final class l0 implements com.tencent.mm.ipcinvoker.extension.a {
    @Override // com.tencent.mm.ipcinvoker.extension.a
    public boolean a(Object obj) {
        return obj instanceof com.tencent.mm.protobuf.f;
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public Object b(Parcel parcel) {
        byte[] bArrJ;
        String string = parcel.readString();
        if (TextUtils.isEmpty(string)) {
            return null;
        }
        String string2 = parcel.readString();
        if (TextUtils.isEmpty(string2)) {
            bArrJ = new byte[parcel.readInt()];
            parcel.readByteArray(bArrJ);
        } else {
            r4 r4Var = k0.f64436a;
            try {
                bArrJ = r4Var.j(string2);
                if (bArrJ == null) {
                    try {
                        m2.e("MicroMsg.XIPC.MMProtoBufTransfer", "readFromParcel, NULL bytes, gProtoBufXProcessStore[%s]", r4Var);
                        try {
                            r4Var.R(string2);
                            if (bArrJ != null && bArrJ.length >= 1048576) {
                                r4Var.V();
                            }
                        } catch (Throwable unused) {
                        }
                        return null;
                    } catch (Throwable th6) {
                        th = th6;
                        try {
                            m2.n("MicroMsg.XIPC.MMProtoBufTransfer", th, "readFromParcel", new Object[0]);
                            try {
                                r4Var.R(string2);
                                if (bArrJ != null && bArrJ.length >= 1048576) {
                                    r4Var.V();
                                }
                            } catch (Throwable unused2) {
                            }
                            return null;
                        } finally {
                            try {
                                r4Var.R(string2);
                                if (bArrJ != null && bArrJ.length >= 1048576) {
                                    r4Var.V();
                                }
                            } catch (Throwable unused3) {
                            }
                        }
                    }
                }
            } catch (Throwable th7) {
                th = th7;
                bArrJ = null;
            }
        }
        try {
            com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) hn5.b.i(string).c().f263458b;
            fVar.parseFrom(bArrJ);
            return fVar;
        } catch (Throwable th8) {
            m2.e("MicroMsg.XIPC.MMProtoBufTransfer", "readFromParcel, e = %s", th8);
            return null;
        }
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public void c(Object obj, Parcel parcel) {
        byte[] byteArray;
        if (obj == null) {
            parcel.writeString(null);
            return;
        }
        com.tencent.mm.protobuf.f fVar = (com.tencent.mm.protobuf.f) obj;
        parcel.writeString(fVar.getClass().getName());
        int i16 = 0;
        try {
            byteArray = fVar.toByteArray();
        } catch (Exception e16) {
            m2.e("MicroMsg.XIPC.MMProtoBufTransfer", "writeToParcel, e = %s", e16);
            byteArray = new byte[0];
        }
        r4 r4Var = k0.f64436a;
        if (byteArray.length > 102400 && r4Var != null) {
            try {
                long jT = r4Var.T();
                if (jT >= 20971520) {
                    m2.e("MicroMsg.XIPC.MMProtoBufTransfer", "mmkv totalSize[%d] too large, skip use mmkv", Long.valueOf(jT));
                } else {
                    String strK = ym5.l.k(new String[]{com.tencent.mm.app.z.f51272c, obj.getClass().getName(), obj.hashCode() + "", SystemClock.elapsedRealtimeNanos() + ""}, "$");
                    r4Var.D(strK, byteArray);
                    if (r4Var.f(strK)) {
                        parcel.writeString(strK);
                        i16 = 1;
                    }
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.XIPC.MMProtoBufTransfer", th6, "encode bytes to mmkv", new Object[i16]);
            }
        }
        if (i16 == 0) {
            parcel.writeString(null);
            parcel.writeInt(byteArray.length);
            parcel.writeByteArray(byteArray);
        }
    }

    @Override // com.tencent.mm.ipcinvoker.extension.a
    public String getName() {
        return "com.tencent.mm.ipcinvoker.wx_extension.MMProtoBufTransfer";
    }
}
