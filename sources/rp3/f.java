package rp3;

import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.DoFavoriteEvent;
import com.tencent.mm.pluginsdk.model.x1;
import com.tencent.mm.pluginsdk.model.y1;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import oh5.f0;
import vz1.d4;

/* loaded from: classes3.dex */
public final class f extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f347698d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(y yVar) {
        super(1);
        this.f347698d = yVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        String it = (String) obj;
        kotlin.jvm.internal.o.g(it, "it");
        DoFavoriteEvent doFavoriteEvent = new DoFavoriteEvent();
        ((y1) ((d4) n0.c(d4.class))).getClass();
        x1.g(doFavoriteEvent, 6, it);
        doFavoriteEvent.f51437g.f212569m = 44;
        doFavoriteEvent.e();
        m2.j("MicroMsg.ColorfulSelfQRCodeDialogHelper", "[fav] path:%s", it);
        co.a.makeText(a3.f181960a, this.f347698d.f347718a.getResources().getString(R.string.c9o), 1).show();
        return f0.f319900a;
    }
}
