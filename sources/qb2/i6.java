package qb2;

import android.content.Context;
import com.tencent.mm.view.MMPAGView;
import java.util.HashMap;
import org.libpag.PAGFile;
import x52.nl;

/* loaded from: classes3.dex */
public final class i6 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f334485d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i6(String str) {
        super(1);
        this.f334485d = str;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        PAGFile pagFile = (PAGFile) obj;
        kotlin.jvm.internal.o.g(pagFile, "pagFile");
        HashMap map = w6.f335076n;
        String str = this.f334485d;
        Long l16 = (Long) map.get(str);
        if (l16 == null) {
            l16 = 0L;
        }
        if (0 == l16.longValue()) {
            Context context = com.tencent.mm.sdk.platformtools.a3.f181960a;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            MMPAGView mMPAGView = new MMPAGView(context);
            s65.k2 k2Var = s65.k2.f352543a;
            s65.i2[] i2VarArr = s65.i2.f352507d;
            mMPAGView.o(nl.f420402a.a(s65.x5.O1));
            mMPAGView.setComposition(pagFile);
            map.put(str, Long.valueOf(mMPAGView.c()));
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderLiveGiftLoader", "[syncPagFromLiveMsg] giftFullPagDurationMap: giftId = " + str + ", duration = " + map.get(str), null);
        }
        return oh5.f0.f319900a;
    }
}
