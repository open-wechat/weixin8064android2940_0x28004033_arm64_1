package dz3;

import android.content.Context;
import android.content.Intent;
import b32.a1;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.storage.r2;
import com.tencent.mm.storage.y2;
import dz0.w6;
import kotlin.coroutines.Continuation;
import pp2.f5;
import rg0.j1;
import tw4.h4;

/* loaded from: classes4.dex */
public final class h implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f217597a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f217598b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f217599c;

    public h(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217597a = context;
        this.f217598b = oh5.h.a(e.f217588d);
        this.f217599c = oh5.h.a(f.f217593d);
    }

    @Override // dz3.c
    public h4 a() {
        SnsMethodCalculate.markStartTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        Context context = this.f217597a;
        h4 h4Var = new h4(context, 6, 0);
        h4Var.f367656i = is4.a.r(context, c().a() == 1 ? R.string.btf : R.string.btg);
        if (c().a() == 2) {
            r2 r2VarD = j1.u().d();
            y2 y2Var = y2.USERINFO_SNS_JUMP_FINDER_POST_EXPOSE_COUNT_INT_SYNC;
            Object objM = r2VarD.m(y2Var, 0);
            kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Int");
            j1.u().d().x(y2Var, Integer.valueOf(((Integer) objM).intValue() + 1));
        }
        SnsMethodCalculate.markEndTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        return h4Var;
    }

    @Override // dz3.c
    public Object b(di5.l lVar, Continuation continuation) {
        SnsMethodCalculate.markStartTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        lVar.invoke(Boolean.TRUE);
        Intent intent = new Intent();
        int iA = c().a();
        Context context = this.f217597a;
        if (iA == 1) {
            intent.putExtra("key_finder_post_router", 6);
            intent.putExtra("key_finder_sns_post_type", 1);
            ((f5) n0.c(f5.class)).getClass();
            kotlin.jvm.internal.o.g(context, "context");
            ((com.tencent.mm.plugin.finder.assist.j0) n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).ae(context, intent);
        } else {
            ((w6) ((f5) n0.c(f5.class))).Rb(4, 5, 44, intent);
            intent.putExtra("key_form_sns", true);
            ((f5) n0.c(f5.class)).getClass();
            a1.f11528a.y(context, intent);
            x3.h(new g(this));
        }
        oh5.f0 f0Var = oh5.f0.f319900a;
        SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        return f0Var;
    }

    public final i c() {
        SnsMethodCalculate.markStartTimeMs("getFinderEntranceData", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        i iVar = (i) ((oh5.n) this.f217599c).getValue();
        SnsMethodCalculate.markEndTimeMs("getFinderEntranceData", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        return iVar;
    }

    @Override // dz3.c
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
    }

    /* JADX WARN: Code restructure failed: missing block: B:25:0x00e2, code lost:
    
        if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Dg() != false) goto L26;
     */
    @Override // dz3.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean show() {
        /*
            r10 = this;
            java.lang.String r0 = "show"
            java.lang.String r1 = "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r0, r1)
            com.tencent.mm.sdk.platformtools.i9 r2 = com.tencent.mm.sdk.platformtools.i9.MomentChannels
            boolean r2 = r2.h()
            r3 = 0
            if (r2 != 0) goto Le8
            dz3.i r2 = r10.c()
            int r2 = r2.a()
            r4 = 1
            if (r2 != r4) goto Lc9
            java.lang.String r2 = "checkFinderExposeCount"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r2, r1)
            java.lang.String r5 = "getExposeMaxCountByFinderStatus"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r5, r1)
            java.lang.String r6 = "getCurFinderStatus"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r1)
            oh5.g r7 = r10.f217598b
            r8 = r7
            oh5.n r8 = (oh5.n) r8
            java.lang.Object r8 = r8.getValue()
            java.lang.Number r8 = (java.lang.Number) r8
            int r8 = r8.intValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            java.lang.String r9 = "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntranceData"
            if (r8 != 0) goto L53
            dz3.i r6 = r10.c()
            r6.getClass()
            java.lang.String r7 = "getFinderEntranceMaxCountNoUser"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r9)
            int r6 = r6.f217604b
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r9)
            goto L8a
        L53:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r6, r1)
            oh5.n r7 = (oh5.n) r7
            java.lang.Object r7 = r7.getValue()
            java.lang.Number r7 = (java.lang.Number) r7
            int r7 = r7.intValue()
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r6, r1)
            if (r7 != r4) goto L79
            dz3.i r6 = r10.c()
            r6.getClass()
            java.lang.String r7 = "getFinderEntranceMaxCountNoFeed"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r9)
            int r6 = r6.f217605c
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r9)
            goto L8a
        L79:
            dz3.i r6 = r10.c()
            r6.getClass()
            java.lang.String r7 = "getFinderEntranceMaxCountNormal"
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markStartTimeMs(r7, r9)
            int r6 = r6.f217606d
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r7, r9)
        L8a:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r5, r1)
            rg0.b0 r5 = rg0.j1.u()
            com.tencent.mm.storage.r2 r5 = r5.d()
            com.tencent.mm.storage.y2 r7 = com.tencent.mm.storage.y2.USERINFO_SNS_FINDER_EXPOSE_COUNT_INT_SYNC
            java.lang.Integer r8 = java.lang.Integer.valueOf(r3)
            java.lang.Object r5 = r5.m(r7, r8)
            java.lang.String r8 = "null cannot be cast to non-null type kotlin.Int"
            kotlin.jvm.internal.o.e(r5, r8)
            java.lang.Integer r5 = (java.lang.Integer) r5
            int r5 = r5.intValue()
            if (r5 < r6) goto Lb3
            r8 = -1
            if (r6 != r8) goto Lb1
            goto Lb3
        Lb1:
            r5 = r3
            goto Lc4
        Lb3:
            rg0.b0 r6 = rg0.j1.u()
            com.tencent.mm.storage.r2 r6 = r6.d()
            int r5 = r5 + r4
            java.lang.Integer r5 = java.lang.Integer.valueOf(r5)
            r6.x(r7, r5)
            r5 = r4
        Lc4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r2, r1)
            if (r5 != 0) goto Le4
        Lc9:
            dz3.i r2 = r10.c()
            int r2 = r2.a()
            r5 = 2
            if (r2 != r5) goto Le8
            java.lang.Class<pp2.f5> r2 = pp2.f5.class
            bv4.m r2 = bv4.n0.c(r2)
            pp2.f5 r2 = (pp2.f5) r2
            dz0.w6 r2 = (dz0.w6) r2
            boolean r2 = r2.Dg()
            if (r2 == 0) goto Le8
        Le4:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r4
        Le8:
            com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate.markEndTimeMs(r0, r1)
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: dz3.h.show():boolean");
    }

    @Override // dz3.c
    public int type() {
        SnsMethodCalculate.markStartTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        int iH = d.f217575h.h();
        SnsMethodCalculate.markEndTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.FinderEntrance");
        return iH;
    }
}
