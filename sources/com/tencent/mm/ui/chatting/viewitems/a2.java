package com.tencent.mm.ui.chatting.viewitems;

import android.app.Activity;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewStub;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.RecordOperationEvent;
import com.tencent.mm.ui.MMImageView;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.regex.Pattern;
import wq4.bl0;
import wq4.s95;
import wq4.zk0;

/* loaded from: classes7.dex */
public final class a2 extends g0 {
    public static final int[] G0 = {R.id.bpy, R.id.bpz, R.id.bq0, R.id.bq1, R.id.bq2};
    public TextView A;
    public TextView A0;
    public TextView B;
    public TextView B0;
    public ViewStub C;
    public LinearLayout D;
    public ImageView E;
    public gt E0;
    public ImageView F;
    public ImageView G;
    public TextView H;
    public ImageView I;

    /* renamed from: J */
    public ImageView f190486J;
    public ImageView K;
    public ImageView L;
    public TextView M;
    public TextView N;
    public ViewStub O;
    public LinearLayout P;
    public TextView Q;
    public TextView R;
    public ImageView S;
    public ImageView T;
    public ImageView U;
    public TextView V;
    public ImageView W;
    public ViewStub X;
    public LinearLayout Y;
    public MMNeat7extView Z;

    /* renamed from: a0 */
    public ImageView f190487a0;

    /* renamed from: b */
    public MMImageView f190488b;

    /* renamed from: b0 */
    public ImageView f190489b0;

    /* renamed from: c */
    public MMNeat7extView f190490c;

    /* renamed from: c0 */
    public ImageView f190491c0;

    /* renamed from: d */
    public TextView f190492d;

    /* renamed from: d0 */
    public TextView f190493d0;

    /* renamed from: e */
    public TextView f190494e;

    /* renamed from: e0 */
    public TextView f190495e0;

    /* renamed from: f */
    public ImageView f190496f;

    /* renamed from: f0 */
    public TextView f190497f0;

    /* renamed from: g */
    public ImageView f190498g;

    /* renamed from: g0 */
    public LinearLayout f190499g0;

    /* renamed from: h */
    public TextView f190500h;

    /* renamed from: h0 */
    public LinearLayout f190501h0;

    /* renamed from: i */
    public LinearLayout f190502i;

    /* renamed from: i0 */
    public ImageView f190503i0;

    /* renamed from: j */
    public TextView f190504j;

    /* renamed from: j0 */
    public TextView f190505j0;

    /* renamed from: k */
    public ImageView f190506k;

    /* renamed from: k0 */
    public TextView f190507k0;

    /* renamed from: l */
    public TextView f190508l;

    /* renamed from: l0 */
    public ImageView f190509l0;

    /* renamed from: m */
    public ImageView f190510m;

    /* renamed from: m0 */
    public RelativeLayout f190511m0;

    /* renamed from: n */
    public LinearLayout f190512n;

    /* renamed from: n0 */
    public LinearLayout f190513n0;

    /* renamed from: o */
    public LinearLayout f190514o;

    /* renamed from: o0 */
    public TextView f190515o0;

    /* renamed from: p */
    public RelativeLayout f190516p;

    /* renamed from: p0 */
    public ViewStub f190517p0;

    /* renamed from: q */
    public ViewGroup f190518q;

    /* renamed from: q0 */
    public LinearLayout f190519q0;

    /* renamed from: r */
    public LinearLayout f190520r;

    /* renamed from: r0 */
    public View f190521r0;

    /* renamed from: s */
    public LinearLayout f190522s;

    /* renamed from: s0 */
    public ViewGroup f190523s0;

    /* renamed from: t */
    public ViewStub f190524t;

    /* renamed from: t0 */
    public ImageView f190525t0;

    /* renamed from: u */
    public ImageView f190526u;

    /* renamed from: u0 */
    public ImageView f190527u0;

    /* renamed from: v */
    public ViewStub f190528v;

    /* renamed from: v0 */
    public ImageView f190529v0;

    /* renamed from: w */
    public LinearLayout f190530w;

    /* renamed from: w0 */
    public TextView f190531w0;

    /* renamed from: x */
    public ImageView f190532x;

    /* renamed from: x0 */
    public ImageView f190533x0;

    /* renamed from: y */
    public TextView f190534y;

    /* renamed from: y0 */
    public TextView f190535y0;

    /* renamed from: z */
    public ImageView f190536z;

    /* renamed from: z0 */
    public ImageView f190537z0;
    public int C0 = 0;
    public boolean D0 = true;
    public int F0 = Integer.MAX_VALUE;

    public a2() {
        new ArrayList();
    }

    public static void a(a2 a2Var, rn0.q qVar) {
        String str = qVar.f347499y;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        wu0.f fVar = new wu0.f();
        fVar.f417294o = R.color.i1;
        fVar.f417303x = i1.j();
        fVar.f417282c = true;
        fVar.f417280a = true;
        vu0.a.b().h(str, a2Var.f190488b, fVar.a());
    }

    public static void c(final nx4.c cVar, tz4.w0 w0Var, final rn0.q qVar, com.tencent.mm.storage.i8 i8Var, final rn0.f fVar) {
        w0Var.d(new a2$$a());
        List list = pi.f192083a;
        final d dVar = d.BizShareCardUiType_Pic;
        if (rn0.f.f(fVar.f347255b) && fVar.f347257d > 0) {
            dVar = d.BizShareCardUiType_video;
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$l
            @Override // tz4.r0
            public final void a(g0 g0Var) throws Resources.NotFoundException {
                a2 a2Var = (a2) g0Var;
                if (a2Var.f190519q0 == null || a2Var.f190517p0 == null || a2Var.f190521r0 == null || a2Var.f190525t0 == null || a2Var.f190523s0 == null) {
                    return;
                }
                wu0.f fVar2 = new wu0.f();
                ImageView imageView = a2Var.f190527u0;
                nx4.c cVar2 = cVar;
                if (imageView != null) {
                    imageView.setImageDrawable(com.tencent.mm.ui.gk.e(cVar2.g(), R.raw.picture_filled, is4.a.d(cVar2.g(), R.color.FG_4)));
                    a2Var.f190527u0.setVisibility(8);
                }
                a2Var.f190523s0.setBackgroundColor(cVar2.g().getResources().getColor(R.color.b));
                fVar2.f417294o = R.color.a9e;
                fVar2.f417303x = i1.j();
                fVar2.f417281b = true;
                rn0.f fVar3 = fVar;
                fVar2.f417285f = com.tencent.mm.plugin.brandservice.ui.timeline.preload.y1.b(fVar3.f347267n);
                fVar2.f417280a = true;
                vu0.a.b().i(fVar3.f347267n, a2Var.f190525t0, fVar2.a(), new c2(fVar3, a2Var));
                TextView textView = a2Var.f190531w0;
                rn0.q qVar2 = qVar;
                if (textView != null) {
                    textView.setVisibility(0);
                    a2Var.f190531w0.setText(qVar2.f347423f);
                }
                Activity activityG = cVar2.g();
                String str = qVar2.f347487v;
                ImageView imageView2 = a2Var.f190533x0;
                TextView textView2 = a2Var.f190535y0;
                String str2 = fVar3.f347271r;
                pi.e(activityG, str, imageView2, textView2, true, str2 != null && str2.equals("1"), false);
                d dVar2 = d.BizShareCardUiType_video;
                d dVar3 = dVar;
                if (dVar3 == dVar2) {
                    ImageView imageView3 = a2Var.f190529v0;
                    if (imageView3 != null) {
                        imageView3.setVisibility(0);
                    }
                    TextView textView3 = a2Var.B0;
                    if (textView3 != null) {
                        textView3.setVisibility(0);
                        TextView textView4 = a2Var.B0;
                        int i16 = fVar3.f347257d;
                        if (i16 == -1) {
                            i16 = 0;
                        }
                        textView4.setText(rn0.f0.d(i16));
                    }
                    TextView textView5 = a2Var.A0;
                    if (textView5 != null) {
                        textView5.setVisibility(8);
                    }
                    ImageView imageView4 = a2Var.f190537z0;
                    if (imageView4 != null) {
                        imageView4.setVisibility(8);
                    }
                } else if (dVar3 == d.BizShareCardUiType_Pic) {
                    ImageView imageView5 = a2Var.f190529v0;
                    if (imageView5 != null) {
                        imageView5.setVisibility(8);
                    }
                    TextView textView6 = a2Var.B0;
                    if (textView6 != null) {
                        textView6.setVisibility(8);
                    }
                    TextView textView7 = a2Var.A0;
                    if (textView7 != null) {
                        textView7.setVisibility(0);
                        a2Var.A0.setText(String.format("%d", Integer.valueOf(fVar3.f347270q)));
                    }
                    ImageView imageView6 = a2Var.f190537z0;
                    if (imageView6 != null) {
                        imageView6.setVisibility(0);
                    }
                }
                a2Var.f190519q0.setVisibility(0);
            }
        });
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$w
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                int i16;
                a2 a2Var = (a2) g0Var;
                rn0.f fVar2 = fVar;
                float f16 = fVar2.f347268o;
                float f17 = fVar2.f347269p;
                double dA = pi.a(dVar.ordinal(), f16, f17);
                int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, x61.r.CTRL_INDEX);
                if (dA > 1.0d) {
                    iB = (int) (iB * dA);
                    i16 = iB;
                } else {
                    i16 = (int) (iB / dA);
                }
                if (f16 / f17 < 0.33f) {
                    pi.i(a2Var.f190525t0);
                } else {
                    pi.f(a2Var.f190525t0);
                }
                if (a2Var.f190523s0.getLayoutParams() != null) {
                    LinearLayout.LayoutParams layoutParams = (LinearLayout.LayoutParams) a2Var.f190523s0.getLayoutParams();
                    layoutParams.width = iB;
                    layoutParams.height = i16;
                    a2Var.f190523s0.setLayoutParams(layoutParams);
                }
                if (a2Var.f190518q.getLayoutParams() != null) {
                    a2Var.f190518q.getLayoutParams().width = -2;
                    a2Var.f190518q.requestLayout();
                }
            }
        });
    }

    public static void d(nx4.c cVar, a2 a2Var, rn0.q qVar) throws Resources.NotFoundException {
        String strL = qVar.l(cVar.g(), false);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strL)) {
            return;
        }
        a2Var.f190502i.setVisibility(0);
        a2Var.f190494e.setVisibility(0);
        a2Var.f190496f.setVisibility(0);
        a2Var.f190494e.setText(strL);
        int i16 = qVar.f347454m2;
        if (i16 == 0) {
            a2Var.f190496f.setImageResource(R.raw.my_life_around_default_icon);
        } else if (1 == i16 || !com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347470q2)) {
            ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347470q2) ? qVar.f347502y2 : qVar.f347470q2, new e2(a2Var));
        }
    }

    public static void e(final nx4.c cVar, tz4.w0 w0Var, final rn0.q qVar, com.tencent.mm.storage.i8 i8Var, boolean z16) {
        final Bitmap bitmapE0;
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$c
            @Override // tz4.r0
            public final void a(g0 g0Var) throws Exception {
                final a2 a2Var = (a2) g0Var;
                a2Var.n(a2Var.f190520r);
                a2Var.o(a2Var.Y, a2Var.X, new o0.a() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$b0
                    @Override // o0.a
                    public final Object apply(Object obj) {
                        LinearLayout linearLayout = (LinearLayout) obj;
                        a2 a2Var2 = a2Var;
                        a2Var2.Y = linearLayout;
                        a2Var2.m(linearLayout);
                        return null;
                    }
                });
                a2Var.f190501h0.setVisibility(0);
                rn0.q qVar2 = qVar;
                String str = qVar2.f347423f;
                if (str == null || str.length() <= 0) {
                    a2Var.n(a2Var.Z);
                    return;
                }
                a2Var.Z.setMaxLines(2);
                a2Var.Z.setVisibility(0);
                a2Var.Z.b(qVar2.m());
            }
        });
        final rn0.f fVar = (rn0.f) qVar.x(rn0.f.class);
        final String strD = rn0.f0.d(fVar != null ? fVar.f347257d : 0);
        if (com.tencent.mm.sdk.platformtools.x8.K0(strD)) {
            w0Var.d(new a2$$e());
        } else {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$d
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    a2Var.f190495e0.setVisibility(0);
                    a2Var.f190495e0.setText(strD);
                }
            });
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$f
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                a2 a2Var = (a2) g0Var;
                a2Var.f190491c0.setVisibility(0);
                rn0.f fVar2 = fVar;
                if (fVar2 != null) {
                    if ((fVar2.f347262i & 1) != 0) {
                        a2Var.n(a2Var.f190495e0);
                        a2Var.n(a2Var.f190491c0);
                    }
                }
                Activity activityG = cVar.g();
                rn0.q qVar2 = qVar;
                pi.d(activityG, qVar2.f347487v, a2Var.f190489b0, a2Var.f190493d0);
                pi.g(a2Var.f190497f0, qVar2, "MicroMsg.AppMsgViewHolder");
            }
        });
        int iH = is4.a.h(cVar.g(), R.dimen.sa) - is4.a.b(cVar.g(), 24);
        int i16 = (iH * 9) / 16;
        if (is4.a.q(cVar.g()) > 1.0f) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$g
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    int iB = (int) ((((a2Var.C0 / js4.e.f284028g) - (is4.a.b(r1.g(), 29) * is4.a.q(cVar.g()))) * 9.0f) / 16.0f);
                    if (a2Var.f190511m0.getLayoutParams().height != iB) {
                        a2Var.f190511m0.getLayoutParams().height = iB;
                        a2Var.f190511m0.requestLayout();
                    }
                }
            });
        }
        if (!z16 && com.tencent.mm.sdk.platformtools.x8.K0(qVar.f347499y)) {
            if (x1.b(i8Var, i8Var.I0())) {
                bitmapE0 = null;
            } else {
                ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
                bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(i8Var, i8Var.I0(), is4.a.g(cVar.g()), false);
            }
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$i
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    Bitmap bitmap = bitmapE0;
                    if (bitmap == null || bitmap.isRecycled()) {
                        a2Var.f190487a0.setImageResource(R.color.i1);
                    } else {
                        a2Var.f190487a0.setImageBitmap(bitmap);
                    }
                }
            });
            return;
        }
        final String strB = vj.c.b(qVar.f347499y, 4, true);
        final wu0.f fVar2 = new wu0.f();
        fVar2.f417294o = R.color.i1;
        fVar2.f417303x = i1.j();
        fVar2.f417282c = true;
        fVar2.f417285f = au.a.b(strB);
        fVar2.f417289j = iH;
        fVar2.f417290k = i16;
        fVar2.f417305z = new xp4.m0(4);
        fVar2.A = new xp4.v(4);
        fVar2.f417280a = true;
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$h
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                vu0.a.b().h(strB, ((a2) g0Var).f190487a0, fVar2.a());
            }
        });
    }

    public static void f(final nx4.c cVar, tz4.w0 w0Var, rn0.q qVar, final com.tencent.mm.storage.i8 i8Var, boolean z16) {
        final String string;
        boolean z17;
        final String strReplaceAll;
        String str;
        String string2;
        Iterator it;
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        dl.hq hqVar = recordOperationEvent.f52012g;
        hqVar.f213060a = 0;
        hqVar.f213061b = qVar.f347428g0;
        recordOperationEvent.e();
        s95 s95Var = recordOperationEvent.f52013h.f213178a;
        w0Var.d(new a2$$d0());
        final zk0[] zk0VarArr = new zk0[4];
        if (s95Var != null) {
            String strTrim = s95Var.f409734e;
            String str2 = qVar.f347427g;
            boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
            if (strTrim == null) {
                strTrim = str2;
            }
            LinkedList linkedList = s95Var.f409735f;
            Iterator it5 = linkedList.iterator();
            int i16 = 0;
            boolean z19 = false;
            String strReplaceAll2 = null;
            while (it5.hasNext()) {
                zk0 zk0Var = (zk0) it5.next();
                if (!com.tencent.mm.plugin.fav.ui.q5.e(zk0Var) || com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.G1)) {
                    it = it5;
                } else {
                    it = it5;
                    if (zk0Var.G1.equals("WeNoteHtmlFile")) {
                        it5 = it;
                    }
                }
                int i17 = zk0Var.I;
                if (i17 != 1) {
                    if (i17 == 2) {
                        if (z16) {
                            w0Var.d(new a2$$e0());
                        }
                        if (i16 < 4) {
                            zk0VarArr[i16] = zk0Var;
                        }
                        i16++;
                    }
                } else if (!z19) {
                    String str3 = zk0Var.f416081f;
                    if (!com.tencent.mm.sdk.platformtools.x8.K0(str3)) {
                        if (!com.tencent.mm.sdk.platformtools.x8.K0(str3.replaceAll("\n", "").trim())) {
                            strReplaceAll2 = zk0Var.f416081f.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
                        }
                        z19 = true;
                    }
                }
                it5 = it;
            }
            if (strReplaceAll2 != null) {
                String[] strArrSplit = strReplaceAll2.split("\n", 2);
                ArrayList arrayList = new ArrayList();
                if (strArrSplit.length > 0) {
                    int length = strArrSplit.length;
                    str = strReplaceAll2;
                    int i18 = 0;
                    while (i18 < length) {
                        int i19 = length;
                        String str4 = strArrSplit[i18];
                        if (str4.length() > 0) {
                            arrayList.add(str4);
                        }
                        i18++;
                        length = i19;
                    }
                } else {
                    str = strReplaceAll2;
                }
                z17 = arrayList.size() == 1;
                if (arrayList.size() == 1 && linkedList.size() == 2) {
                    string2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ce2);
                    strTrim = str;
                } else if (i16 > 0) {
                    string2 = (String) arrayList.get(0);
                    strTrim = arrayList.size() > 1 ? (String) arrayList.get(1) : null;
                } else {
                    String str5 = (String) arrayList.get(0);
                    if (com.tencent.mm.sdk.platformtools.x8.K0(strTrim)) {
                        strTrim = str;
                    }
                    if (strTrim != null) {
                        String[] strArrSplit2 = strTrim.split(Pattern.quote(str5), 2);
                        strTrim = strArrSplit2[0].trim();
                        if (strArrSplit2.length > 1) {
                            strTrim = (strArrSplit2[0].trim() + "\n" + strArrSplit2[1].trim()).trim();
                        }
                    } else {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgViewHolder", "xml maybe error: %s", qVar.f347428g0);
                    }
                    string2 = str5;
                }
                string = string2.trim();
            } else {
                string = com.tencent.mm.sdk.platformtools.a3.f181960a.getString(R.string.ce2);
                z17 = false;
            }
            if (string != null) {
                string = string.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
            }
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$f0
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    a2Var.f190504j.setText(((w90.e) xVar).Ia(a2Var.f190504j.getContext(), string, (int) a2Var.f190504j.getTextSize()));
                }
            });
            if (strTrim == null || strTrim.length() <= 100) {
                strReplaceAll = strTrim;
            } else {
                boolean z26 = com.tencent.mm.smiley.p0.f182848d;
                strReplaceAll = strTrim.substring(0, com.tencent.mm.smiley.k0.f182819a.h(strTrim, 0, 100)).replaceAll("&lt;", "<").replaceAll("&gt;", ">");
            }
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$g0
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    a2Var.f190492d.setText(((w90.e) xVar).Ia(a2Var.f190492d.getContext(), strReplaceAll, (int) a2Var.f190492d.getTextSize()));
                }
            });
            final int i26 = i16;
            final boolean z27 = z17;
            final boolean z28 = z19;
            final String str6 = strReplaceAll;
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$h0
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    int[] iArr;
                    int i27;
                    int i28;
                    a2$$h0 a2__h0 = this;
                    a2 a2Var = (a2) g0Var;
                    int i29 = 0;
                    int i36 = i26;
                    if (i36 <= 0) {
                        a2Var.n(a2Var.f190524t);
                        a2Var.f190526u.setVisibility(0);
                        return;
                    }
                    a2Var.n(a2Var.f190516p);
                    int i37 = 1;
                    if (z27 || !z28 || com.tencent.mm.sdk.platformtools.x8.K0(str6)) {
                        a2Var.n(a2Var.f190492d);
                        a2Var.f190504j.setMaxLines(2);
                    } else {
                        a2Var.f190492d.setMaxLines(1);
                        a2Var.f190492d.setVisibility(0);
                        a2Var.f190504j.setMaxLines(1);
                    }
                    a2Var.n(a2Var.f190526u);
                    a2Var.f190524t.setLayoutResource(R.layout.w3);
                    try {
                        LinearLayout linearLayout = a2Var.f190522s;
                        if (linearLayout == null) {
                            a2Var.f190522s = (LinearLayout) a2Var.f190524t.inflate();
                        } else {
                            linearLayout.setVisibility(0);
                        }
                    } catch (Exception unused) {
                        a2Var.f190524t.setVisibility(0);
                    }
                    int i38 = i36 > 4 ? 4 : i36;
                    com.tencent.mm.storage.i8 i8Var2 = i8Var;
                    String strV0 = i8Var2.V0();
                    long msgId = i8Var2.getMsgId();
                    int i39 = 0;
                    while (true) {
                        iArr = a2.G0;
                        if (i39 > 4) {
                            break;
                        }
                        MMImageView mMImageView = (MMImageView) a2Var.f190522s.findViewById(iArr[i39]);
                        if (mMImageView != null) {
                            mMImageView.setImageDrawable(null);
                            mMImageView.setVisibility(8);
                        }
                        i39++;
                    }
                    ImageView imageView = (ImageView) a2Var.f190522s.findViewById(R.id.bq3);
                    TextView textView = (TextView) a2Var.f190522s.findViewById(R.id.bpx);
                    if (imageView != null) {
                        imageView.setVisibility(8);
                    }
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    int i46 = 0;
                    while (i46 < i38) {
                        MMImageView mMImageView2 = i38 == i37 ? (MMImageView) a2Var.f190522s.findViewById(iArr[i46]) : (MMImageView) a2Var.f190522s.findViewById(iArr[i46 + 1]);
                        mMImageView2.setVisibility(i29);
                        zk0 zk0Var2 = zk0VarArr[i46];
                        String strH = oh3.g2.H(zk0Var2, strV0, msgId, i37);
                        int dimension = (int) cVar.q().getDimension(R.dimen.a6);
                        String strB = hu0.x1.b("downappthumb", zk0Var2.f416118x0, strV0, "" + zk0Var2.T);
                        if (strB != null) {
                            iu0.a aVar = new iu0.a(strB);
                            if (com.tencent.mm.sdk.platformtools.x8.K0(zk0Var2.U1)) {
                                String str7 = zk0Var2.f416093m;
                                if (str7 == null) {
                                    str7 = "";
                                }
                                aVar.f272435c = str7;
                                String str8 = zk0Var2.f416085h;
                                if (str8 == null) {
                                    str8 = "";
                                }
                                aVar.f272434b = str8;
                                aVar.f272436d = 1;
                            } else {
                                String str9 = zk0Var2.Y1;
                                if (str9 == null) {
                                    str9 = "";
                                }
                                aVar.f272435c = str9;
                                String str10 = zk0Var2.U1;
                                if (str10 == null) {
                                    str10 = "";
                                }
                                aVar.f272434b = str10;
                                String str11 = zk0Var2.W1;
                                if (str11 == null) {
                                    str11 = "";
                                }
                                aVar.f272443k = str11;
                                aVar.f272436d = 19;
                            }
                            String str12 = zk0Var2.X;
                            if (str12 == null) {
                                str12 = "";
                            }
                            aVar.f272438f = str12;
                            aVar.f272439g = zk0Var2.f416118x0;
                            aVar.f272442j = strV0 == null ? "" : strV0;
                            aVar.f272437e = strH != null ? strH : "";
                            pe0.k kVar = new pe0.k(dimension, dimension);
                            i28 = 1;
                            if (i38 == 1) {
                                kVar.f326715e = R.raw.chatting_note_default_img_one;
                            } else {
                                kVar.f326715e = R.raw.chatting_note_default_img;
                            }
                            hn.b.a(aVar, mMImageView2, kVar);
                        } else {
                            i28 = 1;
                        }
                        i46++;
                        a2__h0 = this;
                        i37 = i28;
                        i29 = 0;
                    }
                    ImageView imageView2 = (ImageView) a2Var.f190522s.findViewById(R.id.bq3);
                    TextView textView2 = (TextView) a2Var.f190522s.findViewById(R.id.bpx);
                    if (textView2 != null) {
                        i27 = 0;
                        textView2.setTextSize(0, com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDimensionPixelSize(R.dimen.j3));
                    } else {
                        i27 = 0;
                    }
                    if (i36 > 4) {
                        if (imageView2 != null) {
                            imageView2.setVisibility(i27);
                        }
                        if (textView2 != null) {
                            textView2.setText("(" + i36 + ")");
                            textView2.setVisibility(0);
                        }
                    }
                }
            });
        }
    }

    public static void g(nx4.c cVar, tz4.w0 w0Var, final rn0.q qVar) {
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$i0
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                a2 a2Var = (a2) g0Var;
                a2Var.f190492d.setMaxLines(3);
                rn0.q qVar2 = qVar;
                String str = qVar2.f347423f;
                if (str == null || str.length() <= 0) {
                    a2Var.f190504j.setVisibility(8);
                } else {
                    a2Var.f190490c.setVisibility(8);
                    a2Var.f190504j.setVisibility(0);
                    a2Var.f190504j.setMaxLines(2);
                    a2Var.f190504j.setText(qVar2.f347423f);
                }
                if (com.tencent.mm.sdk.platformtools.x8.K0(qVar2.f347491w)) {
                    return;
                }
                a2Var.f190502i.setVisibility(0);
                a2Var.f190494e.setVisibility(0);
                a2Var.f190494e.setText(qVar2.f347491w);
            }
        });
        final rn0.i iVar = (rn0.i) qVar.x(rn0.i.class);
        if (iVar != null && !com.tencent.mm.sdk.platformtools.x8.K0(iVar.f347303n)) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$j0
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    a2Var.f190496f.setVisibility(0);
                    ((c30.i) ((d30.m0) bv4.n0.c(d30.m0.class))).sa(iVar.f347303n, new g2(a2Var));
                }
            });
        }
        final String str = qVar.f347499y;
        if (com.tencent.mm.sdk.platformtools.x8.K0(str)) {
            return;
        }
        final wu0.f fVar = new wu0.f();
        fVar.f417294o = R.color.i1;
        fVar.f417303x = i1.j();
        fVar.f417282c = true;
        fVar.f417280a = true;
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$b
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                vu0.a.b().h(str, ((a2) g0Var).f190488b, fVar.a());
            }
        });
    }

    public static void h(nx4.c cVar, tz4.w0 w0Var, final rn0.q qVar, final boolean z16) {
        final String string;
        w0Var.d(new a2$$j());
        String str = qVar.f347423f;
        String str2 = null;
        if (str == null || str.trim().length() <= 0) {
            w0Var.d(new a2$$s());
            string = null;
        } else {
            string = qVar.f347423f;
            w0Var.d(new a2$$r());
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$t
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                a2 a2Var = (a2) g0Var;
                a2Var.f190492d.setMaxLines(4);
                a2Var.n(a2Var.f190506k);
                if (z16) {
                    a2Var.n(a2Var.f190488b);
                }
            }
        });
        RecordOperationEvent recordOperationEvent = new RecordOperationEvent();
        dl.hq hqVar = recordOperationEvent.f52012g;
        boolean z17 = false;
        hqVar.f213060a = 0;
        hqVar.f213061b = qVar.f347428g0;
        recordOperationEvent.e();
        final s95 s95Var = recordOperationEvent.f52013h.f213178a;
        if (s95Var != null) {
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$u
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context = a2Var.f190504j.getContext();
                    String str3 = s95Var.f409733d;
                    String str4 = qVar.f347423f;
                    boolean z18 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    if (str3 == null) {
                        str3 = str4;
                    }
                    float textSize = a2Var.f190504j.getTextSize();
                    ((w90.e) xVar).getClass();
                    a2Var.f190504j.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize));
                }
            });
            final String strReplaceAll = s95Var.f409734e;
            if (strReplaceAll == null) {
                com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.AppMsgViewHolder", "recordMsg desc is null !! recordInfo = [%s]", qVar.f347428g0);
            } else {
                strReplaceAll = strReplaceAll.replaceAll("&lt;", "<").replaceAll("&gt;", ">");
            }
            if (strReplaceAll != null && strReplaceAll.length() > 100) {
                boolean z18 = com.tencent.mm.smiley.p0.f182848d;
                strReplaceAll = strReplaceAll.substring(0, com.tencent.mm.smiley.k0.f182819a.h(strReplaceAll, 0, 100));
            }
            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$v
                @Override // tz4.r0
                public final void a(g0 g0Var) {
                    a2 a2Var = (a2) g0Var;
                    TextView textView = a2Var.f190492d;
                    x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
                    Context context = a2Var.f190492d.getContext();
                    String str3 = qVar.f347427g;
                    boolean z19 = com.tencent.mm.sdk.platformtools.x8.f182599a;
                    String str4 = strReplaceAll;
                    if (str4 != null) {
                        str3 = str4;
                    }
                    float textSize = a2Var.f190492d.getTextSize();
                    ((w90.e) xVar).getClass();
                    textView.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str3, textSize));
                }
            });
            Iterator it = s95Var.f409735f.iterator();
            String str3 = null;
            while (it.hasNext()) {
                zk0 zk0Var = (zk0) it.next();
                if (!com.tencent.mm.plugin.fav.ui.q5.e(zk0Var) || com.tencent.mm.sdk.platformtools.x8.K0(zk0Var.G1) || !zk0Var.G1.equals("WeNoteHtmlFile")) {
                    bl0 bl0Var = zk0Var.A1.f394860d;
                    if (bl0Var.f395670o != null) {
                        if (com.tencent.mm.sdk.platformtools.x8.K0(string)) {
                            string = cVar.g().getString(R.string.hsy);
                        }
                        z17 = true;
                    } else if (bl0Var.f395664f != null) {
                        if (str2 == null) {
                            str2 = zk0Var.B1;
                        } else {
                            String str4 = zk0Var.B1;
                            if (str2 != str4) {
                                str3 = str4;
                            }
                        }
                    }
                    int i16 = zk0Var.I;
                    if (i16 == 10 || i16 == 11 || i16 == 14) {
                        if (z16) {
                            w0Var.d(new a2$$o());
                        }
                    } else if (i16 != 16) {
                        if (i16 != 22) {
                            if (i16 != 29 && i16 != 32) {
                                if (i16 != 33) {
                                    switch (i16) {
                                        case 2:
                                            if (!z16) {
                                                break;
                                            } else {
                                                w0Var.d(new a2$$y());
                                                break;
                                            }
                                        case 3:
                                            if (!z16) {
                                                break;
                                            } else {
                                                w0Var.d(new a2$$x());
                                                break;
                                            }
                                        case 4:
                                            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$k
                                                @Override // tz4.r0
                                                public final void a(g0 g0Var) {
                                                    a2 a2Var = (a2) g0Var;
                                                    if (z16) {
                                                        a2Var.f190488b.setVisibility(0);
                                                        a2Var.f190488b.setImageResource(R.raw.app_attach_file_icon_video);
                                                    }
                                                    a2Var.f190506k.setVisibility(0);
                                                    a2Var.f190506k.setImageResource(R.drawable.b8u);
                                                }
                                            });
                                            break;
                                        case 6:
                                            w0Var.d(new a2$$m());
                                            break;
                                    }
                                }
                                if (z16) {
                                    w0Var.d(new a2$$z());
                                }
                            }
                            w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$n
                                @Override // tz4.r0
                                public final void a(g0 g0Var) {
                                    a2 a2Var = (a2) g0Var;
                                    if (z16) {
                                        a2Var.f190488b.setVisibility(0);
                                        a2Var.f190488b.setImageResource(R.raw.app_attach_file_icon_music);
                                    }
                                    a2Var.f190506k.setVisibility(0);
                                    a2Var.f190506k.setImageResource(R.drawable.as8);
                                }
                            });
                        } else if (z16 && !vz1.o1.e0()) {
                            w0Var.d(new a2$$a0());
                        }
                    } else if (z16) {
                        w0Var.d(new a2$$p());
                    }
                }
            }
            if (str2 != null && str3 == null && !z17) {
                string = cVar.g().getString(R.string.cc6, str2);
            } else if (str2 != null && str3 != null && !str2.equals(str3) && !z17) {
                string = cVar.g().getString(R.string.cc5, str2, str3);
            }
        }
        w0Var.d(new tz4.r0() { // from class: com.tencent.mm.ui.chatting.viewitems.a2$$q
            @Override // tz4.r0
            public final void a(g0 g0Var) {
                a2 a2Var = (a2) g0Var;
                String str5 = string;
                if (!com.tencent.mm.sdk.platformtools.x8.K0(str5)) {
                    a2Var.f190504j.setText(str5);
                    a2Var.f190504j.setVisibility(0);
                }
                a2Var.n(a2Var.f190488b);
                a2Var.n(a2Var.f190516p);
            }
        });
    }

    public a2 b(View view, boolean z16) {
        super.create(view);
        this.f190488b = (MMImageView) view.findViewById(R.id.bjs);
        this.f190490c = (MMNeat7extView) view.findViewById(R.id.bju);
        this.f190504j = (TextView) view.findViewById(R.id.bjx);
        this.f190492d = (TextView) view.findViewById(R.id.bj2);
        this.f190494e = (TextView) view.findViewById(R.id.bjp);
        this.f190496f = (ImageView) view.findViewById(R.id.bjm);
        this.f190500h = (TextView) view.findViewById(R.id.bjo);
        this.f190498g = (ImageView) view.findViewById(R.id.bjn);
        this.f190502i = (LinearLayout) view.findViewById(R.id.bjl);
        this.f190506k = (ImageView) view.findViewById(R.id.bj_);
        this.f190508l = (TextView) view.findViewById(R.id.bix);
        this.f190510m = (ImageView) view.findViewById(R.id.bjk);
        this.checkBox = (CheckBox) view.findViewById(R.id.bkf);
        this.maskView = view.findViewById(R.id.bpa);
        this.userTV = (TextView) view.findViewById(R.id.brc);
        this.f190512n = (LinearLayout) view.findViewById(R.id.a1l);
        this.f190514o = (LinearLayout) view.findViewById(R.id.bjy);
        this.f190518q = (ViewGroup) view.findViewById(R.id.bkg);
        this.f190520r = (LinearLayout) view.findViewById(R.id.biy);
        this.f190516p = (RelativeLayout) view.findViewById(R.id.bjr);
        this.f190524t = (ViewStub) view.findViewById(R.id.ken);
        this.f190526u = (ImageView) view.findViewById(R.id.bkt);
        this.f190509l0 = (ImageView) view.findViewById(R.id.js9);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.js8);
        this.f190499g0 = linearLayout;
        this.f190503i0 = (ImageView) linearLayout.findViewById(R.id.bj9);
        this.f190505j0 = (TextView) this.f190499g0.findViewById(R.id.bja);
        this.f190507k0 = (TextView) this.f190499g0.findViewById(R.id.bjj);
        if (!z16) {
            ProgressBar progressBar = (ProgressBar) this.convertView.findViewById(R.id.ott);
            this.uploadingPB = progressBar;
            progressBar.setIndeterminateDrawable(is4.a.i(progressBar.getContext(), R.drawable.avm));
        }
        ViewStub viewStub = (ViewStub) view.findViewById(R.id.pui);
        this.C = viewStub;
        if (viewStub == null) {
            j(view);
        }
        ViewStub viewStub2 = (ViewStub) view.findViewById(R.id.puo);
        this.f190528v = viewStub2;
        if (viewStub2 == null) {
            i(view);
        }
        ViewStub viewStub3 = (ViewStub) view.findViewById(R.id.puj);
        this.O = viewStub3;
        if (viewStub3 == null) {
            l(view);
        }
        ViewStub viewStub4 = (ViewStub) view.findViewById(R.id.pun);
        this.X = viewStub4;
        if (viewStub4 == null) {
            m(view);
        }
        ViewStub viewStub5 = (ViewStub) view.findViewById(R.id.sj7);
        this.f190517p0 = viewStub5;
        if (viewStub5 == null) {
            k(view);
        }
        this.f190513n0 = (LinearLayout) view.findViewById(R.id.bjv);
        this.f190515o0 = (TextView) view.findViewById(R.id.bjw);
        TextView textView = this.f190504j;
        if (textView != null) {
            this.F0 = textView.getMaxLines();
        }
        this.C0 = com.tencent.mm.ui.chatting.l5.e(com.tencent.mm.sdk.platformtools.a3.f181960a);
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_group_todo_disable, 0) == 1) {
            this.f190513n0.setVisibility(8);
        }
        return this;
    }

    public final void i(View view) {
        this.f190530w = (LinearLayout) view.findViewById(R.id.bie);
        this.f190532x = (ImageView) view.findViewById(R.id.bho);
        this.f190534y = (TextView) view.findViewById(R.id.bhp);
        this.f190486J = (ImageView) view.findViewById(R.id.bhs);
        this.L = (ImageView) view.findViewById(R.id.bib);
        this.M = (TextView) view.findViewById(R.id.rf4);
        this.N = (TextView) view.findViewById(R.id.rf3);
    }

    public final void j(View view) {
        this.B = (TextView) view.findViewById(R.id.bit);
        this.D = (LinearLayout) view.findViewById(R.id.bif);
        this.f190536z = (ImageView) view.findViewById(R.id.bis);
        this.A = (TextView) view.findViewById(R.id.biu);
        this.H = (TextView) view.findViewById(R.id.biq);
        this.G = (ImageView) view.findViewById(R.id.dhg);
        this.E = (ImageView) view.findViewById(R.id.big);
        this.F = (ImageView) view.findViewById(R.id.bid);
        this.K = (ImageView) view.findViewById(R.id.bic);
        this.I = (ImageView) view.findViewById(R.id.bhq);
    }

    public final void k(View view) {
        this.f190519q0 = (LinearLayout) view.findViewById(R.id.sj_);
        this.f190521r0 = view.findViewById(R.id.sje);
        this.f190523s0 = (ViewGroup) view.findViewById(R.id.sjy);
        this.f190525t0 = (ImageView) view.findViewById(R.id.sjx);
        this.f190527u0 = (ImageView) view.findViewById(R.id.sjs);
        this.f190529v0 = (ImageView) view.findViewById(R.id.sju);
        this.f190531w0 = (TextView) view.findViewById(R.id.sjv);
        this.f190533x0 = (ImageView) view.findViewById(R.id.qhm);
        this.f190535y0 = (TextView) view.findViewById(R.id.qhn);
        this.f190537z0 = (ImageView) view.findViewById(R.id.sk5);
        this.A0 = (TextView) view.findViewById(R.id.pth);
        this.B0 = (TextView) view.findViewById(R.id.sjt);
    }

    public final void l(View view) {
        this.P = (LinearLayout) view.findViewById(R.id.bij);
        this.Q = (TextView) view.findViewById(R.id.bip);
        this.R = (TextView) view.findViewById(R.id.bil);
        this.S = (ImageView) view.findViewById(R.id.bim);
        this.T = (ImageView) view.findViewById(R.id.bik);
        this.U = (ImageView) view.findViewById(R.id.bin);
        this.V = (TextView) view.findViewById(R.id.bio);
        this.W = (ImageView) view.findViewById(R.id.bii);
    }

    public final void m(View view) {
        this.Y = (LinearLayout) view.findViewById(R.id.bjb);
        this.f190491c0 = (ImageView) view.findViewById(R.id.bjf);
        this.Z = (MMNeat7extView) view.findViewById(R.id.bjg);
        this.f190487a0 = (ImageView) view.findViewById(R.id.bje);
        this.f190511m0 = (RelativeLayout) view.findViewById(R.id.bjc);
        LinearLayout linearLayout = (LinearLayout) view.findViewById(R.id.js_);
        this.f190501h0 = linearLayout;
        this.f190489b0 = (ImageView) linearLayout.findViewById(R.id.bj9);
        this.f190493d0 = (TextView) this.f190501h0.findViewById(R.id.bja);
        this.f190497f0 = (TextView) this.f190501h0.findViewById(R.id.bjj);
        this.f190495e0 = (TextView) view.findViewById(R.id.bjd);
    }

    public void n(View view) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetGone", "(Landroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    public void o(View view, ViewStub viewStub, o0.a aVar) {
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetVisibilityOrInflate", "(Landroid/view/View;Landroid/view/ViewStub;Landroidx/arch/core/util/Function;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetVisibilityOrInflate", "(Landroid/view/View;Landroid/view/ViewStub;Landroidx/arch/core/util/Function;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            return;
        }
        View viewInflate = viewStub.inflate();
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(viewInflate, arrayList2.toArray(), "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetVisibilityOrInflate", "(Landroid/view/View;Landroid/view/ViewStub;Landroidx/arch/core/util/Function;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewInflate.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewInflate, "com/tencent/mm/ui/chatting/viewitems/ChattingItemAppMsg$AppMsgViewHolder", "safeSetVisibilityOrInflate", "(Landroid/view/View;Landroid/view/ViewStub;Landroidx/arch/core/util/Function;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        aVar.apply(viewInflate);
    }
}
