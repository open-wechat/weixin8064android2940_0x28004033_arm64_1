package gq;

import android.view.View;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.emoji.panel.EmojiPanelRecyclerView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.view.EmojiPanelSlideIndicatorView;

/* loaded from: classes10.dex */
public abstract class t extends h3 {

    /* renamed from: d, reason: collision with root package name */
    public final n0 f255259d;

    /* renamed from: e, reason: collision with root package name */
    public final GridLayoutManager f255260e;

    /* renamed from: f, reason: collision with root package name */
    public final EmojiPanelRecyclerView f255261f;

    /* renamed from: g, reason: collision with root package name */
    public final y f255262g;

    /* renamed from: h, reason: collision with root package name */
    public final x f255263h;

    /* renamed from: i, reason: collision with root package name */
    public final EmojiPanelSlideIndicatorView f255264i;

    /* renamed from: m, reason: collision with root package name */
    public dq.t0 f255265m;

    /* renamed from: n, reason: collision with root package name */
    public final s f255266n;

    /* renamed from: o, reason: collision with root package name */
    public final /* synthetic */ w f255267o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(w wVar, View itemView, n0 sizeResolver, GridLayoutManager layoutManager) {
        super(itemView);
        kotlin.jvm.internal.o.g(itemView, "itemView");
        kotlin.jvm.internal.o.g(sizeResolver, "sizeResolver");
        kotlin.jvm.internal.o.g(layoutManager, "layoutManager");
        this.f255267o = wVar;
        this.f255259d = sizeResolver;
        this.f255260e = layoutManager;
        View viewFindViewById = itemView.findViewById(R.id.dcg);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        EmojiPanelRecyclerView emojiPanelRecyclerView = (EmojiPanelRecyclerView) viewFindViewById;
        this.f255261f = emojiPanelRecyclerView;
        y yVar = new y(wVar.f255275d);
        this.f255262g = yVar;
        this.f255263h = new q(this, yVar);
        o0 o0Var = new o0(yVar, layoutManager);
        EmojiPanelSlideIndicatorView emojiPanelSlideIndicatorView = (EmojiPanelSlideIndicatorView) itemView.findViewById(R.id.dcf);
        this.f255264i = emojiPanelSlideIndicatorView;
        is4.a.b(itemView.getContext(), 8);
        this.f255266n = new s(this);
        emojiPanelRecyclerView.setRecycledViewPool(wVar.f255282n);
        emojiPanelRecyclerView.setHasFixedSize(true);
        emojiPanelRecyclerView.setAdapter(yVar);
        emojiPanelRecyclerView.setSizeResolver(sizeResolver);
        emojiPanelRecyclerView.setPanelLifeCycle(wVar.f255276e);
        emojiPanelRecyclerView.N(new z(sizeResolver));
        layoutManager.B = o0Var;
        emojiPanelRecyclerView.setLayoutManager(layoutManager);
        emojiPanelRecyclerView.setFocusable(false);
        emojiPanelRecyclerView.setItemAnimator(null);
        yVar.f255293f = wVar.f255283o;
        if (emojiPanelSlideIndicatorView == null) {
            return;
        }
        emojiPanelSlideIndicatorView.setController(wVar.f255279h);
    }

    public final void h() {
        dq.e1 e1Var;
        int i16;
        dq.t0 t0Var = this.f255265m;
        if (t0Var instanceof dq.i1) {
            dq.i1 i1Var = (dq.i1) t0Var;
            if (!i1Var.f215366e.f215308c.isEmpty() && (i16 = (e1Var = i1Var.f215366e).f215328e) > 0) {
                w wVar = this.f255267o;
                wVar.f255275d.f215351o = null;
                e1Var.f215328e = 0;
                m2.j(wVar.f255280i, "checkScrollToPosition: " + i16, null);
                EmojiPanelRecyclerView emojiPanelRecyclerView = this.f255261f;
                s sVar = this.f255266n;
                emojiPanelRecyclerView.removeCallbacks(sVar);
                sVar.f255257d = i16;
                emojiPanelRecyclerView.postDelayed(sVar, 300L);
            }
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x00cb  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void i(dq.t0 r8) {
        /*
            r7 = this;
            java.lang.String r0 = "groupModel"
            kotlin.jvm.internal.o.g(r8, r0)
            gq.w r0 = r7.f255267o
            java.lang.String r1 = r0.f255280i
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onBind: "
            r2.<init>(r3)
            dq.k0 r3 = r8.b()
            dq.r r3 = r3.P()
            java.lang.String r3 = r3.c()
            r2.append(r3)
            r3 = 32
            r2.append(r3)
            dq.k0 r4 = r8.b()
            java.util.List r4 = r4.b()
            int r4 = r4.size()
            r2.append(r4)
            r2.append(r3)
            dq.h r3 = r0.f255275d
            boolean r3 = r3.f215349m
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            r3 = 0
            com.tencent.mm.sdk.platformtools.m2.j(r1, r2, r3)
            gq.n0 r1 = r7.f255259d
            int r1 = r1.f255235b
            androidx.recyclerview.widget.GridLayoutManager r2 = r7.f255260e
            r2.c0(r1)
            gq.y r1 = r7.f255262g
            dq.k0 r2 = r8.b()
            java.util.List r2 = r2.b()
            r1.A(r2)
            r1.notifyDataSetChanged()
            dq.t0 r1 = r7.f255265m
            boolean r1 = kotlin.jvm.internal.o.b(r1, r8)
            if (r1 != 0) goto L6f
            dq.t0 r1 = r7.f255265m
            if (r1 == 0) goto L6d
            r1.g(r3)
        L6d:
            r7.f255265m = r8
        L6f:
            dq.t0 r1 = r7.f255265m
            if (r1 == 0) goto L78
            gq.x r2 = r7.f255263h
            r1.g(r2)
        L78:
            com.tencent.mm.emoji.panel.EmojiPanelRecyclerView r1 = r7.f255261f
            r1.getClass()
            boolean r2 = r8 instanceof dq.c1
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L94
            a75.p r2 = new a75.p
            android.content.Context r5 = r1.getContext()
            java.lang.String r6 = "getContext(...)"
            kotlin.jvm.internal.o.f(r5, r6)
            r2.<init>(r5)
            r1.f61811k2 = r2
            goto Lb0
        L94:
            boolean r2 = r8 instanceof dq.f
            if (r2 == 0) goto L9a
            r2 = r3
            goto Lad
        L9a:
            boolean r2 = r8 instanceof dq.d
            if (r2 == 0) goto La0
            r2 = r4
            goto Lad
        La0:
            boolean r2 = r8 instanceof dq.g1
            if (r2 == 0) goto La6
            r2 = r4
            goto La8
        La6:
            boolean r2 = r8 instanceof dq.i1
        La8:
            if (r2 == 0) goto Lac
            r2 = 2
            goto Lad
        Lac:
            r2 = -1
        Lad:
            r1.setEmojiPopupType(r2)
        Lb0:
            r7.h()
            com.tencent.mm.view.EmojiPanelSlideIndicatorView r1 = r7.f255264i
            if (r1 != 0) goto Lb8
            goto Ld0
        Lb8:
            s65.f0 r0 = r0.f255279h
            boolean r0 = r0.f352426n
            if (r0 == 0) goto Lcb
            dq.k0 r8 = r8.b()
            r8.getClass()
            boolean r8 = r8 instanceof dq.f1
            r8 = r8 ^ r4
            if (r8 == 0) goto Lcb
            goto Lcd
        Lcb:
            r3 = 8
        Lcd:
            r1.setVisibility(r3)
        Ld0:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: gq.t.i(dq.t0):void");
    }

    public void j() {
        dq.k0 k0VarB;
        dq.r rVarP;
        String str = this.f255267o.f255280i;
        StringBuilder sb6 = new StringBuilder("onUnbind: ");
        dq.t0 t0Var = this.f255265m;
        sb6.append((t0Var == null || (k0VarB = t0Var.b()) == null || (rVarP = k0VarB.P()) == null) ? null : rVarP.c());
        m2.j(str, sb6.toString(), null);
        dq.t0 t0Var2 = this.f255265m;
        if (t0Var2 != null) {
            t0Var2.g(null);
        }
        this.f255265m = null;
        this.f255261f.removeCallbacks(this.f255266n);
    }
}
