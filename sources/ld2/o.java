package ld2;

import android.view.MotionEvent;
import android.view.View;
import com.tencent.mm.plugin.finder.live.plugin.no;
import com.tencent.mm.plugin.finder.live.plugin.on;
import com.tencent.mm.plugin.finder.live.view.FinderLiveGiftSendBtn;
import com.tencent.mm.sdk.platformtools.e4;
import java.util.ArrayList;
import java.util.UUID;
import qb2.nc;
import wq4.jp1;

/* loaded from: classes3.dex */
public final class o implements View.OnTouchListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ p f297725d;

    public o(p pVar) {
        this.f297725d = pVar;
    }

    @Override // android.view.View.OnTouchListener
    public final boolean onTouch(View view, MotionEvent motionEvent) {
        zd2.x0 x0Var;
        jp1 jp1Var;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        arrayList.add(motionEvent);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/util/ContinuousClickManager$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z", this, array);
        byte[] bytes = null;
        Integer numValueOf = motionEvent != null ? Integer.valueOf(motionEvent.getActionMasked()) : null;
        if (numValueOf != null && numValueOf.intValue() == 0) {
            this.f297725d.f297748j = false;
            int iOrdinal = this.f297725d.f297743e.ordinal();
            if (iOrdinal == 0) {
                long j16 = 0;
                if (this.f297725d.f297744f.f334373a <= 0) {
                    p pVar = this.f297725d;
                    com.tencent.mm.plugin.finder.live.view.k0 k0Var = nc.f334687d;
                    if (k0Var != null && (x0Var = (zd2.x0) k0Var.business(zd2.x0.class)) != null && (jp1Var = x0Var.f444317q) != null) {
                        j16 = jp1Var.getLong(0);
                    }
                    pVar.f297744f = new qb2.g(j16);
                }
                String str = com.tencent.mm.sdk.platformtools.z.f182616a;
                qb2.g gVar = this.f297725d.f297744f;
                StringBuilder sb6 = new StringBuilder();
                String strS = nt0.w1.s();
                if (strS != null) {
                    bytes = strS.getBytes(wk5.c.f393260a);
                    kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
                }
                sb6.append(rj.k.g(bytes));
                sb6.append('_');
                sb6.append(UUID.randomUUID());
                String string = sb6.toString();
                gVar.getClass();
                kotlin.jvm.internal.o.g(string, "<set-?>");
                gVar.f334374b = string;
                this.f297725d.e(j.f297681e);
            } else if (iOrdinal == 1 || iOrdinal == 2 || iOrdinal == 3) {
                p pVar2 = this.f297725d;
                if (!pVar2.f297748j || System.currentTimeMillis() - pVar2.f297747i < 3000) {
                    this.f297725d.e(j.f297682f);
                } else {
                    this.f297725d.e(j.f297681e);
                }
            }
            p pVar3 = this.f297725d;
            ah0.v.U(pVar3.f297741c, pVar3.f297755q);
        } else if (numValueOf != null && numValueOf.intValue() == 2) {
            this.f297725d.f297748j = false;
        } else {
            if ((numValueOf != null && numValueOf.intValue() == 1) || (numValueOf != null && numValueOf.intValue() == 3)) {
                z = true;
            }
            if (z) {
                p.a(this.f297725d);
                com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "on ACTION_UP or ACTION_CANCEL: " + motionEvent, null);
                this.f297725d.f297748j = true;
                this.f297725d.f297747i = System.currentTimeMillis();
                if (this.f297725d.f297756r.e()) {
                    p.a(this.f297725d);
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.ContinuousClickManager", "single click start timer", null);
                    p pVar4 = this.f297725d;
                    e4 e4Var = pVar4.f297756r;
                    long j17 = pVar4.f297740b;
                    e4Var.c(j17, j17);
                }
                this.f297725d.b();
                i iVar = this.f297725d.f297750l;
                if (iVar != null) {
                    kotlin.jvm.internal.o.d(motionEvent);
                    no noVar = ((on) iVar).f107747a;
                    FinderLiveGiftSendBtn finderLiveGiftSendBtn = noVar.f107593J;
                    ah0.v.U(finderLiveGiftSendBtn.f109586e, finderLiveGiftSendBtn.singleClickPagTask);
                    ((h62.t) noVar.P0(h62.t.class)).f259309q.postValue(Boolean.TRUE);
                }
            }
        }
        ie0.a.i(true, this, "com/tencent/mm/plugin/finder/live/util/ContinuousClickManager$touchListener$1", "android/view/View$OnTouchListener", "onTouch", "(Landroid/view/View;Landroid/view/MotionEvent;)Z");
        return true;
    }
}
