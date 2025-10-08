package ni;

import com.tencent.matrix.trace.core.AppMethodBeat;

/* loaded from: classes11.dex */
public class a implements qi.d {
    @Override // qi.d
    public void b(String str, long j16, long j17) {
        AppMethodBeat.dispatchEnd();
    }

    @Override // qi.d
    public void c(String str) {
        AppMethodBeat.dispatchBegin();
    }

    @Override // qi.d
    public boolean isValid() {
        return AppMethodBeat.status >= 1;
    }
}
