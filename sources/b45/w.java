package b45;

import kotlin.coroutines.Continuation;

/* loaded from: classes7.dex */
public final class w implements kotlinx.coroutines.flow.k {

    /* renamed from: d, reason: collision with root package name */
    public static final w f12419d = new w();

    @Override // kotlinx.coroutines.flow.k
    public Object emit(Object obj, Continuation continuation) {
        i73.m mVar = (i73.m) obj;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AppMsg.FileSendLogic", "sendFile event:" + mVar, null);
        int iOrdinal = mVar.f268052a.ordinal();
        i73.k kVar = mVar.f268053b;
        if (iOrdinal == 2) {
            com.tencent.mm.ui.report.a.f196447a.a(mVar.f268057f, 1, ((i73.c) kVar).j());
        } else if (iOrdinal == 3) {
            com.tencent.mm.ui.report.a.f196447a.a(mVar.f268057f, 2, ((i73.c) kVar).j());
        } else if (iOrdinal == 6) {
            com.tencent.mm.ui.report.a.f196447a.a(mVar.f268057f, 3, ((i73.c) kVar).j());
        }
        return oh5.f0.f319900a;
    }
}
