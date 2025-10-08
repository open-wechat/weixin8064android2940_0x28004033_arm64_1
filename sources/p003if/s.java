package p003if;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.concurrent.atomic.AtomicBoolean;

/* loaded from: classes8.dex */
public class s implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f269721d;

    public s(f fVar) {
        this.f269721d = fVar;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269721d;
        fVar.T = true;
        if (fVar.U == null) {
            boolean zG = fVar.G();
            fVar.U = new AtomicBoolean(zG);
            m2.j(fVar.B(), "onRuntimeEnterBackground, abandonFocus", null);
            fVar.f269671x1.a();
            m2.j(fVar.B(), "onRuntimeEnterBackground, isPlayingWhenEnterBackground:%s", Boolean.valueOf(zG));
            if (fVar.I1 && fVar.s()) {
                m2.j(fVar.B(), "onRuntimeEnterBackground, background play audio is enabled", null);
            } else {
                fVar.J(false);
            }
        }
    }
}
