package n24;

import com.tencent.mm.sdk.platformtools.d4;

/* loaded from: classes7.dex */
public class a implements d4 {

    /* renamed from: d */
    public final /* synthetic */ c f308379d;

    public a(c cVar, int i16) {
        this.f308379d = cVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        c cVar = this.f308379d;
        if (cVar.f308397m) {
            return false;
        }
        cVar.f(b.GET, null);
        return false;
    }
}
