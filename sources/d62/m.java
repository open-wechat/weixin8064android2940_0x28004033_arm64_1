package d62;

import android.view.MotionEvent;
import com.tencent.mm.plugin.finder.live.plugin.nr;
import oh5.f0;

/* loaded from: classes3.dex */
public final class m extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ q f208373d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m(q qVar) {
        super(1);
        this.f208373d = qVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        MotionEvent motionEvent = (MotionEvent) obj;
        nr nrVar = (nr) this.f208373d.W0(nr.class);
        if (nrVar != null) {
            nrVar.f107623u.dispatchTouchEvent(motionEvent);
        }
        return f0.f319900a;
    }
}
