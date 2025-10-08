package gl;

import wq4.i72;
import wq4.r82;
import wq4.v82;

/* loaded from: classes2.dex */
public final class dd extends r4 {
    public static final ht4.e0 U2 = x3.initAutoDBInfo(dd.class);
    public static final String V2 = "metion_Index";

    public boolean D0() {
        r82 r82Var = this.field_aggregatedContacts;
        return (r82Var == null || r82Var.getInteger(1) == 0) ? false : true;
    }

    public int E0() {
        r82 r82Var = this.field_aggregatedContacts;
        if (r82Var != null) {
            return r82Var.getInteger(1);
        }
        return 0;
    }

    public final void F0(boolean z16) {
        if (z16) {
            this.field_extFlag |= 32;
        } else {
            this.field_extFlag &= -33;
        }
    }

    public final String M() {
        String string;
        String string2;
        com.tencent.mm.protobuf.g byteString;
        v82 v82Var = this.field_extInfo;
        if (v82Var == null || (string = v82Var.getString(0)) == null) {
            string = "";
        }
        if (kotlin.jvm.internal.o.b(string, "music")) {
            v82 v82Var2 = this.field_extInfo;
            if (v82Var2 == null || (byteString = v82Var2.getByteString(2)) == null) {
                return "";
            }
            byte[] bArr = byteString.f181696a;
            kotlin.jvm.internal.o.f(bArr, "getBytes(...)");
            try {
                i72 i72Var = new i72();
                i72Var.parseFrom(bArr);
                string2 = i72Var.getString(8);
            } catch (Exception unused) {
                string2 = null;
            }
            if (string2 == null) {
                return "";
            }
        } else {
            string2 = this.field_thumbUrl;
            if (string2 == null) {
                return "";
            }
        }
        return string2;
    }

    @Override // gl.x3, ht4.f0
    public ht4.e0 getDBInfo() {
        return U2;
    }

    public final boolean y0() {
        int i16 = this.field_extFlag;
        return (i16 & 2) > 0 || (i16 & 1) > 0;
    }
}
