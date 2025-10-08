package com.tencent.mm.plugin.mv.ui.uic;

import android.content.Intent;
import android.view.KeyEvent;
import android.view.View;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.tencent.mm.R;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.lh4;

/* loaded from: classes10.dex */
public final class h4 extends UIComponent {

    /* renamed from: d */
    public final oh5.g f142345d;

    /* renamed from: e */
    public final ArrayList f142346e;

    /* renamed from: f */
    public final ArrayList f142347f;

    /* renamed from: g */
    public final oh5.g f142348g;

    /* renamed from: h */
    public final oh5.g f142349h;

    /* renamed from: i */
    public final oh5.g f142350i;

    /* renamed from: m */
    public final oh5.g f142351m;

    /* renamed from: n */
    public final com.tencent.mm.plugin.mv.ui.view.i f142352n;

    /* renamed from: o */
    public final h3 f142353o;

    /* renamed from: p */
    public int f142354p;

    /* renamed from: q */
    public final com.tencent.mm.plugin.music.player.base.k f142355q;

    /* renamed from: r */
    public g3 f142356r;

    /* renamed from: s */
    public lh4 f142357s;

    /* renamed from: t */
    public gl.b8 f142358t;

    /* renamed from: u */
    public boolean f142359u;

    /* renamed from: v */
    public boolean f142360v;

    /* renamed from: w */
    public y64.d f142361w;

    /* renamed from: x */
    public int f142362x;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f142345d = oh5.h.a(new j3(this));
        this.f142346e = new ArrayList();
        this.f142347f = new ArrayList();
        this.f142348g = oh5.h.a(new i3(this));
        this.f142349h = oh5.h.a(new q3(activity));
        this.f142350i = oh5.h.a(new d4(this));
        this.f142351m = oh5.h.a(new p3(activity));
        this.f142352n = new com.tencent.mm.plugin.mv.ui.view.i();
        this.f142353o = new h3(this);
        this.f142354p = -1;
        this.f142355q = new v3(this);
    }

    public static final void B3(h4 h4Var, int i16) {
        AppCompatActivity activity = h4Var.getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(mb3.b.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        LifecycleScope lifecycleScopeB3 = ((mb3.b) c1VarA).B3();
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        kotlinx.coroutines.l.d(lifecycleScopeB3, kotlinx.coroutines.internal.b0.f293133a, null, new b4(i16, h4Var, null), 2, null);
    }

    public final boolean C3() {
        ArrayList arrayList = this.f142346e;
        if ((arrayList instanceof Collection) && arrayList.isEmpty()) {
            return false;
        }
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            if (((xa3.q) it.next()).f421957o != null) {
                return true;
            }
        }
        return false;
    }

    /* JADX WARN: Removed duplicated region for block: B:367:0x02be  */
    /* JADX WARN: Removed duplicated region for block: B:368:0x02dd  */
    /* JADX WARN: Removed duplicated region for block: B:371:0x02e2 A[ADDED_TO_REGION] */
    /* JADX WARN: Removed duplicated region for block: B:398:0x0361  */
    /* JADX WARN: Removed duplicated region for block: B:399:0x0363  */
    /* JADX WARN: Removed duplicated region for block: B:417:0x039e  */
    /* JADX WARN: Removed duplicated region for block: B:425:0x03b1  */
    /* JADX WARN: Removed duplicated region for block: B:442:0x02ee A[ADDED_TO_REGION, REMOVE, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final wq4.lh4 D3(wq4.lh4 r25) throws java.io.IOException {
        /*
            Method dump skipped, instructions count: 1179
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.mv.ui.uic.h4.D3(wq4.lh4):wq4.lh4");
    }

    public final WxRecyclerAdapter E3() {
        return (WxRecyclerAdapter) ((oh5.n) this.f142348g).getValue();
    }

    public final WxRecyclerView F3() {
        return (WxRecyclerView) ((oh5.n) this.f142345d).getValue();
    }

    public final void G3(int i16, xa3.q qVar, di5.l lVar) {
        ImageView imageView;
        View viewFindViewByPosition = ((LinearLayoutManager) ((oh5.n) this.f142349h).getValue()).findViewByPosition(i16);
        if (viewFindViewByPosition == null || (imageView = (ImageView) viewFindViewByPosition.findViewById(R.id.k1j)) == null) {
            return;
        }
        imageView.setVisibility(0);
        imageView.setAlpha(0.0f);
        xa3.n nVar = qVar.f421955m;
        if (nVar != null) {
            nVar.b(imageView, new t3(imageView, lVar));
        }
    }

    public final void I3() {
        u64.b effector;
        y64.b player;
        x64.b bVar = null;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "pauseVideo", null);
        androidx.recyclerview.widget.h3 h3VarO0 = F3().o0(this.f142354p);
        if (h3VarO0 == null) {
            return;
        }
        KeyEvent.Callback callbackFindViewById = h3VarO0.itemView.findViewById(R.id.k0o);
        y64.d dVar = callbackFindViewById instanceof y64.d ? (y64.d) callbackFindViewById : null;
        if (dVar != null) {
            y64.b player2 = dVar.getPlayer();
            if (player2 != null) {
                y64.b.i(player2, null, 1, null);
            }
            y64.b player3 = dVar.getPlayer();
            if (player3 != null) {
                player3.stop();
            }
        }
        int i16 = this.f142354p;
        if (i16 >= 0) {
            Object obj = this.f142346e.get(i16);
            kotlin.jvm.internal.o.f(obj, "get(...)");
            xa3.q qVar = (xa3.q) obj;
            y64.d dVar2 = this.f142361w;
            x64.a aVar = (dVar2 == null || (player = dVar2.getPlayer()) == null) ? null : ((y64.v) player).M;
            y64.d dVar3 = this.f142361w;
            if (dVar3 != null && (effector = dVar3.getEffector()) != null) {
                bVar = ((u64.h0) effector).f370308c;
            }
            xa3.j0.f421921a.j(getActivity(), this.f142357s, this.f142354p, qVar, aVar, bVar);
        }
    }

    public final void J3(int i16) {
        int i17 = this.f142354p;
        if (i16 != i17) {
            ArrayList arrayList = this.f142346e;
            xa3.q qVar = (xa3.q) ph5.n0.Y(arrayList, i17);
            db3.a aVar = db3.d.f209777h;
            if (qVar != null && qVar.f421953h) {
                qVar.f421953h = false;
                qVar.f421954i = false;
                androidx.recyclerview.widget.h3 h3VarO0 = F3().o0(this.f142354p);
                if (h3VarO0 instanceof c75.s0) {
                    aVar.a((c75.s0) h3VarO0, qVar);
                }
            }
            xa3.q qVar2 = (xa3.q) ph5.n0.Y(arrayList, i16);
            if (qVar2 == null || qVar2.f421953h) {
                return;
            }
            qVar2.f421953h = true;
            qVar2.f421954i = true;
            androidx.recyclerview.widget.h3 h3VarO02 = F3().o0(i16);
            if (h3VarO02 instanceof c75.s0) {
                aVar.a((c75.s0) h3VarO02, qVar2);
            }
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "onActivityResult, requestCodec:" + i16 + ", resultCodec:" + i17, null);
        if (i16 == 1024) {
            ca3.t.g().a().resume();
            kotlinx.coroutines.l.d(kotlinx.coroutines.h2.f293122d, kotlinx.coroutines.p1.f293216c, null, new w3(this, intent, i17, null), 2, null);
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.g(activity, "activity");
        androidx.lifecycle.c1 c1VarA = d05.z.f207384a.a(activity).a(c3.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        Integer num = (Integer) ((c3) c1VarA).B3().getValue();
        if (num == null || num.intValue() != 0) {
            return false;
        }
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.g(activity2, "activity");
        ((x6) d05.z.f207384a.a(activity2).a(x6.class)).B3(D3(this.f142357s), this.f142359u, 2);
        return true;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        u64.b effector;
        y64.b player;
        y64.d dVar = this.f142361w;
        if (dVar != null && (player = dVar.getPlayer()) != null) {
            player.recycle();
        }
        y64.d dVar2 = this.f142361w;
        if (dVar2 == null || (effector = dVar2.getEffector()) == null) {
            return;
        }
        u64.h0 h0Var = (u64.h0) effector;
        com.tencent.mm.sdk.platformtools.q3 q3Var = h0Var.f370310e;
        if (q3Var != null) {
            q3Var.removeCallbacksAndMessages(null);
        }
        h0Var.e(new u64.f0(h0Var));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onPause() {
        super.onPause();
        I3();
        ca3.t.g().f(this.f142355q);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onResume() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.Mv.MusicMvMakerFixEditUIC", "resumeVideo", null);
        E3().notifyItemChanged(this.f142352n.f143051m);
        ca3.t tVarG = ca3.t.g();
        com.tencent.mm.plugin.music.player.base.k kVar = this.f142355q;
        ja3.b bVar = (ja3.b) tVarG.a();
        if (kVar == null) {
            bVar.getClass();
            return;
        }
        LinkedList linkedList = bVar.f278928j;
        if (linkedList.contains(kVar)) {
            return;
        }
        linkedList.add(kVar);
    }
}
