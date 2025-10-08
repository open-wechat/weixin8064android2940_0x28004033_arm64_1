package rc2;

import android.content.Context;
import android.content.res.Resources;
import android.text.TextPaint;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.TingCategoryChangeEvent;
import com.tencent.mm.plugin.finder.live.plugin.view.promote.FinderLiveAnchorPromoteView$tingEventListener$1;
import com.tencent.mm.plugin.finder.live.view.c6;
import com.tencent.mm.plugin.finder.live.view.m8;
import com.tencent.mm.plugin.finder.live.view.wb;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import od2.m6;
import od2.p6;
import org.json.JSONException;
import qb2.nc;
import wq4.ea1;
import wq4.ga5;
import wq4.lx1;

/* loaded from: classes.dex */
public final class f0 extends com.tencent.mm.plugin.finder.live.widget.d0 implements com.tencent.mm.modelbase.u0 {
    public final String H;
    public yk2.a I;

    /* renamed from: J */
    public ea1 f344196J;
    public View K;
    public TextView L;
    public TextView M;
    public View N;
    public TextView P;
    public final od2.t0 Q;
    public WxRecyclerView R;
    public final FinderLiveAnchorPromoteView$tingEventListener$1 S;
    public final oh5.g T;
    public final oh5.g U;
    public final oh5.g V;
    public r3 W;
    public final oh5.g X;
    public final oh5.g Y;
    public final int Z;

    /* renamed from: p0 */
    public final List f344197p0;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    /* JADX WARN: Type inference failed for: r1v1, types: [com.tencent.mm.plugin.finder.live.plugin.view.promote.FinderLiveAnchorPromoteView$tingEventListener$1] */
    public f0(Context context) {
        super(context, false, null, 0.35f, 4, null);
        kotlin.jvm.internal.o.g(context, "context");
        this.H = "FinderLiveAnchorPromoteView";
        this.Q = new od2.t0(context);
        final com.tencent.mm.app.b0 b0Var = com.tencent.mm.app.b0.f50648d;
        this.S = new IListener<TingCategoryChangeEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.live.plugin.view.promote.FinderLiveAnchorPromoteView$tingEventListener$1
            {
                this.__eventId = -1986766098;
            }

            /* JADX WARN: Removed duplicated region for block: B:33:0x00b6  */
            /* JADX WARN: Removed duplicated region for block: B:36:0x00bd  */
            @Override // com.tencent.mm.sdk.event.IListener
            /*
                Code decompiled incorrectly, please refer to instructions dump.
                To view partially-correct code enable 'Show inconsistent code' option in preferences
            */
            public boolean callback(com.tencent.mm.sdk.event.IEvent r12) {
                /*
                    Method dump skipped, instructions count: 275
                    To view this dump change 'Code comments level' option to 'DEBUG'
                */
                throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.live.plugin.view.promote.FinderLiveAnchorPromoteView$tingEventListener$1.callback(com.tencent.mm.sdk.event.IEvent):boolean");
            }
        };
        this.T = oh5.h.a(new z(context));
        this.U = oh5.h.a(new m(context, this));
        this.V = oh5.h.a(new g(context, this));
        this.X = oh5.h.a(new e0(context, this));
        this.Y = oh5.h.a(new y(context, this));
        this.Z = 1;
        this.f344197p0 = ph5.c0.i(8, 13);
    }

    public static final boolean Q(f0 f0Var) {
        LinkedList list;
        ga5 ga5Var;
        Object next;
        ea1 ea1Var = f0Var.f344196J;
        if (ea1Var == null || (list = ea1Var.getList(2)) == null) {
            return false;
        }
        Iterator it = list.iterator();
        while (true) {
            ga5Var = null;
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (((lx1) next).getInteger(0) == 7) {
                break;
            }
        }
        lx1 lx1Var = (lx1) next;
        if (lx1Var == null) {
            return false;
        }
        com.tencent.mm.protobuf.g byteString = lx1Var.getByteString(5);
        if (byteString != null) {
            ga5 ga5Var2 = new ga5();
            try {
                ga5Var2.parseFrom(byteString.g());
                ga5Var = ga5Var2;
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.m("safeParser", "", e16);
            }
        }
        return (ga5Var != null ? ga5Var.getInteger(0) : -1) == 0;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x006d  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void R(rc2.f0 r9) {
        /*
            r9.getClass()
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            r1 = 372(0x174, float:5.21E-43)
            r0.a(r1, r9)
            wq4.ea1 r0 = r9.f344196J
            r1 = 3
            r2 = 1
            r3 = 0
            r4 = 2
            r5 = 0
            if (r0 == 0) goto L6d
            java.util.LinkedList r0 = r0.getList(r4)
            if (r0 == 0) goto L6d
            java.util.Iterator r0 = r0.iterator()
        L1f:
            boolean r6 = r0.hasNext()
            if (r6 == 0) goto L38
            java.lang.Object r6 = r0.next()
            r7 = r6
            wq4.lx1 r7 = (wq4.lx1) r7
            int r7 = r7.getInteger(r3)
            if (r7 != r1) goto L34
            r7 = r2
            goto L35
        L34:
            r7 = r3
        L35:
            if (r7 == 0) goto L1f
            goto L39
        L38:
            r6 = r5
        L39:
            wq4.lx1 r6 = (wq4.lx1) r6
            if (r6 == 0) goto L6d
            com.tencent.mm.protobuf.g r0 = r6.getByteString(r4)
            if (r0 == 0) goto L45
            r0 = r2
            goto L46
        L45:
            r0 = r3
        L46:
            if (r0 == 0) goto L49
            goto L4a
        L49:
            r6 = r5
        L4a:
            if (r6 == 0) goto L6d
            wq4.nx1 r0 = new wq4.nx1
            r0.<init>()
            com.tencent.mm.protobuf.g r6 = r6.getByteString(r4)
            kotlin.jvm.internal.o.d(r6)
            byte[] r6 = r6.g()
            r0.parseFrom(r6)     // Catch: java.lang.Exception -> L60
            goto L6e
        L60:
            r6 = move-exception
            java.lang.Object[] r6 = new java.lang.Object[]{r6}
            java.lang.String r7 = "safeParser"
            java.lang.String r8 = ""
            com.tencent.mm.sdk.platformtools.m2.m(r7, r8, r6)
            goto L6e
        L6d:
            r0 = r5
        L6e:
            if (r0 == 0) goto L75
            java.lang.String r0 = r0.getString(r1)
            goto L76
        L75:
            r0 = r5
        L76:
            java.lang.StringBuilder r6 = new java.lang.StringBuilder
            java.lang.String r7 = "click to see wecom : "
            r6.<init>(r7)
            r6.append(r0)
            java.lang.String r6 = r6.toString()
            java.lang.String r7 = r9.H
            com.tencent.mm.sdk.platformtools.m2.j(r7, r6, r5)
            md2.j4 r5 = md2.j4.f304079a
            boolean r5 = r5.E()
            android.content.Context r6 = r9.f111497e
            if (r5 == 0) goto La8
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "contactid:"
            r5.<init>(r7)
            r5.append(r0)
            java.lang.String r5 = r5.toString()
            android.widget.Toast r3 = tw4.u7.makeText(r6, r5, r3)
            r3.show()
        La8:
            java.lang.Class<o60.b0> r3 = o60.b0.class
            bv4.m r3 = bv4.n0.c(r3)
            o60.b0 r3 = (o60.b0) r3
            wq4.mo4 r5 = new wq4.mo4
            r5.<init>()
            java.lang.String r7 = np2.c.e(r6)
            r5.f405054e = r7
            r5.f405053d = r4
            n60.k r3 = (n60.k) r3
            r3.getClass()
            ox0.e0 r3 = new ox0.e0
            r3.<init>(r0, r2, r5)
            com.tencent.mm.modelbase.s1 r0 = rg0.j1.d()
            r0.g(r3)
            r0 = 2131770703(0x7f103d4f, float:1.9172716E38)
            java.lang.String r0 = r6.getString(r0)
            rc2.s r4 = new rc2.s
            r4.<init>(r9, r3)
            com.tencent.mm.ui.widget.dialog.r3 r0 = com.tencent.mm.ui.widget.dialog.r3.g(r6, r0, r2, r1, r4)
            r9.W = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: rc2.f0.R(rc2.f0):void");
    }

    public static final void S(f0 f0Var) throws JSONException, Resources.NotFoundException {
        ea1 ea1Var = f0Var.f344196J;
        if (ea1Var != null) {
            wb wbVar = (wb) ((oh5.n) f0Var.V).getValue();
            yk2.a aVar = f0Var.I;
            if (aVar == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            LinkedList linkedList = f0Var.Q.f318560f;
            wbVar.getClass();
            com.tencent.mm.plugin.finder.live.widget.d0.J(wbVar, null, false, 0, 7, null);
            wbVar.R(aVar, ea1Var, linkedList);
        }
        com.tencent.mm.plugin.finder.live.widget.d0.h((f1) ((oh5.n) f0Var.U).getValue(), false, 1, null);
        f0Var.X(true);
    }

    public static final void T(f0 f0Var, int i16, com.tencent.mm.plugin.finder.live.widget.d0 d0Var) throws Resources.NotFoundException {
        TextView textView;
        TextView textView2;
        c6 c6VarV = f0Var.V();
        c6VarV.getClass();
        com.tencent.mm.plugin.finder.live.widget.d0.J(c6VarV, d0Var, false, 0, 6, null);
        MMEditText mMEditText = c6VarV.K;
        if (mMEditText != null) {
            mMEditText.setText("");
        }
        c6VarV.M = i16;
        c6VarV.S();
        z3 z3Var = c6VarV.N;
        if (z3Var != null) {
            z3Var.e();
        }
        Context context = c6VarV.f111497e;
        if (i16 == 2) {
            TextView textView3 = c6VarV.f109826J;
            if (textView3 != null) {
                textView3.setText(context.getString(R.string.e8q));
            }
        } else if (i16 == 1 && (textView = c6VarV.f109826J) != null) {
            textView.setText(context.getString(R.string.e96));
        }
        di5.l lVar = c6VarV.Q;
        if (lVar == null || (textView2 = c6VarV.I) == null) {
            return;
        }
        textView2.setText((CharSequence) lVar.invoke(Integer.valueOf(i16)));
    }

    public static /* synthetic */ void Y(f0 f0Var, boolean z16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            z16 = true;
        }
        f0Var.X(z16);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void A(View rootView) {
        Context context;
        Context context2;
        FinderAuthInfo finderAuthInfo;
        TextPaint paint;
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.K = rootView.findViewById(R.id.fi2);
        this.L = (TextView) rootView.findViewById(R.id.fjh);
        this.M = (TextView) rootView.findViewById(R.id.ej4);
        this.N = rootView.findViewById(R.id.fiu);
        this.P = (TextView) rootView.findViewById(R.id.fis);
        WxRecyclerView wxRecyclerView = (WxRecyclerView) rootView.findViewById(R.id.lcb);
        Context context3 = wxRecyclerView.getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        wxRecyclerView.setLayoutManager(new FinderLinearLayoutManager(context3));
        od2.t0 t0Var = this.Q;
        wxRecyclerView.setAdapter(t0Var);
        this.R = wxRecyclerView;
        View view = this.K;
        if (view != null) {
            view.setOnClickListener(new n(this));
        }
        TextView textView = this.M;
        if (textView != null && (paint = textView.getPaint()) != null) {
            oj.o0(paint, 0.8f);
        }
        TextView textView2 = this.M;
        if (textView2 != null) {
            textView2.setOnClickListener(new o(this));
        }
        t0Var.f318568q = new r(this);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(this.f111497e));
        boolean z16 = false;
        if (s1VarB != null && (finderAuthInfo = s1VarB.field_authInfo) != null && finderAuthInfo.getAuthIconType() == 2) {
            z16 = true;
        }
        String string = null;
        if (z16) {
            TextView textView3 = this.P;
            if (textView3 != null) {
                if (textView3 != null && (context2 = textView3.getContext()) != null) {
                    string = context2.getString(R.string.e9a);
                }
                textView3.setText(string);
            }
        } else {
            TextView textView4 = this.P;
            if (textView4 != null) {
                if (textView4 != null && (context = textView4.getContext()) != null) {
                    string = context.getString(R.string.e9_);
                }
                textView4.setText(string);
            }
        }
        TextView textView5 = this.L;
        if (textView5 != null) {
            sj.a(textView5);
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void F() {
        super.F();
        dead();
    }

    public void U(String noticeId) {
        kotlin.jvm.internal.o.g(noticeId, "noticeId");
        if (W().C()) {
            m8 m8VarW = W();
            m8VarW.getClass();
            p6 p6Var = m8VarW.Q;
            if (p6Var != null) {
                LinkedList linkedList = p6Var.f318465f;
                if (linkedList != null) {
                    ah0.v.c0(linkedList, new m6(noticeId));
                }
                p6Var.notifyDataSetChanged();
            }
            TextView textView = m8VarW.L;
            if (textView == null) {
                return;
            }
            Resources resources = m8VarW.f111497e.getResources();
            Object[] objArr = new Object[1];
            p6 p6Var2 = m8VarW.Q;
            objArr[0] = p6Var2 != null ? Integer.valueOf(p6Var2.getItemCount()) : null;
            textView.setText(resources.getString(R.string.dyz, objArr));
        }
    }

    public final c6 V() {
        return (c6) ((oh5.n) this.Y).getValue();
    }

    public final m8 W() {
        return (m8) ((oh5.n) this.T).getValue();
    }

    public final void X(boolean z16) {
        if (C()) {
            g(z16);
        }
        if (W().C()) {
            m8 m8VarW = W();
            m8VarW.g(true);
            p6 p6Var = m8VarW.Q;
            if (p6Var != null) {
                LinkedList linkedList = p6Var.f318465f;
                if (linkedList != null) {
                    linkedList.clear();
                }
                p6Var.notifyDataSetChanged();
            }
        }
    }

    public void Z(yk2.a p16, androidx.lifecycle.j0 liveData, androidx.lifecycle.y liftCycle) {
        kotlin.jvm.internal.o.g(p16, "p");
        kotlin.jvm.internal.o.g(liveData, "liveData");
        kotlin.jvm.internal.o.g(liftCycle, "liftCycle");
        this.I = p16;
        od2.t0 t0Var = this.Q;
        t0Var.f318566o = p16;
        t0Var.f318567p = new a0(this);
        liveData.observe(liftCycle, new b0(this));
    }

    public void a0() throws Resources.NotFoundException {
        yk2.a aVar = this.I;
        if (aVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        LinkedList linkedListO = aVar.O();
        if (linkedListO == null || linkedListO.isEmpty()) {
            com.tencent.mm.plugin.finder.live.widget.d0.J((f1) ((oh5.n) this.U).getValue(), null, false, 0, 7, null);
        } else {
            com.tencent.mm.plugin.finder.live.widget.d0.J(this, null, false, 0, 7, null);
            alive();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public void g(boolean z16) {
        WxRecyclerView wxRecyclerView = this.R;
        if (wxRecyclerView != null) {
            wxRecyclerView.setVisibility(8);
        }
        super.g(z16);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int n() {
        return R.layout.amu;
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        r3 r3Var = this.W;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (i16 == 0 && i17 == 0) {
            nc ncVar = nc.f334681a;
            tb2.e eVar = nc.E;
            if (eVar != null) {
                zd2.c6 c6Var = (zd2.c6) eVar.a(zd2.c6.class);
                kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.feature.openim.api.INetSceneSearchOpenIMContact");
                c6Var.E3(this.f111497e, (o60.v) n1Var);
            }
        }
        rg0.j1.d().s(r41.e.CTRL_INDEX, this);
    }

    @Override // com.tencent.mm.plugin.finder.live.widget.d0
    public int q() {
        return 8;
    }
}
