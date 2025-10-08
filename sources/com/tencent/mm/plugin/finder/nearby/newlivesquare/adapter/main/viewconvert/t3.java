package com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert;

import android.view.View;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherActiveMsgLayout;
import com.tencent.mm.plugin.finder.nearby.ui.special.view.PlayTogetherVoiceRoomLinkMicView;
import com.tencent.mm.ui.sj;

/* loaded from: classes2.dex */
public final class t3 extends c75.r {

    /* renamed from: e, reason: collision with root package name */
    public final int f115004e;

    /* renamed from: f, reason: collision with root package name */
    public final float f115005f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f115006g;

    public t3(int i16, float f16, rg2.j outsideOperator, di5.p jumProfileCallback) {
        kotlin.jvm.internal.o.g(outsideOperator, "outsideOperator");
        kotlin.jvm.internal.o.g(jumProfileCallback, "jumProfileCallback");
        this.f115004e = i16;
        this.f115005f = f16;
        this.f115006g = jumProfileCallback;
    }

    @Override // c75.r
    public int e() {
        return R.layout.ds9;
    }

    /* JADX WARN: Removed duplicated region for block: B:11:0x005c  */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r8, c75.c r9, int r10, int r11, boolean r12, java.util.List r13) {
        /*
            r7 = this;
            ug2.g0 r9 = (ug2.g0) r9
            java.lang.String r0 = "holder"
            kotlin.jvm.internal.o.g(r8, r0)
            java.lang.String r0 = "item"
            kotlin.jvm.internal.o.g(r9, r0)
            r0 = r7
            r1 = r8
            r2 = r9
            r3 = r10
            r4 = r11
            r5 = r12
            r6 = r13
            super.h(r1, r2, r3, r4, r5, r6)
            r10 = 1
            r11 = 0
            r12 = 0
            if (r13 == 0) goto L5c
            java.lang.Object r13 = ph5.n0.Y(r13, r11)
            if (r13 == 0) goto L5c
            boolean r0 = r13 instanceof qb2.fe
            if (r0 == 0) goto L5c
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "consume payload "
            r0.<init>(r1)
            qb2.fe r13 = (qb2.fe) r13
            wq4.a32 r1 = r13.f334371d
            r0.append(r1)
            java.lang.String r1 = ", id="
            r0.append(r1)
            long r1 = r9.getItemId()
            java.lang.String r1 = ah0.v.t(r1)
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "PlayTogetherLivingConvert"
            com.tencent.mm.sdk.platformtools.m2.j(r1, r0, r12)
            wq4.a32 r13 = r13.f334371d
            if (r13 == 0) goto L5c
            r0 = 15
            wq4.o22 r1 = r9.f381530n
            r1.set(r0, r13)
            r7.n(r8, r9, r10)
            r13 = r10
            goto L5d
        L5c:
            r13 = r11
        L5d:
            if (r13 == 0) goto L60
            goto Lcc
        L60:
            r13 = 2131321186(0x7f096162, float:1.8260988E38)
            android.view.View r13 = r8.n(r13)
            float r0 = r7.f115005f
            int r1 = r7.f115004e
            if (r13 == 0) goto L7f
            android.view.ViewGroup$LayoutParams r2 = r13.getLayoutParams()
            r2.width = r1
            android.view.ViewGroup$LayoutParams r13 = r13.getLayoutParams()
            if (r13 != 0) goto L7a
            goto L7f
        L7a:
            float r2 = (float) r1
            float r2 = r2 * r0
            int r2 = (int) r2
            r13.height = r2
        L7f:
            r13 = 2131305611(0x7f09248b, float:1.8229398E38)
            android.view.View r13 = r8.n(r13)
            if (r13 == 0) goto L9a
            android.view.ViewGroup$LayoutParams r2 = r13.getLayoutParams()
            r2.width = r1
            android.view.ViewGroup$LayoutParams r13 = r13.getLayoutParams()
            if (r13 != 0) goto L95
            goto L9a
        L95:
            float r1 = (float) r1
            float r0 = r0 * r1
            int r0 = (int) r0
            r13.height = r0
        L9a:
            r7.n(r8, r9, r11)
            java.lang.Object r11 = r8.f20434h
            if (r11 == 0) goto La7
            boolean r13 = r11 instanceof com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m3
            if (r13 == 0) goto La7
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m3 r11 = (com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m3) r11
        La7:
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m3 r11 = new com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.m3
            r11.<init>(r7)
            r8.f20434h = r11
            boolean r13 = r9.f381534r
            if (r13 != 0) goto Lcc
            kotlinx.coroutines.q2 r13 = r11.f114874a
            if (r13 == 0) goto Lb9
            kotlinx.coroutines.o2.a(r13, r12, r10, r12)
        Lb9:
            kotlinx.coroutines.x0 r0 = r8.f20430d
            if (r0 == 0) goto Lca
            r1 = 0
            r2 = 0
            com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.r3 r3 = new com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.r3
            r3.<init>(r7, r8, r9, r12)
            r4 = 3
            r5 = 0
            kotlinx.coroutines.q2 r12 = kotlinx.coroutines.l.d(r0, r1, r2, r3, r4, r5)
        Lca:
            r11.f114874a = r12
        Lcc:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t3.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // c75.r
    public void i(RecyclerView recyclerView, c75.s0 holder, int i16) {
        kotlin.jvm.internal.o.g(recyclerView, "recyclerView");
        kotlin.jvm.internal.o.g(holder, "holder");
        super.i(recyclerView, holder, i16);
        TextView textView = (TextView) holder.n(R.id.s_v);
        h12.f fVar = h12.f.f257991a;
        if (textView != null) {
            sj.a(textView);
            fVar.k(textView, 15.0f, true);
            h12.f.n(fVar, textView, false, false, true, 3, null);
        }
        TextView textView2 = (TextView) holder.n(R.id.ryq);
        if (textView2 != null) {
            fVar.k(textView2, 12.0f, true);
            sj.a(textView2);
        }
        TextView textView3 = (TextView) holder.n(R.id.gua);
        if (textView3 != null) {
            fVar.k(textView3, 12.0f, true);
        }
        TextView textView4 = (TextView) holder.n(R.id.gvq);
        if (textView4 != null) {
            fVar.k(textView4, 12.0f, true);
        }
        View viewN = holder.n(R.id.s_u);
        if (viewN != null) {
            h12.f.n(fVar, viewN, false, false, true, 3, null);
        }
    }

    @Override // c75.r
    public void l(c75.s0 holder) {
        kotlin.jvm.internal.o.g(holder, "holder");
        PlayTogetherVoiceRoomLinkMicView playTogetherVoiceRoomLinkMicView = (PlayTogetherVoiceRoomLinkMicView) holder.n(R.id.rty);
        if (playTogetherVoiceRoomLinkMicView != null) {
            fi2.k kVar = playTogetherVoiceRoomLinkMicView.onPlayerStatusChange;
            if (kVar != null) {
                ((PlayTogetherActiveMsgLayout) kVar).i();
            }
            playTogetherVoiceRoomLinkMicView.onPlayerStatusChange = null;
            playTogetherVoiceRoomLinkMicView.onLiveFinish = null;
        }
        Object obj = holder.f20434h;
        if (obj != null && (obj instanceof m3)) {
        }
        holder.f20434h = null;
    }

    /* JADX WARN: Removed duplicated region for block: B:49:0x0182  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:55:0x0196  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void n(c75.s0 r24, ug2.g0 r25, boolean r26) {
        /*
            Method dump skipped, instructions count: 714
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t3.n(c75.s0, ug2.g0, boolean):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:13:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void o(c75.s0 r30) {
        /*
            Method dump skipped, instructions count: 619
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.t3.o(c75.s0):void");
    }
}
