package y62;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class jc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tc f431007d;

    public jc(tc tcVar) {
        this.f431007d = tcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        tc tcVar = this.f431007d;
        boolean zI3 = tcVar.I3();
        boolean zW4 = ((zd2.v0) tcVar.business(zd2.v0.class)).W4();
        com.tencent.mm.sdk.platformtools.m2.j(tcVar.f431785m, "observeCommentFloatMsgSwitch liveStart:" + zW4 + ", landsscape:" + zI3 + ", enable:" + zBooleanValue + '!', null);
        if (zI3 && zW4) {
            if (((zd2.b2) tcVar.business(zd2.b2.class)).D3(zI3)) {
                tc.N3(tcVar, zd2.w1.f444293e);
            } else {
                tc.N3(tcVar, zd2.w1.f444292d);
            }
        }
        return oh5.f0.f319900a;
    }
}
