package gc1;

import com.tencent.mm.sdk.platformtools.x8;
import ht4.i0;
import ht4.l0;

/* loaded from: classes4.dex */
public final class b extends l0 {

    /* renamed from: d, reason: collision with root package name */
    public static final String[] f237242d = {l0.getCreateSQLs(a.f237241d, "AppBrandCommonKVBinaryData")};

    public b(i0 i0Var) {
        super(i0Var, a.f237241d, "AppBrandCommonKVBinaryData", null);
    }

    public byte[] G0(String str) {
        if (x8.K0(str)) {
            return null;
        }
        a aVar = new a();
        aVar.field_key = str;
        if (super.get(aVar, new String[0])) {
            return aVar.field_value;
        }
        return null;
    }

    public void O0(String str, byte[] bArr) {
        if (x8.K0(str)) {
            return;
        }
        a aVar = new a();
        aVar.field_key = str;
        aVar.field_value = bArr;
        super.replace(aVar);
    }

    public void x0(String str) {
        a aVar = new a();
        aVar.field_key = str;
        aVar.field_value = new byte[0];
        super.replace(aVar);
    }
}
