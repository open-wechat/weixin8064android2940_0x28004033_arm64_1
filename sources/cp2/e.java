package cp2;

import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import bv4.n0;
import com.tencent.mm.plugin.finder.live.bubble.FrameBubbleContentLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import java.util.Collections;
import org.json.JSONObject;
import wq4.n62;
import yc2.p0;
import yc2.q3;
import zd2.v0;

/* loaded from: classes3.dex */
public final class e extends g62.b {

    /* renamed from: q, reason: collision with root package name */
    public final aj0.c f205150q;

    /* renamed from: r, reason: collision with root package name */
    public a f205151r;

    /* renamed from: s, reason: collision with root package name */
    public final y f205152s;

    /* renamed from: t, reason: collision with root package name */
    public y f205153t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public e(ViewGroup root, aj0.c statusMonitor) {
        super(root, statusMonitor);
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(statusMonitor, "statusMonitor");
        this.f205150q = statusMonitor;
        Context context = root.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        this.f205151r = new u(context, S0(), statusMonitor);
        FrameBubbleContentLayout frameBubbleContentLayout = this.f236193p;
        Context context2 = root.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
        y yVar = new y(false, root, frameBubbleContentLayout, (MMActivity) context2, this.f205151r);
        this.f205152s = yVar;
        this.f205153t = yVar;
        a aVar = this.f205151r;
        if (aVar != null) {
            ((u) aVar).e(yVar);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x0059  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x014e  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x0031  */
    @Override // aj0.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D0(java.util.LinkedHashMap r23) {
        /*
            Method dump skipped, instructions count: 648
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: cp2.e.D0(java.util.LinkedHashMap):void");
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean G() {
        return true;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void K0(int i16) {
        if (k()) {
            if (u1()) {
                y yVar = this.f205153t;
                View viewQ = yVar != null ? yVar.q() : null;
                if (viewQ != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(Integer.valueOf(i16));
                    Collections.reverse(arrayList);
                    View view = viewQ;
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    viewQ.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                this.f106922i = i16;
                return;
            }
            if (((l44.a0) n0.c(l44.a0.class)).isTeenMode()) {
                this.f3734d.setVisibility(8);
                m2.s("FinderLiveVoteBubblePlugin", "setVisible return for isTeenMode", null);
                return;
            }
            View viewS1 = s1();
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(i16));
            Collections.reverse(arrayList2);
            ie0.a.d(viewS1, arrayList2.toArray(), "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewS1.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewS1, "com/tencent/mm/plugin/finder/vote/plugin/FinderLiveVoteBubblePlugin", "setVisible", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            if (i16 == 0) {
                JSONObject jSONObject = new JSONObject();
                jSONObject.put("type", 1);
                n62 n62Var = ((v0) P0(v0.class)).O5;
                jSONObject.put("vote_id", n62Var != null ? n62Var.getString(5) : null);
                String string = jSONObject.toString();
                kotlin.jvm.internal.o.f(string, "toString(...)");
                String strR = wk5.i0.r(string, ",", ";", false);
                bv4.m mVarC = n0.c(p0.class);
                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                p0.Ma((p0) mVarC, q3.f434400y1, strR, 0L, null, null, null, null, null, 252, null);
            }
        }
        super.K0(i16);
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void M0(aj0.b status, Bundle bundle) {
        FrameBubbleContentLayout frameBubbleContentLayout;
        kotlin.jvm.internal.o.g(status, "status");
        int iOrdinal = status.ordinal();
        if (iOrdinal != 102) {
            if (iOrdinal != 103) {
                return;
            }
            K0(8);
            y yVar = this.f205153t;
            if (yVar != null) {
                yVar.u();
                return;
            }
            return;
        }
        if (u0() != 0) {
            K0(0);
            y yVar2 = this.f205153t;
            if (yVar2 != null && (frameBubbleContentLayout = yVar2.f236192f) != null) {
                frameBubbleContentLayout.e();
            }
            y yVar3 = this.f205153t;
            if (yVar3 != null) {
                yVar3.v();
            }
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void O0() {
        StringBuilder sb6 = new StringBuilder("unMount ");
        sb6.append(hashCode());
        sb6.append(" presenter is empty:");
        sb6.append(this.f205151r == null);
        sb6.append(",viewCallback is empty:");
        sb6.append(this.f205153t == null);
        m2.j("FinderLiveVoteBubblePlugin", sb6.toString(), null);
        super.O0();
        a aVar = this.f205151r;
        if (aVar != null) {
            ((u) aVar).onDetach();
        }
        y yVar = this.f205153t;
        if (yVar != null) {
            yVar.u();
        }
        K0(8);
        this.f205153t = null;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean k() {
        return ((v0) P0(v0.class)).V1 != 1;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.fl0
    public boolean o() {
        return true;
    }

    public final boolean t1() {
        if (!ah0.v.y(((v0) P0(v0.class)).G1, 131072)) {
            return false;
        }
        m2.j("FinderLiveVoteBubblePlugin", "MMFinderGetLiveMsg_LiveExtFlag_DisableVote", null);
        K0(8);
        return true;
    }

    @Override // aj0.a
    public int u0() {
        View viewS1;
        if (!u1()) {
            return s1().getVisibility();
        }
        y yVar = this.f205153t;
        if (yVar == null || (viewS1 = yVar.q()) == null) {
            viewS1 = s1();
        }
        return viewS1.getVisibility();
    }

    /* JADX WARN: Removed duplicated region for block: B:25:0x00a9  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final boolean u1() {
        /*
            r8 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "isCustomMode: isMicMultiOverSize: "
            r0.<init>(r1)
            java.lang.Class<zd2.d4> r1 = zd2.d4.class
            androidx.lifecycle.c1 r2 = r8.P0(r1)
            zd2.d4 r2 = (zd2.d4) r2
            boolean r2 = r2.m4()
            r0.append(r2)
            java.lang.String r2 = " audienceSize:  "
            r0.append(r2)
            androidx.lifecycle.c1 r2 = r8.P0(r1)
            zd2.d4 r2 = (zd2.d4) r2
            java.util.List r2 = r2.f443714w
            int r2 = r2.size()
            r0.append(r2)
            java.lang.String r2 = " micSize: "
            r0.append(r2)
            androidx.lifecycle.c1 r2 = r8.P0(r1)
            zd2.d4 r2 = (zd2.d4) r2
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r2 = r2.B
            java.lang.Object r2 = r2.getValue()
            l92.c r2 = (l92.c) r2
            r3 = 0
            if (r2 == 0) goto L4d
            java.util.LinkedList r2 = r2.f296817a
            if (r2 == 0) goto L4d
            int r2 = r2.size()
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)
            goto L4e
        L4d:
            r2 = r3
        L4e:
            r0.append(r2)
            java.lang.String r0 = r0.toString()
            java.lang.String r2 = "FinderLiveVoteBubblePlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r2, r0, r3)
            androidx.lifecycle.c1 r0 = r8.P0(r1)
            zd2.d4 r0 = (zd2.d4) r0
            com.tencent.mm.plugin.finder.live.infrastructure.livedata.LiveMutableData r0 = r0.B
            java.lang.Object r0 = r0.getValue()
            l92.c r0 = (l92.c) r0
            r2 = 1
            r4 = 0
            if (r0 == 0) goto La9
            int r5 = r0.f296819c
            if (r5 != r2) goto La9
            java.util.LinkedList r0 = r0.f296817a
            java.util.Iterator r0 = r0.iterator()
        L76:
            boolean r5 = r0.hasNext()
            if (r5 == 0) goto L9a
            java.lang.Object r5 = r0.next()
            r6 = r5
            l92.a r6 = (l92.a) r6
            java.lang.String r6 = r6.b()
            java.lang.Class<zd2.x0> r7 = zd2.x0.class
            androidx.lifecycle.c1 r7 = r8.P0(r7)
            zd2.x0 r7 = (zd2.x0) r7
            wq4.tz3 r7 = r7.f444316p
            java.lang.String r7 = r7.f411178n
            boolean r6 = kotlin.jvm.internal.o.b(r6, r7)
            if (r6 == 0) goto L76
            r3 = r5
        L9a:
            l92.a r3 = (l92.a) r3
            if (r3 == 0) goto La9
            l92.h r0 = r3.f296807b
            if (r0 == 0) goto La9
            r3 = 2
            int r0 = r0.f296837g
            if (r0 != r3) goto La9
            r0 = r2
            goto Laa
        La9:
            r0 = r4
        Laa:
            if (r0 != 0) goto Lc8
            androidx.lifecycle.c1 r0 = r8.P0(r1)
            zd2.d4 r0 = (zd2.d4) r0
            boolean r0 = r0.m4()
            if (r0 != 0) goto Lc8
            java.lang.Class<zd2.p2> r0 = zd2.p2.class
            androidx.lifecycle.c1 r0 = r8.P0(r0)
            zd2.p2 r0 = (zd2.p2) r0
            boolean r0 = r0.P3()
            if (r0 == 0) goto Lc7
            goto Lc8
        Lc7:
            r2 = r4
        Lc8:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: cp2.e.u1():boolean");
    }

    public final void v1() {
        if (t1()) {
            return;
        }
        ah0.v.V(new d(this));
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        StringBuilder sb6 = new StringBuilder("mount ");
        sb6.append(hashCode());
        sb6.append(" presenter is empty:");
        sb6.append(this.f205151r == null);
        sb6.append(",viewCallback is empty:");
        sb6.append(this.f205153t == null);
        m2.j("FinderLiveVoteBubblePlugin", sb6.toString(), null);
        super.y0();
        if (this.f205151r == null || this.f205153t == null) {
            Context context = this.f3734d.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            this.f205151r = new u(context, S0(), this.f205150q);
            ViewGroup viewGroup = this.f3734d;
            FrameBubbleContentLayout frameBubbleContentLayout = this.f236193p;
            Context context2 = viewGroup.getContext();
            kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type com.tencent.mm.ui.MMActivity");
            this.f205153t = new y(false, viewGroup, frameBubbleContentLayout, (MMActivity) context2, this.f205151r);
        }
        a aVar = this.f205151r;
        if (aVar != null) {
            y yVar = this.f205153t;
            kotlin.jvm.internal.o.d(yVar);
            ((u) aVar).e(yVar);
        }
    }
}
