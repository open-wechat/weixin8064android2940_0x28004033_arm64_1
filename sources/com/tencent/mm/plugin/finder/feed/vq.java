package com.tencent.mm.plugin.finder.feed;

import android.os.SystemClock;
import android.widget.ProgressBar;
import android.widget.TextView;
import com.tencent.mm.autogen.events.ActivityFeedRemoveEvent;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.sw0;
import wq4.vw0;
import wq4.ww0;

/* loaded from: classes9.dex */
public final class vq implements gj2.a, com.tencent.mm.modelbase.u0 {

    /* renamed from: d, reason: collision with root package name */
    public final String f105062d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f105063e;

    /* renamed from: f, reason: collision with root package name */
    public com.tencent.mm.protobuf.g f105064f;

    /* renamed from: h, reason: collision with root package name */
    public br f105066h;

    /* renamed from: n, reason: collision with root package name */
    public final FinderSelectContract$SelectPresenter$removeEvent$1 f105069n;

    /* renamed from: g, reason: collision with root package name */
    public final ArrayList f105065g = new ArrayList();

    /* renamed from: i, reason: collision with root package name */
    public final cl2.c f105067i = new cl2.c("activityList.fp");

    /* renamed from: m, reason: collision with root package name */
    public long f105068m = SystemClock.uptimeMillis();

    /* JADX WARN: Type inference failed for: r2v2, types: [com.tencent.mm.plugin.finder.feed.FinderSelectContract$SelectPresenter$removeEvent$1] */
    public vq(boolean z16, String str) {
        this.f105062d = str;
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.f105069n = new IListener<ActivityFeedRemoveEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.feed.FinderSelectContract$SelectPresenter$removeEvent$1
            {
                this.__eventId = -478908231;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                ActivityFeedRemoveEvent event = (ActivityFeedRemoveEvent) iEvent;
                kotlin.jvm.internal.o.g(event, "event");
                kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
                vq vqVar = this.f100310d;
                Iterator it = vqVar.f105065g.iterator();
                while (it.hasNext()) {
                    sf2.v vVar = (sf2.v) it.next();
                    if (vVar.f355627d.getLong(0) == event.f51312g.f212763c) {
                        sw0 sw0Var = vVar.f355627d;
                        if (sw0Var.getInteger(4) > 0) {
                            sw0Var.set(4, Integer.valueOf(sw0Var.getInteger(4) - 1));
                            vqVar.f105067i.a();
                            ah0.v.V(new uq(vVar, vqVar, f0Var));
                        }
                    }
                    f0Var.f292775d++;
                }
                return false;
            }
        };
    }

    public final void c(boolean z16) {
        this.f105063e = z16;
        this.f105068m = SystemClock.uptimeMillis();
        rg0.j1.d().g(new g32.q6(this.f105064f, this.f105062d));
    }

    /* JADX WARN: Removed duplicated region for block: B:15:0x0064  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(com.tencent.mm.protobuf.g r9, int r10, java.util.LinkedList r11, com.tencent.mm.protobuf.g r12) {
        /*
            r8 = this;
            com.tencent.mm.protobuf.g r0 = r8.f105064f
            boolean r9 = kotlin.jvm.internal.o.b(r0, r9)
            if (r9 != 0) goto L12
            r9 = 0
            java.lang.String r10 = "Finder.SelectPresenter"
            java.lang.String r11 = "not my buf, ignore!"
            com.tencent.mm.sdk.platformtools.m2.j(r10, r11, r9)
            return
        L12:
            kotlin.jvm.internal.c0 r2 = new kotlin.jvm.internal.c0
            r2.<init>()
            com.tencent.mm.protobuf.g r9 = r8.f105064f
            if (r9 != 0) goto L2c
            r9 = 1
            r2.f292771d = r9
            java.util.regex.Pattern r9 = ah0.v.f3296a
            e65.d r9 = e65.u.d()
            com.tencent.mm.plugin.finder.feed.pq r0 = new com.tencent.mm.plugin.finder.feed.pq
            r0.<init>(r8, r11)
            ah0.v.I(r9, r0)
        L2c:
            r8.f105064f = r12
            java.util.ArrayList r9 = r8.f105065g
            int r4 = r9.size()
            long r0 = android.os.SystemClock.uptimeMillis()
            long r5 = r8.f105068m
            long r0 = r0 - r5
            boolean r9 = r8.f105063e
            if (r9 != 0) goto L64
            com.tencent.mm.plugin.finder.storage.a20 r9 = com.tencent.mm.plugin.finder.storage.a20.f118939a
            o32.g r12 = r9.a1()
            java.lang.Object r12 = r12.p()
            java.lang.Number r12 = (java.lang.Number) r12
            long r5 = r12.longValue()
            int r12 = (r0 > r5 ? 1 : (r0 == r5 ? 0 : -1))
            if (r12 < 0) goto L54
            goto L64
        L54:
            o32.g r9 = r9.a1()
            java.lang.Object r9 = r9.p()
            java.lang.Number r9 = (java.lang.Number) r9
            long r5 = r9.longValue()
            long r5 = r5 - r0
            goto L66
        L64:
            r5 = 0
        L66:
            r6 = r5
            com.tencent.mm.plugin.finder.feed.rq r9 = new com.tencent.mm.plugin.finder.feed.rq
            r0 = r9
            r1 = r8
            r3 = r11
            r5 = r10
            r0.<init>(r1, r2, r3, r4, r5)
            com.tencent.mm.plugin.finder.feed.qq r10 = new com.tencent.mm.plugin.finder.feed.qq
            r10.<init>(r9)
            ah0.v.T(r6, r10)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.feed.vq.e(com.tencent.mm.protobuf.g, int, java.util.LinkedList, com.tencent.mm.protobuf.g):void");
    }

    @Override // gj2.a
    public void onDetach() {
        rg0.j1.d().s(6833, this);
        dead();
        this.f105066h = null;
    }

    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        br brVar;
        if (i16 != 0 || i17 != 0) {
            if (this.f105064f != null || (brVar = this.f105066h) == null) {
                return;
            }
            ProgressBar progressBar = brVar.f100546m;
            if (progressBar == null) {
                kotlin.jvm.internal.o.o("progressBar");
                throw null;
            }
            progressBar.setVisibility(8);
            TextView textView = brVar.f100547n;
            if (textView != null) {
                textView.setVisibility(0);
                return;
            } else {
                kotlin.jvm.internal.o.o("retryTextView");
                throw null;
            }
        }
        if (n1Var instanceof g32.d5) {
            ((g32.d5) n1Var).getClass();
            throw null;
        }
        if (n1Var instanceof g32.q6) {
            g32.q6 q6Var = (g32.q6) n1Var;
            com.tencent.mm.protobuf.f fVar = q6Var.f235659g.f66620a.f66594a;
            vw0 vw0Var = fVar instanceof vw0 ? (vw0) fVar : null;
            com.tencent.mm.protobuf.g byteString = vw0Var != null ? vw0Var.getByteString(3) : null;
            com.tencent.mm.modelbase.o oVar = q6Var.f235659g;
            com.tencent.mm.protobuf.f fVar2 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar2, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderEventUserPageResponse");
            int integer = ((ww0) fVar2).getInteger(3);
            com.tencent.mm.protobuf.f fVar3 = oVar.f66621b.f66604a;
            kotlin.jvm.internal.o.e(fVar3, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderEventUserPageResponse");
            LinkedList list = ((ww0) fVar3).getList(1);
            kotlin.jvm.internal.o.f(list, "getEventList(...)");
            com.tencent.mm.protobuf.f fVar4 = oVar.f66621b.f66604a;
            ww0 ww0Var = fVar4 instanceof ww0 ? (ww0) fVar4 : null;
            e(byteString, integer, list, ww0Var != null ? ww0Var.getByteString(2) : null);
        }
    }
}
