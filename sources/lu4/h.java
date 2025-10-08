package lu4;

import android.content.Context;
import android.view.View;
import bv4.n0;
import com.tencent.mm.plugin.thumbplayer.view.ThumbPlayerVideoView;
import java.util.List;

/* loaded from: classes3.dex */
public final /* synthetic */ class h extends kotlin.jvm.internal.m implements di5.l {
    public h(Object obj) {
        super(1, obj, g.class, "getPlayer", "getPlayer(Landroid/content/Context;)Landroid/view/View;", 0);
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        Context p06 = (Context) obj;
        kotlin.jvm.internal.o.g(p06, "p0");
        g gVar = (g) this.receiver;
        gVar.getClass();
        if (gVar.f300777m == null) {
            List list = g.f300770p;
            if (list.size() > 0) {
                gVar.f300777m = (d74.d) eo.l.a(list);
            }
            if (gVar.f300777m == null) {
                bv4.m mVarC = n0.c(oa0.t.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                gVar.f300777m = new ThumbPlayerVideoView(p06, null, 0);
                list.size();
            }
        }
        us4.i.d(gVar.f300776i, null, new e(gVar, null), 1, null);
        Object obj2 = gVar.f300777m;
        kotlin.jvm.internal.o.d(obj2);
        return (View) obj2;
    }
}
