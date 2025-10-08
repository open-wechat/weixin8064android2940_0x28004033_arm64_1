package y62;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class rc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tc f431623d;

    public rc(tc tcVar) {
        this.f431623d = tcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        tc tcVar = this.f431623d;
        boolean zW4 = ((zd2.v0) tcVar.business(zd2.v0.class)).W4();
        String str = tcVar.f431785m;
        com.tencent.mm.sdk.platformtools.m2.j(str, "observePrivilegeFloatMsgSwitch liveStart:" + zW4 + ", customerEnableDanmakuFlow:" + zBooleanValue + '!', null);
        if (zW4) {
            zd2.q1 q1VarE3 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
            if (q1VarE3 != null && zBooleanValue == q1VarE3.f444009b) {
                com.tencent.mm.sdk.platformtools.m2.j(str, "updateCommentConfig but newCustomPrivilegeFloatMsgSwitch:" + zBooleanValue + " same with old value", null);
            } else {
                zd2.q1 q1VarE32 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
                if (q1VarE32 != null) {
                    q1VarE32.f444009b = ((zd2.b2) tcVar.business(zd2.b2.class)).G3() && zBooleanValue;
                }
                com.tencent.mm.sdk.platformtools.m2.j(str, "update custom privilege float msg switch baseConfig:" + ((zd2.b2) tcVar.business(zd2.b2.class)).E3(), null);
                zd2.q1 q1VarE33 = ((zd2.b2) tcVar.business(zd2.b2.class)).E3();
                if (q1VarE33 != null) {
                    tc.Q3(tcVar, q1VarE33, false, 2, null);
                }
            }
        }
        return oh5.f0.f319900a;
    }
}
