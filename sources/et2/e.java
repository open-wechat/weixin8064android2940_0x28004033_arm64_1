package et2;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import java.lang.ref.WeakReference;
import oh5.f0;

/* loaded from: classes.dex */
public final class e extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public static final e f223842d = new e();

    public e() {
        super(1);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        long jLongValue = ((Number) obj).longValue();
        if (vs4.c.a() && jLongValue != n.f223866w) {
            WeakReference weakReference = n.f223867x;
            if (weakReference == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            Context context = (Context) weakReference.get();
            int i16 = c4.f198366n;
            b4 b4Var = new b4(context);
            b4Var.f198353c = "DEBUG:Maas EventType Update " + jLongValue;
            b4Var.c();
        }
        m2.j("MicroMsg.MJTemplateHandleNew", "onTipsEntranceEventTypeUpdate from " + n.f223866w + " to " + jLongValue, null);
        n.f223866w = jLongValue;
        return f0.f319900a;
    }
}
