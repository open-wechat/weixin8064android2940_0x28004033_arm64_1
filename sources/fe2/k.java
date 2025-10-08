package fe2;

import org.json.JSONObject;

/* loaded from: classes3.dex */
public final class k implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228127d;

    public k(l5 l5Var) {
        this.f228127d = l5Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        l5 startUIC;
        l5 l5Var = this.f228127d;
        td2.c cVar = l5Var.f389183c;
        if (cVar != null) {
            JSONObject fullSEIData = cVar != null ? cVar.getFullSEIData() : null;
            td2.c cVar2 = l5Var.f389183c;
            JSONObject currentMicData = cVar2 != null ? cVar2.getCurrentMicData() : null;
            td2.c cVar3 = l5Var.f389183c;
            cVar.notifySEIMicUserChange(fullSEIData, currentMicData, cVar3 != null ? cVar3.getAnchorSEIMsg() : null, true, null);
        }
        td2.c cVar4 = l5Var.f389183c;
        if (cVar4 == null || (startUIC = cVar4.getStartUIC()) == null) {
            return;
        }
        l5.o(startUIC, null, false, 3, null);
    }
}
