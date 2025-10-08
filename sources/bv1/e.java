package bv1;

import av1.g;
import com.tencent.mm.sdk.platformtools.m2;
import cv1.m;
import gw0.u;
import java.util.List;
import kotlin.jvm.internal.o;
import wk5.n0;

/* loaded from: classes10.dex */
public final class e implements u {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f18234a;

    public e(f fVar) {
        this.f18234a = fVar;
    }

    @Override // gw0.b
    public void a(String[] strArr, List list) {
        if (strArr != null) {
            if (!(strArr.length == 0)) {
                if (strArr[0].length() > 0) {
                    String strSubstring = strArr[0];
                    f fVar = this.f18234a;
                    fVar.getClass();
                    m2.j("MicroMsg.VoiceInput", "onRes " + strSubstring, null);
                    int iM = n0.M(strSubstring, "\u3002", 0, false, 6, null);
                    if (iM >= 0) {
                        strSubstring = strSubstring.substring(0, iM);
                        o.f(strSubstring, "substring(...)");
                    }
                    d dVar = fVar.f18236a;
                    if (dVar != null) {
                        m2.j("MicroMsg.CapturePresenter", "onRes ".concat(strSubstring), null);
                        ((av1.f) dVar).f9540a.f9549i = strSubstring;
                    }
                }
            }
        }
    }

    @Override // gw0.b
    public void b(List list) {
    }

    @Override // gw0.b
    public void c(String str, boolean z16, boolean z17) {
    }

    @Override // gw0.b
    public void d() {
    }

    @Override // gw0.b
    public void e(int i16) {
        f fVar = this.f18234a;
        fVar.getClass();
        m2.j("MicroMsg.VoiceInput", "onRecognizeFinish", null);
        d dVar = fVar.f18236a;
        if (dVar != null) {
            m2.j("MicroMsg.CapturePresenter", "onRecognizeFinish voice finish called", null);
            g gVar = ((av1.f) dVar).f9540a;
            if (!gVar.f9548h) {
                ((m) gVar.f9543c).e(gVar.f9549i);
            }
            gVar.f9548h = true;
        }
    }

    @Override // gw0.b
    public void f(int i16, int i17, int i18, long j16) {
        this.f18234a.getClass();
        m2.s("MicroMsg.VoiceInput", "onError " + i17 + ' ' + i18 + ' ' + i16 + ' ' + j16, null);
    }

    @Override // gw0.b
    public void g() {
        this.f18234a.getClass();
        m2.j("MicroMsg.VoiceInput", "onRecordFin", null);
    }
}
