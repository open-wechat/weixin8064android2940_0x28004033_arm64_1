package se1;

import com.tencent.mm.modelbase.h3;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.modelbase.o;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes8.dex */
public final class a implements h3 {

    /* renamed from: d */
    public static final a f354985d = new a();

    @Override // com.tencent.mm.modelbase.h3
    public final int callback(int i16, int i17, String str, o oVar, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            return 0;
        }
        m2.e("MicroMsg.WMPFVoip.CgiUpdateWmpfCallInVoipRoomStatus", "onResp, errType = %d, errCode = %d, errMsg = %s", Integer.valueOf(i16), Integer.valueOf(i17), str);
        return 0;
    }
}
