package q24;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class t implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ w f332717d;

    public t(w wVar) {
        this.f332717d = wVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        q qVarC;
        w wVar = this.f332717d;
        String str = wVar.f332725d;
        if (str != null && (qVarC = r.c(str)) != null && qVarC.field_status == 1) {
            qVarC.field_status = 2;
            qVarC.U = 64;
            r.f(qVarC);
        }
        l.da().c();
        String str2 = wVar.f332725d;
        return false;
    }
}
