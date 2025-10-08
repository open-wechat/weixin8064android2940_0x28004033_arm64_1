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
public final class g extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View f417238d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ MotionEvent f417239e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g(View view, MotionEvent motionEvent) {
        super(1);
        this.f417238d = view;
        this.f417239e = motionEvent;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        xc3.q qVarA;
        MMBaseAccessibilityConfig it = (MMBaseAccessibilityConfig) obj;
        MotionEvent motionEvent = this.f417239e;
        View view = this.f417238d;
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
        String str = "<" + pVar + '>';
        int action = motionEvent.getAction();
        r rVar = r.INSTANCE;
        if (action == 0) {
            rVar.m7(strH, str);
        } else if (action == 1) {
            rVar.r2(strH, motionEvent);
            rVar.G9(strH);
            yo3.l.INSTANCE.m6(540999731, strH, qVarA);
        }
        return Boolean.FALSE;
    }
}
