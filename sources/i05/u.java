package i05;

import com.tencent.mm.sdk.platformtools.d4;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes7.dex */
public class u implements d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f266059d;

    public u(v vVar) {
        this.f266059d = vVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        v vVar = this.f266059d;
        String string = vVar.f266062e.f194167p.getText().toString();
        if (!x8.K0(string)) {
            vVar.f266062e.f194166o.setVisible(x8.K0(string));
        }
        y yVar = vVar.f266062e.f194162h;
        if (!yVar.f266068q.equalsIgnoreCase(string)) {
            yVar.f266068q = string;
        }
        yVar.s();
        return false;
    }
}
