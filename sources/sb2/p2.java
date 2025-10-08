package sb2;

import android.content.Context;
import android.graphics.drawable.Drawable;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import java.util.List;
import qb2.fd;

/* loaded from: classes3.dex */
public abstract class p2 extends r62.h {

    /* renamed from: i */
    public final oh5.g f354559i;

    /* renamed from: j */
    public final oh5.g f354560j;

    /* renamed from: k */
    public final oh5.g f354561k;

    /* renamed from: l */
    public final oh5.g f354562l;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p2(r62.a liveContext) {
        super(liveContext);
        kotlin.jvm.internal.o.g(liveContext, "liveContext");
        this.f354559i = oh5.h.a(m2.f354536d);
        this.f354560j = oh5.h.a(k2.f354509d);
        this.f354561k = oh5.h.a(l2.f354520d);
        this.f354562l = oh5.h.a(new j2(this));
    }

    public static /* synthetic */ void r(p2 p2Var, fd fdVar, Context context, od2.b2 b2Var, String str, List list, int i16, Object obj) throws Exception {
        if (obj != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onBindSysMsg");
        }
        if ((i16 & 16) != 0) {
            list = null;
        }
        p2Var.q(fdVar, context, b2Var, str, list);
    }

    @Override // r62.h
    public void c(Context context, od2.b2 holder, fd msg, int i16) throws Exception {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(holder, "holder");
        kotlin.jvm.internal.o.g(msg, "msg");
        r(this, msg, context, holder, msg.j(), null, 16, null);
    }

    public final ud2.v p() {
        Drawable drawableA = ud2.u.a(ud2.v.f372356f, f(), 0.0f, 0.0f, 6, null);
        String strF = f();
        int i16 = ud2.w.f372360i;
        float f16 = ud2.w.f372362k;
        return new ud2.v(drawableA, new ud2.w(strF, f16, f16, a3.f181960a.getResources().getColor(R.color.BW_100_Alpha_0_3), ud2.w.f372360i, a3.f181960a.getResources().getColor(R.color.ab0), ud2.w.f372361j, 0.0f, 128, null));
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:240:0x024b  */
    /* JADX WARN: Removed duplicated region for block: B:255:0x02cd  */
    /* JADX WARN: Removed duplicated region for block: B:258:0x02eb  */
    /* JADX WARN: Removed duplicated region for block: B:259:0x02ef  */
    /* JADX WARN: Removed duplicated region for block: B:262:0x02fe  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0343  */
    /* JADX WARN: Removed duplicated region for block: B:297:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Type inference failed for: r9v15, types: [android.view.View$OnClickListener, kotlin.coroutines.Continuation] */
    /* JADX WARN: Type inference failed for: r9v16 */
    /* JADX WARN: Type inference failed for: r9v17 */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(qb2.fd r40, android.content.Context r41, od2.b2 r42, java.lang.String r43, java.util.List r44) throws java.lang.Exception {
        /*
            Method dump skipped, instructions count: 921
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: sb2.p2.q(qb2.fd, android.content.Context, od2.b2, java.lang.String, java.util.List):void");
    }
}
