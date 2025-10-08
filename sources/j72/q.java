package j72;

import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.view.kc;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.Html5Info;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import dz0.pa;
import java.io.IOException;
import java.util.ArrayList;
import md2.j4;
import org.json.JSONException;
import qb2.d4;
import wq4.b34;
import wq4.e14;
import wq4.f14;
import wq4.jb4;
import wq4.la0;
import wq4.ob4;
import wq4.tx1;
import wq4.uc0;
import wq4.ws1;
import wq4.ya4;
import wq4.zs1;
import y62.wk;
import zd2.k2;
import zd2.r4;

/* loaded from: classes3.dex */
public final class q implements View.OnClickListener {
    public ImageView A;
    public ImageView B;
    public TextView C;
    public g D;

    /* renamed from: d, reason: collision with root package name */
    public final View f278305d;

    /* renamed from: e, reason: collision with root package name */
    public final wk f278306e;

    /* renamed from: f, reason: collision with root package name */
    public final String f278307f;

    /* renamed from: g, reason: collision with root package name */
    public final int f278308g;

    /* renamed from: h, reason: collision with root package name */
    public ViewGroup f278309h;

    /* renamed from: i, reason: collision with root package name */
    public View f278310i;

    /* renamed from: m, reason: collision with root package name */
    public ImageView f278311m;

    /* renamed from: n, reason: collision with root package name */
    public TextView f278312n;

    /* renamed from: o, reason: collision with root package name */
    public TextView f278313o;

    /* renamed from: p, reason: collision with root package name */
    public TextView f278314p;

    /* renamed from: q, reason: collision with root package name */
    public TextView f278315q;

    /* renamed from: r, reason: collision with root package name */
    public WeImageView f278316r;

    /* renamed from: s, reason: collision with root package name */
    public TextView f278317s;

    /* renamed from: t, reason: collision with root package name */
    public WeImageView f278318t;

    /* renamed from: u, reason: collision with root package name */
    public TextView f278319u;

    /* renamed from: v, reason: collision with root package name */
    public View f278320v;

    /* renamed from: w, reason: collision with root package name */
    public View f278321w;

    /* renamed from: x, reason: collision with root package name */
    public ImageView f278322x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f278323y;

    /* renamed from: z, reason: collision with root package name */
    public TextView f278324z;

    public q(View root, wk controller) {
        kotlin.jvm.internal.o.g(root, "root");
        kotlin.jvm.internal.o.g(controller, "controller");
        this.f278305d = root;
        this.f278306e = controller;
        this.f278307f = controller.f432076m;
        this.f278308g = 1001;
        this.D = g.f278187d;
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(j72.q r19, wq4.ws1 r20, kotlin.coroutines.Continuation r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 386
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.q.a(j72.q, wq4.ws1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static final void b(q qVar, ya4 ya4Var) throws JSONException, Resources.NotFoundException {
        String str;
        qVar.getClass();
        if (ya4Var == null || (str = ya4Var.f415049e) == null) {
            str = "";
        }
        String str2 = str;
        boolean z16 = ya4Var != null && ya4Var.f415050f == 0;
        qVar.e(z16 ? g.f278195o : g.f278194n, str2, z16 ? R.color.UN_BW_100_Alpha_0_8 : R.color.aex, 17.0f, z16 ? R.drawable.f38529a50 : 0, false, z16);
    }

    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object c(j72.q r19, wq4.ws1 r20, kotlin.coroutines.Continuation r21) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 304
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.q.c(j72.q, wq4.ws1, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public static void g(q qVar, boolean z16, boolean z17, Integer num, int i16, Object obj) throws JSONException {
        String str;
        if ((i16 & 4) != 0) {
            num = null;
        }
        Integer num2 = num;
        if (!z16) {
            TextView textView = qVar.f278317s;
            if (textView != null) {
                textView.setVisibility(8);
            }
            WeImageView weImageView = qVar.f278318t;
            if (weImageView == null) {
                return;
            }
            weImageView.setVisibility(8);
            return;
        }
        TextView textView2 = qVar.f278317s;
        if (textView2 != null) {
            textView2.setVisibility(0);
        }
        WeImageView weImageView2 = qVar.f278318t;
        if (weImageView2 != null) {
            weImageView2.setVisibility(0);
        }
        t tVar = t.f278342a;
        ws1 ws1Var = qVar.f278306e.f432085v;
        if (ws1Var == null || (str = ws1Var.f413671d) == null) {
            str = "";
        }
        tVar.e(str, 20, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : num2);
    }

    public final void d() {
        ViewGroup viewGroup = this.f278309h;
        View view = this.f278305d;
        TextView textView = null;
        if (viewGroup == null) {
            viewGroup = (ViewGroup) view.findViewById(R.id.isr);
            if (viewGroup != null) {
                viewGroup.setOnClickListener(this);
            } else {
                viewGroup = null;
            }
        }
        this.f278309h = viewGroup;
        View viewFindViewById = this.f278310i;
        if (viewFindViewById == null) {
            if (viewGroup == null || (viewFindViewById = viewGroup.findViewById(R.id.pmq)) == null) {
                viewFindViewById = null;
            } else {
                viewFindViewById.setOnClickListener(this);
            }
        }
        this.f278310i = viewFindViewById;
        ImageView imageView = this.f278311m;
        if (imageView == null) {
            ViewGroup viewGroup2 = this.f278309h;
            imageView = viewGroup2 != null ? (ImageView) viewGroup2.findViewById(R.id.pmp) : null;
        }
        this.f278311m = imageView;
        TextView textView2 = this.f278312n;
        h12.f fVar = h12.f.f257991a;
        if (textView2 == null) {
            ViewGroup viewGroup3 = this.f278309h;
            if (viewGroup3 == null || (textView2 = (TextView) viewGroup3.findViewById(R.id.pmv)) == null) {
                textView2 = null;
            } else {
                Context context = textView2.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                h12.f.a(fVar, context, textView2, 17.0f, 0.0f, 8, null);
            }
        }
        this.f278312n = textView2;
        TextView textView3 = this.f278313o;
        if (textView3 == null) {
            ViewGroup viewGroup4 = this.f278309h;
            textView3 = viewGroup4 != null ? (TextView) viewGroup4.findViewById(R.id.dkf) : null;
        }
        this.f278313o = textView3;
        TextView textView4 = this.f278314p;
        if (textView4 == null) {
            ViewGroup viewGroup5 = this.f278309h;
            if (viewGroup5 == null || (textView4 = (TextView) viewGroup5.findViewById(R.id.f42736l62)) == null) {
                textView4 = null;
            } else {
                Context context2 = textView4.getContext();
                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                h12.f.a(fVar, context2, textView4, 22.0f, 0.0f, 8, null);
            }
        }
        this.f278314p = textView4;
        TextView textView5 = this.f278315q;
        if (textView5 == null) {
            ViewGroup viewGroup6 = this.f278309h;
            if (viewGroup6 == null || (textView5 = (TextView) viewGroup6.findViewById(R.id.f40415bx3)) == null) {
                textView5 = null;
            } else {
                textView5.setOnClickListener(this);
                Context context3 = textView5.getContext();
                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                h12.f.a(fVar, context3, textView5, 17.0f, 0.0f, 8, null);
                oj.o0(textView5.getPaint(), 0.8f);
            }
        }
        this.f278315q = textView5;
        WeImageView weImageView = this.f278316r;
        if (weImageView == null) {
            ViewGroup viewGroup7 = this.f278309h;
            if (viewGroup7 == null || (weImageView = (WeImageView) viewGroup7.findViewById(R.id.f40416bx4)) == null) {
                weImageView = null;
            } else {
                weImageView.setOnClickListener(this);
            }
        }
        this.f278316r = weImageView;
        TextView textView6 = this.f278317s;
        if (textView6 == null) {
            ViewGroup viewGroup8 = this.f278309h;
            if (viewGroup8 == null || (textView6 = (TextView) viewGroup8.findViewById(R.id.p_h)) == null) {
                textView6 = null;
            } else {
                textView6.setOnClickListener(this);
                Context context4 = textView6.getContext();
                kotlin.jvm.internal.o.f(context4, "getContext(...)");
                h12.f.a(fVar, context4, textView6, 14.0f, 0.0f, 8, null);
            }
        }
        this.f278317s = textView6;
        WeImageView weImageView2 = this.f278318t;
        if (weImageView2 == null) {
            ViewGroup viewGroup9 = this.f278309h;
            if (viewGroup9 == null || (weImageView2 = (WeImageView) viewGroup9.findViewById(R.id.p_i)) == null) {
                weImageView2 = null;
            } else {
                weImageView2.setOnClickListener(this);
            }
        }
        this.f278318t = weImageView2;
        TextView textView7 = this.f278319u;
        if (textView7 == null) {
            ViewGroup viewGroup10 = this.f278309h;
            if (viewGroup10 == null || (textView7 = (TextView) viewGroup10.findViewById(R.id.nfl)) == null) {
                textView7 = null;
            } else {
                Context context5 = textView7.getContext();
                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                h12.f.a(fVar, context5, textView7, 14.0f, 0.0f, 8, null);
            }
        }
        this.f278319u = textView7;
        TextView textView8 = (TextView) view.findViewById(R.id.f42310r41);
        if (textView8 != null) {
            Context context6 = textView8.getContext();
            kotlin.jvm.internal.o.f(context6, "getContext(...)");
            h12.f.a(fVar, context6, textView8, 17.0f, 0.0f, 8, null);
            textView = textView8;
        }
        this.C = textView;
        this.f278320v = view.findViewById(R.id.qzs);
        this.f278321w = view.findViewById(R.id.qyu);
        this.f278322x = (ImageView) view.findViewById(R.id.qyp);
        this.f278323y = (TextView) view.findViewById(R.id.qyt);
        this.f278324z = (TextView) view.findViewById(R.id.qyx);
        this.A = (ImageView) view.findViewById(R.id.qyr);
        ImageView imageView2 = (ImageView) view.findViewById(R.id.qyo);
        imageView2.setPivotX(0.0f);
        imageView2.setPivotY(0.0f);
        this.B = imageView2;
    }

    /* JADX WARN: Removed duplicated region for block: B:151:0x01d0  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void e(j72.g r19, java.lang.String r20, int r21, float r22, int r23, boolean r24, boolean r25) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 514
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: j72.q.e(j72.g, java.lang.String, int, float, int, boolean, boolean):void");
    }

    public final void f(int i16) {
        boolean zE = j4.f304079a.E();
        String str = this.f278307f;
        if (zE) {
            StringBuilder sb6 = new StringBuilder("setVisible:");
            sb6.append(i16);
            sb6.append(",winnerContainner visibility:");
            ViewGroup viewGroup = this.f278309h;
            sb6.append(viewGroup != null ? Integer.valueOf(viewGroup.getVisibility()) : null);
            m2.o(str, sb6.toString(), new Object[0]);
        } else {
            StringBuilder sb7 = new StringBuilder("setVisible:");
            sb7.append(i16);
            sb7.append(",winnerContainner visibility:");
            ViewGroup viewGroup2 = this.f278309h;
            sb7.append(viewGroup2 != null ? Integer.valueOf(viewGroup2.getVisibility()) : null);
            m2.j(str, sb7.toString(), null);
        }
        if (this.f278309h == null) {
            d();
        }
        ViewGroup viewGroup3 = this.f278309h;
        if (viewGroup3 == null) {
            return;
        }
        viewGroup3.setVisibility(i16);
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r10v2, types: [com.tencent.mm.protobuf.e, wq4.f14] */
    /* JADX WARN: Type inference failed for: r2v28 */
    /* JADX WARN: Type inference failed for: r2v3 */
    /* JADX WARN: Type inference failed for: r2v5 */
    /* JADX WARN: Type inference failed for: r5v14 */
    /* JADX WARN: Type inference failed for: r5v2 */
    /* JADX WARN: Type inference failed for: r5v23 */
    /* JADX WARN: Type inference failed for: r5v4 */
    /* JADX WARN: Type inference failed for: r5v6 */
    /* JADX WARN: Type inference failed for: r5v7 */
    /* JADX WARN: Type inference failed for: r9v1 */
    /* JADX WARN: Type inference failed for: r9v11 */
    /* JADX WARN: Type inference failed for: r9v2 */
    /* JADX WARN: Type inference failed for: r9v29 */
    /* JADX WARN: Type inference failed for: r9v3 */
    /* JADX WARN: Type inference failed for: r9v4 */
    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException, IOException {
        String str;
        ob4 ob4Var;
        jb4 jb4Var;
        jb4 jb4Var2;
        String str2;
        String str3;
        String str4;
        jb4 jb4Var3;
        wk wkVar;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultWinnerPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Integer numValueOf = view != null ? Integer.valueOf(view.getId()) : null;
        ?? r56 = (numValueOf != null && numValueOf.intValue() == R.id.p_h) || (numValueOf != null && numValueOf.intValue() == R.id.p_i);
        t tVar = t.f278342a;
        wk wkVar2 = this.f278306e;
        if (r56 == true) {
            ws1 ws1Var = wkVar2.f432085v;
            if (ws1Var != null) {
                String str5 = ws1Var.f413671d;
                String str6 = str5 == null ? "" : str5;
                r4 r4Var = (r4) wkVar2.business(r4.class);
                String str7 = ws1Var.f413671d;
                if (str7 == null) {
                    str7 = "";
                }
                Object objB3 = r4Var.B3(str7);
                zs1 zs1Var = objB3 instanceof zs1 ? (zs1) objB3 : null;
                r4 r4Var2 = (r4) wkVar2.business(r4.class);
                String str8 = ws1Var.f413671d;
                Object objB32 = r4Var2.B3(str8 != null ? str8 : "");
                wkVar = wkVar2;
                tVar.e(str6, 21, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : tVar.a(ws1Var, zs1Var, objB32 instanceof tx1 ? (tx1) objB32 : null));
            } else {
                wkVar = wkVar2;
            }
            wkVar.Q3(this.f278309h);
        } else if (numValueOf != null && numValueOf.intValue() == R.id.pmq) {
            di5.l lVar = wkVar2.f432087x;
            if (lVar != null) {
                lVar.invoke(Boolean.FALSE);
            }
            wkVar2.N3();
        } else {
            if (((numValueOf != null && numValueOf.intValue() == R.id.f40416bx4) || (numValueOf != null && numValueOf.intValue() == R.id.f40415bx3)) != false) {
                ws1 ws1Var2 = wkVar2.f432085v;
                ?? r96 = (ws1Var2 == null || (jb4Var3 = ws1Var2.f413673f) == null || jb4Var3.f402246g != 1) ? false : true;
                View view2 = this.f278305d;
                String str9 = this.f278307f;
                if (r96 == true) {
                    r4 r4Var3 = (r4) wkVar2.business(r4.class);
                    ws1 ws1Var3 = wkVar2.f432085v;
                    if (ws1Var3 == null || (str2 = ws1Var3.f413671d) == null) {
                        str2 = "";
                    }
                    Object objB33 = r4Var3.B3(str2);
                    zs1 zs1Var2 = objB33 instanceof zs1 ? (zs1) objB33 : null;
                    if (zs1Var2 == null) {
                        m2.e(str9, "claim prize,but coupon info is empty!", null);
                    } else {
                        b34 b34Var = zs1Var2.f416358e;
                        com.tencent.mm.protobuf.g gVar = b34Var != null ? b34Var.f395275g : null;
                        if (gVar == null) {
                            m2.e(str9, "claim prize,but jump_info is empty!", null);
                        } else if (zs1Var2.f416357d == 2) {
                            ws1 ws1Var4 = wkVar2.f432085v;
                            tVar.e((ws1Var4 == null || (str4 = ws1Var4.f413671d) == null) ? "" : str4, 18, (28 & 4) != 0 ? null : b34Var != null ? b34Var.f395272d : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                            ki2.h hVar = ki2.h.f289923a;
                            Context context = view2.getContext();
                            kotlin.jvm.internal.o.f(context, "getContext(...)");
                            uc0 uc0Var = new uc0();
                            try {
                                uc0Var.parseFrom(gVar.g());
                            } catch (Exception e16) {
                                m2.m("safeParser", "", e16);
                            }
                            hVar.e(context, uc0Var, 1177);
                        } else {
                            ws1 ws1Var5 = wkVar2.f432085v;
                            if (ws1Var5 == null || (str3 = ws1Var5.f413671d) == null) {
                                str3 = "";
                            }
                            tVar.e(str3, 16, (28 & 4) != 0 ? null : b34Var != null ? b34Var.f395272d : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                            kc kcVar = wkVar2.f208501e;
                            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                            if (k0Var != null) {
                                byte[] bArrR0 = x8.r0();
                                String str10 = "live_milestone_lottery:" + ((zd2.x0) wkVar2.business(zd2.x0.class)).f444317q.getLong(0) + ':' + ((zd2.v0) wkVar2.business(zd2.v0.class)).f444185n + "::" + ((zd2.v0) wkVar2.business(zd2.v0.class)).f444144f2 + ':' + bArrR0 + ':' + ((zd2.v0) wkVar2.business(zd2.v0.class)).E3 + ':';
                                d4 d4Var = d4.f334257a;
                                Context context2 = k0Var.getContext();
                                kotlin.jvm.internal.o.f(context2, "getContext(...)");
                                tb2.e buContext = k0Var.getBuContext();
                                uk2.b2 b2Var = uk2.b2.f373613a;
                                Context context3 = k0Var.getContext();
                                kotlin.jvm.internal.o.f(context3, "getContext(...)");
                                la0 la0Var = new la0();
                                try {
                                    la0Var.parseFrom(gVar.g());
                                } catch (Exception e17) {
                                    m2.m("safeParser", "", e17);
                                }
                                kotlin.jvm.internal.o.d(bArrR0);
                                d4Var.o(context2, buContext, b2Var.d(context3, la0Var, 1177, bArrR0, str10, k0Var.getBuContext()), k0Var);
                            }
                        }
                    }
                } else {
                    if (((ws1Var2 == null || (jb4Var2 = ws1Var2.f413673f) == null || jb4Var2.f402246g != 2) ? false : true) == true) {
                        wkVar2.N3();
                        e14 e14Var = new e14();
                        e14Var.set(2, view2.getContext().getString(R.string.f47467dj5));
                        e14Var.set(4, Boolean.FALSE);
                        ((k2) wkVar2.business(k2.class)).f443873p.postValue(e14Var);
                    } else {
                        if (((ws1Var2 == null || (jb4Var = ws1Var2.f413673f) == null || jb4Var.f402246g != 4) ? false : true) == true) {
                            Context context4 = view.getContext();
                            kotlin.jvm.internal.o.f(context4, "getContext(...)");
                            int i16 = this.f278308g;
                            Intent intent = new Intent();
                            intent.putExtra("launch_from_select_addr", true);
                            intent.putExtra("enter_scene_address", 3);
                            oq4.l.o(context4, "address", ".ui.WalletSelectAddrUI", intent, i16, false);
                        } else {
                            String str11 = (ws1Var2 == null || (ob4Var = ws1Var2.f413676i) == null) ? null : ob4Var.f406419d;
                            tVar.e((ws1Var2 == null || (str = ws1Var2.f413671d) == null) ? "" : str, 12, (28 & 4) != 0 ? null : null, (28 & 8) != 0 ? null : null, (28 & 16) != 0 ? null : null);
                            if (str11 == null || str11.length() == 0) {
                                m2.e(str9, "claim prize,but red packet uri is empty!", null);
                            } else {
                                bv4.m mVarC = bv4.n0.c(pa.class);
                                kotlin.jvm.internal.o.f(mVarC, "getService(...)");
                                pa paVar = (pa) mVarC;
                                Context context5 = view.getContext();
                                kotlin.jvm.internal.o.f(context5, "getContext(...)");
                                ?? f14Var = new f14();
                                FinderJumpInfo finderJumpInfo = new FinderJumpInfo();
                                Html5Info html5Info = new Html5Info();
                                html5Info.setUrl(str11);
                                finderJumpInfo.setHtml5_info(html5Info);
                                finderJumpInfo.setJumpinfo_type(2);
                                f14Var.set(1, finderJumpInfo);
                                pa.Mf(paVar, context5, f14Var, null, null, 8, null);
                            }
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/controller/milestonelottery/LiveMileStoneLotteryResultWinnerPage", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
