package om0;

import android.view.Surface;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class d extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ k f320693d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(k kVar) {
        super(0);
        this.f320693d = kVar;
    }

    @Override // di5.a
    public Object invoke() {
        k kVar = this.f320693d;
        m2.j(kVar.f320727b, kVar.hashCode() + " do release resources", null);
        pm0.c.o(kVar.f320726a, false, 1, null);
        Surface surface = kVar.f320732g;
        if (surface != null) {
            surface.release();
        }
        um0.h hVar = kVar.f320730e;
        if (hVar != null) {
            um0.i.f374260a.s(hVar);
        }
        kVar.f320729d.removeCallbacksAndMessages(null);
        kVar.f320728c.quitSafely();
        return oh5.f0.f319900a;
    }
}
