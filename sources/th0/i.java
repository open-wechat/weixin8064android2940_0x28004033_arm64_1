package th0;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.Iterator;
import lc0.y;
import oh5.f0;
import wm4.k4;
import wm4.l0;

/* loaded from: classes3.dex */
public final class i extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f364383d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f364384e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f364385f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(q qVar, int i16, String str) {
        super(0);
        this.f364383d = qVar;
        this.f364384e = i16;
        this.f364385f = str;
    }

    @Override // di5.a
    public Object invoke() {
        Object next;
        l0 l0Var = (l0) this.f364383d.L1;
        l0Var.getClass();
        String message = this.f364385f;
        kotlin.jvm.internal.o.g(message, "message");
        StringBuilder sb6 = new StringBuilder("#setAnimationMessageToWeVision gestureId=");
        int i16 = this.f364384e;
        sb6.append(i16);
        sb6.append(" message=");
        sb6.append(message);
        m2.j("FinderLiveGestureRenderEffect", sb6.toString(), null);
        Iterator it = l0Var.f393846e.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((Number) ((oh5.o) next).f319916e).intValue() == i16) {
                break;
            }
        }
        oh5.o oVar = (oh5.o) next;
        if (oVar == null) {
            m2.e("FinderLiveGestureRenderEffect", "#setAnimationMessageToWeVision gestureId=" + i16 + " not match", null);
        } else {
            y yVar = l0Var.f393843b;
            if (yVar != null) {
                ((k4) yVar).H(((Number) oVar.f319915d).longValue(), message, 0);
            }
        }
        return f0.f319900a;
    }
}
