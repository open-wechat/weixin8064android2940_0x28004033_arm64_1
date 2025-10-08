package ni;

import com.tencent.matrix.trace.core.AppMethodBeat;

/* loaded from: classes11.dex */
public class b implements Runnable {
    @Override // java.lang.Runnable
    public void run() {
        AppMethodBeat.realRelease();
    }
}
