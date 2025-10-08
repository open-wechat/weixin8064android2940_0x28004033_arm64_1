package y62;

import kotlin.coroutines.Continuation;
import org.json.JSONException;

/* loaded from: classes3.dex */
public final class hc implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ tc f430816d;

    public hc(tc tcVar) {
        this.f430816d = tcVar;
    }

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) throws JSONException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        tc tcVar = this.f430816d;
        boolean zI3 = tcVar.I3();
        boolean zW4 = ((zd2.v0) tcVar.business(zd2.v0.class)).W4();
        com.tencent.mm.sdk.platformtools.m2.j(tcVar.f431785m, "observeCommentDanmakuSwitch landscape:" + zI3 + ", liveStart:" + zW4 + ", enable:" + zBooleanValue + '!', null);
        if (zI3 && zW4) {
            tcVar.P3("enableCommentFloatMsg");
        }
        return oh5.f0.f319900a;
    }
}
