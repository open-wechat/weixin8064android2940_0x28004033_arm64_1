package gq0;

import com.tencent.maas.base.MJID;
import com.tencent.mm.mj_publisher.finder.movie_composing.panel.text.subviews.SetContentDescView;
import java.util.Iterator;
import ph5.n0;

/* loaded from: classes6.dex */
public final class s implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ SetContentDescView f255344d;

    /* renamed from: e */
    public final /* synthetic */ oq0.p f255345e;

    /* renamed from: f */
    public final /* synthetic */ MJID f255346f;

    public s(SetContentDescView setContentDescView, oq0.p pVar, MJID mjid) {
        this.f255344d = setContentDescView;
        this.f255345e = pVar;
        this.f255346f = mjid;
    }

    @Override // java.lang.Runnable
    public final void run() {
        Object next;
        SetContentDescView setContentDescView = this.f255344d;
        Iterator it = setContentDescView.getSegmentAdapter().f347609d.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            } else {
                next = it.next();
                if (kotlin.jvm.internal.o.b(((gp0.n) next).f255126a, this.f255346f)) {
                    break;
                }
            }
        }
        gp0.n nVar = (gp0.n) next;
        int iA0 = n0.a0(setContentDescView.getSegmentAdapter().f347609d, nVar);
        if (iA0 == -1 || nVar == null) {
            return;
        }
        setContentDescView.getSegmentAdapter().v(iA0, gp0.n.a(nVar, null, this.f255345e, 0, false, false, 29, null));
    }
}
