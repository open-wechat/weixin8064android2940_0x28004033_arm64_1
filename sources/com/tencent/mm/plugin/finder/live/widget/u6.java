package com.tencent.mm.plugin.finder.live.widget;

import android.view.MenuItem;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes3.dex */
public final class u6 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v6 f113289d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ qb2.ee f113290e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f113291f;

    public u6(v6 v6Var, qb2.ee eeVar, int i16) {
        this.f113289d = v6Var;
        this.f113290e = eeVar;
        this.f113291f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        v6 v6Var = this.f113289d;
        if (itemId == v6Var.K) {
            v6Var.f113401t1.a();
            k72.f fVar = v6Var.I;
            int i17 = this.f113291f;
            fVar.getClass();
            qb2.ee musicItem = this.f113290e;
            kotlin.jvm.internal.o.g(musicItem, "musicItem");
            qb2.ee eeVarC = ((zd2.e6) fVar.business(zd2.e6.class)).f443751f.c();
            String str = eeVarC != null ? eeVarC.f334311a : null;
            Integer num = (Integer) ((zd2.e6) fVar.business(zd2.e6.class)).f443751f.f334878a.getValue();
            String str2 = musicItem.f334311a;
            od2.o1 o1Var = fVar.f286761m;
            if (o1Var != null) {
                Object objB3 = fVar.B3();
                String str3 = musicItem.f334311a;
                ArrayList arrayList = new ArrayList();
                Iterator it = o1Var.f318422h.iterator();
                while (true) {
                    if (!it.hasNext()) {
                        break;
                    }
                    qb2.ee eeVar = (qb2.ee) it.next();
                    if ((eeVar.f334311a.length() > 0) && !kotlin.jvm.internal.o.b(str3, eeVar.f334311a)) {
                        arrayList.add(eeVar.f334311a);
                    }
                }
                long j16 = ((zd2.x0) fVar.business(zd2.x0.class)).f444313m;
                long j17 = ((zd2.x0) fVar.business(zd2.x0.class)).f444317q.getLong(0);
                String userName = ((zd2.v0) fVar.business(zd2.v0.class)).f444185n;
                k72.a aVar = new k72.a(o1Var, i17, fVar, str, str2, num, musicItem);
                kotlin.jvm.internal.o.g(userName, "userName");
                ma5.g gVarJ = new rb2.l2(arrayList, System.currentTimeMillis(), j16, j17, userName, null, 32, null).j();
                gVarJ.K(new jd2.b(aVar));
                if (objB3 instanceof MMActivity) {
                    gVarJ.m((c65.b) objB3);
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveAnchorMusicSingSongController", "deleteMusic bgMusicId:" + str + ", songPlayId:" + str2, null);
        }
    }
}
