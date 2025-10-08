package tp3;

import com.tencent.mm.autogen.mmdata.rpt.ErrorMsgInfoStruct;
import com.tencent.mm.modelbase.j1;
import com.tencent.mm.modelbase.n1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;

/* loaded from: classes7.dex */
public final class w implements j1 {

    /* renamed from: d, reason: collision with root package name */
    public static Integer f366493d;

    /* renamed from: e, reason: collision with root package name */
    public static String f366494e;

    @Override // com.tencent.mm.modelbase.j1
    public void onSceneEnd(int i16, int i17, String str, n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            try {
                int iH = rg0.j1.b().h();
                String strK = rg0.j1.b().k();
                m2.j("MicroMsg.SwitchAccountOnSceneEnd", "onSceneEnd() called errMsg = " + str + ", scene = " + n1Var + " uin:" + iH + " username:" + strK, null);
                if (f366493d != null) {
                    ErrorMsgInfoStruct errorMsgInfoStruct = new ErrorMsgInfoStruct();
                    errorMsgInfoStruct.f53339e = 2877L;
                    errorMsgInfoStruct.f53343i = iH;
                    errorMsgInfoStruct.f53344j = f366493d != null ? r7.intValue() : 0L;
                    errorMsgInfoStruct.r(strK);
                    errorMsgInfoStruct.s(f366494e);
                    errorMsgInfoStruct.t(z.f182620e);
                    errorMsgInfoStruct.o();
                    errorMsgInfoStruct.k();
                }
                f366493d = Integer.valueOf(iH);
                f366494e = strK;
            } catch (Throwable th6) {
                m2.n("MicroMsg.SwitchAccountOnSceneEnd", th6, "onSceneEnd err", new Object[0]);
            }
        }
    }
}
