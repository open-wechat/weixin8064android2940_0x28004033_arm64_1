package com.tencent.mm.plugin.finder.feed;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.autogen.events.FeedUpdateEvent;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderLikeDrawer;
import com.tencent.mm.ui.MMFragmentActivity;
import wq4.al2;

/* loaded from: classes2.dex */
public final class sc extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ hd f103140d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public sc(hd hdVar) {
        super(1);
        this.f103140d = hdVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        hd hdVar = this.f103140d;
        FinderItem finderItem = hdVar.f101036f;
        tn2.f fVar = hdVar.f101043p;
        Object obj2 = null;
        if (fVar != null) {
            Context context = fVar.f366002o;
            if (context == null) {
                kotlin.jvm.internal.o.o("context");
                throw null;
            }
            obj2 = context;
        }
        if (obj2 instanceof MMFragmentActivity) {
            int scene = hdVar.getScene();
            com.tencent.mm.plugin.finder.view.pb pbVar = FinderLikeDrawer.D;
            int i16 = 2;
            if (scene == 2 && finderItem != null) {
                AppCompatActivity activity = (AppCompatActivity) obj2;
                kotlin.jvm.internal.o.g(activity, "activity");
                al2 al2VarJ3 = ((com.tencent.mm.plugin.finder.viewmodel.component.jz) d05.z.f207384a.a(activity).a(com.tencent.mm.plugin.finder.viewmodel.component.jz.class)).J3();
                c75.s0 s0Var = hdVar.f101042o;
                if (s0Var != null) {
                    ((fk2.f3) bv4.n0.c(fk2.f3.class)).ga(s0Var, finderItem.getId(), finderItem);
                }
                sf2.c2.f355287a.b(al2VarJ3, 1, finderItem, zBooleanValue, false, 2, false, false, false);
                FeedUpdateEvent feedUpdateEvent = new FeedUpdateEvent();
                long id6 = finderItem.getId();
                dl.ka kaVar = feedUpdateEvent.f51600g;
                kaVar.f213389a = id6;
                kaVar.f213390b = 4;
                kaVar.f213393e = zBooleanValue ? 1 : 0;
                feedUpdateEvent.e();
                if (zBooleanValue) {
                    hdVar.f101046s++;
                    com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    StringBuilder sb6 = new StringBuilder();
                    sb6.append(ah0.v.t(finderItem.getId()));
                    sb6.append(",2,");
                    if (hdVar.f101051x) {
                        i16 = 1;
                    } else if (hdVar.f101052y) {
                        i16 = 3;
                    }
                    sb6.append(i16);
                    g0Var.kvStat(20851, sb6.toString());
                } else {
                    hdVar.f101046s--;
                    com.tencent.mm.plugin.report.service.g0 g0Var2 = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                    StringBuilder sb7 = new StringBuilder();
                    sb7.append(ah0.v.t(finderItem.getId()));
                    sb7.append(",3,");
                    if (hdVar.f101051x) {
                        i16 = 1;
                    } else if (hdVar.f101052y) {
                        i16 = 3;
                    }
                    sb7.append(i16);
                    g0Var2.kvStat(20851, sb7.toString());
                }
                hdVar.l();
            }
        }
        return oh5.f0.f319900a;
    }
}
