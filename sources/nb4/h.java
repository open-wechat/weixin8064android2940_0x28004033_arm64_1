package nb4;

import android.graphics.Rect;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;

/* loaded from: classes13.dex */
public final class h extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ i f309674d;

    /* renamed from: e */
    public final /* synthetic */ t f309675e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h(i iVar, t tVar) {
        super(0);
        this.f309674d = iVar;
        this.f309675e = tVar;
    }

    @Override // di5.a
    public Object invoke() {
        i iVar = this.f309674d;
        int i16 = iVar.f309691p;
        r rVar = iVar.f309680e;
        int i17 = iVar.f309692q;
        int i18 = iVar.f309677b;
        int i19 = iVar.f309676a;
        if (i16 <= 0 || i17 <= 0) {
            rVar.b(i19, i18);
        } else {
            rVar.b(i16, i17);
        }
        iVar.f309681f = new rm0.b(0, 0, iVar.f309676a, iVar.f309677b, 1, 4);
        m2.j("MicroMsg.VLogDirector", iVar.hashCode() + " setVLogSurface, updateDrawViewSize:[" + i19 + ", " + i18 + ']', null);
        rm0.b bVar = iVar.f309681f;
        if (bVar != null) {
            bVar.u(i19, i18);
        }
        int i26 = iVar.f309691p;
        if (i26 <= 0 || i17 <= 0) {
            m2.j("MicroMsg.VLogDirector", iVar.hashCode() + " setVLogSurface, update texture and draw size:[" + i19 + ", " + i18 + ']', null);
            rm0.b bVar2 = iVar.f309681f;
            if (bVar2 != null) {
                bVar2.w(i19, i18);
            }
        } else {
            m2.j("MicroMsg.VLogDirector", iVar.hashCode() + " setVLogSurface, update texture size from texture:[" + i26 + ", " + i17 + ']', null);
            rm0.b bVar3 = iVar.f309681f;
            if (bVar3 != null) {
                bVar3.w(i26, i17);
            }
        }
        rm0.b bVar4 = iVar.f309681f;
        if (bVar4 != null) {
            bVar4.Z = 3553;
        }
        if (bVar4 != null) {
            lm0.c cVar = this.f309675e.f309735c;
            bVar4.D = cVar != null ? cVar.f298746e : -1;
        }
        Rect rect = iVar.f309693r;
        if (rect != null && bVar4 != null) {
            bVar4.f346947q = rect;
        }
        if (bVar4 != null) {
            bVar4.f346948r = new g(iVar);
        }
        return f0.f319900a;
    }
}
