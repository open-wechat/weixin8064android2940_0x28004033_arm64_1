package x01;

import android.content.Context;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.AiWeixinGpsInfoStruct;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.sdk.platformtools.x8;

@cv4.b
/* loaded from: classes8.dex */
public class m extends bv4.w {

    /* renamed from: d */
    public long f419138d = 0;

    /* renamed from: e */
    public boolean f419139e = false;

    /* renamed from: f */
    public AiWeixinGpsInfoStruct f419140f = null;

    public static m aa() {
        return (m) n0.c(m.class);
    }

    @Override // bv4.w
    public void onCreate(Context context) {
        a11.b bVarAa = a11.b.aa();
        bVarAa.requireAccountInitialized();
        r4 r4VarA = bVarAa.f426d.a();
        String string = r4VarA != null ? r4VarA.getString("last_gps_info", "") : "";
        if (x8.K0(string)) {
            this.f419140f = new AiWeixinGpsInfoStruct();
        } else {
            this.f419140f = new AiWeixinGpsInfoStruct(string);
        }
    }
}
