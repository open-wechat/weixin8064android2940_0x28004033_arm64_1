package p003if;

import com.tencent.mm.plugin.appbrand.jsapi.media.n;
import com.tencent.mm.plugin.appbrand.jsapi.media.u1;
import com.tencent.mm.sdk.platformtools.m2;
import h81.h;
import java.util.concurrent.atomic.AtomicBoolean;
import m71.e;
import ze.f;

/* loaded from: classes8.dex */
public class o implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f269710d;

    /* renamed from: e */
    public final /* synthetic */ f f269711e;

    public o(f fVar, int i16) {
        this.f269711e = fVar;
        this.f269710d = i16;
    }

    @Override // java.lang.Runnable
    public void run() {
        f fVar = this.f269711e;
        String strB = fVar.B();
        int i16 = this.f269710d;
        m2.j(strB, "handleWebViewBackground, type:%s, autoPauseIfNative:%s, autoPauseIfNavigate:%s, isRuntimeInBackground:%s, isPlayingWhenEnterBackground:%s", Integer.valueOf(i16), Boolean.valueOf(fVar.Q), Boolean.valueOf(fVar.P), Boolean.valueOf(fVar.T), fVar.U);
        u1 u1VarI1 = n.f77090e.i1(fVar.P, fVar.Q);
        m2.j(fVar.B(), "handleWebViewBackground, autoPauseStrategy: %s", u1VarI1);
        f fVar2 = fVar.f269659s;
        if (!u1VarI1.a(fVar2 == null ? null : fVar2.l(), h.c(i16))) {
            AtomicBoolean atomicBoolean = fVar.U;
            if (atomicBoolean != null && atomicBoolean.get()) {
                m2.j(fVar.B(), "handleWebViewBackground, video not auto pause, try resume, type:%s", Integer.valueOf(i16));
                fVar.K(false, true);
                return;
            }
            m2.j(fVar.B(), "handleWebViewBackground, video not auto pause, ignore resume, type:%s", Integer.valueOf(i16));
            e eVar = fVar.f269646h;
            if (eVar != null && fVar.f269675z && fVar.U == null) {
                boolean zIsPlaying = eVar.isPlaying();
                fVar.U = new AtomicBoolean(zIsPlaying);
                m2.j(fVar.B(), "handleWebViewBackground runnable, video playing state when enter background:%s", Boolean.valueOf(zIsPlaying));
                return;
            }
            return;
        }
        e eVar2 = fVar.f269646h;
        if (eVar2 != null && fVar.f269675z && fVar.U == null) {
            boolean zIsPlaying2 = eVar2.isPlaying();
            fVar.U = new AtomicBoolean(zIsPlaying2);
            m2.j(fVar.B(), "handleWebViewBackground runnable, video playing state when enter background:%s", Boolean.valueOf(zIsPlaying2));
            if (fVar.I1 && 1 != i16 && fVar.s()) {
                m2.j(fVar.B(), "handleWebViewBackground runnable, background play audio is enabled, do not pause", null);
            } else if (fVar.B1.a(fVar.f269659s)) {
                m2.j(fVar.B(), "handleWebViewBackground runnable, i am pip player, do not pause", null);
            } else {
                fVar.J(false);
            }
        }
    }
}
