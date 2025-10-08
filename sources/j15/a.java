package j15;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.rc;
import oh5.f0;

/* loaded from: classes9.dex */
public final class a extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f276075d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar) {
        super(0);
        this.f276075d = cVar;
    }

    @Override // di5.a
    public Object invoke() {
        oh5.o oVar;
        m2.j("MicroMsg.HalfScreenActivityHelper", "showHalfScreenDirectly() onDismiss called", null);
        if (t45.a.f361449d) {
            oVar = new oh5.o(Integer.valueOf(t45.a.f361446a), t45.a.f361447b, Integer.valueOf(t45.a.f361448c));
            t45.a.f361446a = 0;
            t45.a.f361447b = null;
            t45.a.f361448c = -1;
            t45.a.f361449d = false;
        } else {
            oVar = null;
        }
        if (oVar != null) {
            StringBuilder sb6 = new StringBuilder("showHalfScreenDirectly() onActivityResult called code:");
            Number number = (Number) oVar.f319915d;
            sb6.append(number.intValue());
            sb6.append(" callback is null:");
            c cVar = this.f276075d;
            sb6.append(cVar.f276078a.f276080b == null);
            sb6.append(" requestCode:");
            d dVar = cVar.f276078a;
            sb6.append(dVar.f276082d.s());
            m2.j("MicroMsg.HalfScreenActivityHelper", sb6.toString(), null);
            int iS = dVar.f276082d.s();
            Object obj = oVar.f319916e;
            if (iS != -1) {
                Context context = dVar.f276079a;
                MMActivity mMActivity = context instanceof MMActivity ? (MMActivity) context : null;
                if (mMActivity != null) {
                    mMActivity.triggerActivityResult(((Number) oVar.f319917f).intValue(), number.intValue(), (Intent) obj);
                }
            }
            rc rcVar = dVar.f276080b;
            if (rcVar != null) {
                rcVar.a(number.intValue(), (Intent) obj);
            }
        }
        return f0.f319900a;
    }
}
