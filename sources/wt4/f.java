package wt4;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.accessibility.base.MMBaseAccessibilityConfig;
import com.tencent.mm.accessibility.uitl.IdUtil;
import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import xc3.p;
import xc3.r;

/* loaded from: classes6.dex */
public final class f extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f417237d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(View view) {
        super(1);
        this.f417237d = view;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xc3.q qVarA;
        MMBaseAccessibilityConfig it = (MMBaseAccessibilityConfig) obj;
        View view = this.f417237d;
        o.g(it, "it");
        try {
            qVarA = i.a(i.f417241a, view, it);
        } catch (Throwable th6) {
            m2.n("MicroMsg.Acc.NASC", th6, "throw in view(%s)", IdUtil.INSTANCE.getName(view.getId()));
        }
        if (qVarA == null) {
            return Boolean.FALSE;
        }
        p pVar = qVarA.f422375a;
        if (!p.f422362f.a(pVar)) {
            return Boolean.FALSE;
        }
        String strH = pVar.h();
        r rVar = r.INSTANCE;
        rVar.m7(strH, "<" + pVar + '>');
        MotionEvent motionEventObtain = MotionEvent.obtain(0L, 0L, 1, 0.0f, 0.0f, 65535);
        rVar.Fg(strH, motionEventObtain, true);
        rVar.G9(strH);
        yo3.l.INSTANCE.m6(540999732, strH, qVarA);
        motionEventObtain.recycle();
        return Boolean.FALSE;
    }
}
