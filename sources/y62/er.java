package y62;

import android.animation.ValueAnimator;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Color;
import android.text.TextPaint;
import android.text.TextUtils;
import android.text.style.StyleSpan;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.constraintlayout.widget.ConstraintLayout;
import c75.r;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.view.manager.FinderLinearLayoutManager;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.NativeInfo;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.RoundCornerConstraintLayout;
import com.tencent.mm.ui.widget.RoundedCornerFrameLayout;
import com.tencent.mm.view.RecyclerHorizontalViewPager;
import com.tencent.mm.view.recyclerview.WxRecyclerAdapter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Set;
import org.json.JSONException;
import org.json.JSONObject;
import pc2.j;
import wq4.g21;
import wq4.i71;
import wq4.op2;
import wq4.pp2;
import wq4.v61;
import wq4.wf1;

/* loaded from: classes9.dex */
public final class er extends d72.b {

    /* renamed from: q1 */
    public static di5.a f430553q1;
    public c75.c A;
    public kotlinx.coroutines.q2 B;
    public final LinkedList C;
    public zd2.g6 D;
    public ConstraintLayout E;
    public FrameLayout F;
    public RoundCornerConstraintLayout G;
    public RoundedCornerFrameLayout H;
    public TextView I;

    /* renamed from: J */
    public ViewGroup f430556J;
    public d72.c0 K;
    public final View.OnLayoutChangeListener L;
    public boolean M;
    public kotlinx.coroutines.q2 N;
    public ValueAnimator P;
    public ValueAnimator Q;
    public com.tencent.mm.plugin.finder.view.w2 R;
    public com.tencent.mm.plugin.webview.ui.tools.widget.q1 S;
    public final HashMap T;
    public oh5.l U;

    /* renamed from: m */
    public kotlinx.coroutines.q2 f430557m;

    /* renamed from: n */
    public RecyclerHorizontalViewPager f430558n;

    /* renamed from: o */
    public WxRecyclerAdapter f430559o;

    /* renamed from: p */
    public boolean f430560p;

    /* renamed from: q */
    public boolean f430561q;

    /* renamed from: r */
    public c75.c f430562r;

    /* renamed from: s */
    public String f430563s;

    /* renamed from: t */
    public int f430564t;

    /* renamed from: u */
    public final Object f430565u;

    /* renamed from: v */
    public long f430566v;

    /* renamed from: w */
    public boolean f430567w;

    /* renamed from: x */
    public final ArrayList f430568x;

    /* renamed from: y */
    public final ArrayList f430569y;

    /* renamed from: z */
    public final ArrayList f430570z;
    public static final String V = y00.h0.f428584a;
    public static final String W = y00.h0.f428585b;
    public static final int X = 50;
    public static final int Y = 90;
    public static final int Z = 1;

    /* renamed from: p0 */
    public static final HashMap f430551p0 = new HashMap();

    /* renamed from: x0 */
    public static final int f430554x0 = 40;

    /* renamed from: y0 */
    public static final int f430555y0 = 108;

    /* renamed from: l1 */
    public static final int f430550l1 = 108;

    /* renamed from: p1 */
    public static final int f430552p1 = 65535;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public er(LiveRoomControllerStore store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f430563s = "";
        this.f430564t = -1;
        this.f430565u = new Object();
        this.f430568x = new ArrayList();
        this.f430569y = new ArrayList();
        this.f430570z = new ArrayList();
        this.C = new LinkedList();
        this.L = new kq(this);
        this.T = new HashMap();
    }

    /* JADX WARN: Removed duplicated region for block: B:717:0x0689  */
    /* JADX WARN: Removed duplicated region for block: B:724:0x0698  */
    /* JADX WARN: Removed duplicated region for block: B:741:0x06db  */
    /* JADX WARN: Removed duplicated region for block: B:742:0x06dd  */
    /* JADX WARN: Removed duplicated region for block: B:745:0x06e5  */
    /* JADX WARN: Removed duplicated region for block: B:752:0x0722  */
    /* JADX WARN: Removed duplicated region for block: B:755:0x075d  */
    /* JADX WARN: Removed duplicated region for block: B:758:0x07df  */
    /* JADX WARN: Removed duplicated region for block: B:759:0x07e7  */
    /* JADX WARN: Removed duplicated region for block: B:762:0x07f4  */
    /* JADX WARN: Removed duplicated region for block: B:765:0x080f  */
    /* JADX WARN: Removed duplicated region for block: B:766:0x0813  */
    /* JADX WARN: Removed duplicated region for block: B:771:0x081e  */
    /* JADX WARN: Removed duplicated region for block: B:774:0x0823  */
    /* JADX WARN: Removed duplicated region for block: B:778:0x083b  */
    /* JADX WARN: Removed duplicated region for block: B:781:0x084d  */
    /* JADX WARN: Removed duplicated region for block: B:784:0x085b  */
    /* JADX WARN: Removed duplicated region for block: B:786:0x086f  */
    /* JADX WARN: Removed duplicated region for block: B:789:0x087d  */
    /* JADX WARN: Removed duplicated region for block: B:821:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void N3(y62.er r46, android.content.Context r47, qb2.h r48) throws org.json.JSONException, android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 2267
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.N3(y62.er, android.content.Context, qb2.h):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:92:0x0170  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void O3(y62.er r28, java.lang.String r29, wq4.wf1 r30) {
        /*
            Method dump skipped, instructions count: 376
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.O3(y62.er, java.lang.String, wq4.wf1):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:102:0x0049  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void P3(y62.er r19, java.util.ArrayList r20) throws java.lang.InterruptedException {
        /*
            Method dump skipped, instructions count: 505
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.P3(y62.er, java.util.ArrayList):void");
    }

    /* JADX WARN: Removed duplicated region for block: B:90:0x006b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final void Q3(y62.er r17, int r18) {
        /*
            Method dump skipped, instructions count: 481
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.Q3(y62.er, int):void");
    }

    public static final void R3(er erVar) {
        erVar.b4(null);
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.C1;
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        String strC = fx1.b.c();
        if (strC == null) {
            strC = "";
        }
        pp2.qa.j5(qaVar, q1Var, linkedHashMap, strC, null, null, null, false, 120, null);
    }

    public static final void S3(er erVar, qb2.h hVar, boolean z16) {
        ViewGroup viewGroup = erVar.f430556J;
        if (viewGroup != null) {
            kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
            com.tencent.mm.ui.widget.dialog.i1 i1Var = new com.tencent.mm.ui.widget.dialog.i1(viewGroup.getContext(), 1, true);
            h0Var.f292782d = i1Var;
            i1Var.f198461i = new pq(viewGroup);
            i1Var.f198469q = new qq(hVar, erVar, z16, h0Var);
            i1Var.p(new rq(erVar));
            ((com.tencent.mm.ui.widget.dialog.i1) h0Var.f292782d).q(viewGroup.getContext().getString(R.string.dce), 17, 0);
            ((com.tencent.mm.ui.widget.dialog.i1) h0Var.f292782d).u();
        }
    }

    public static final void T3(er erVar, List list) {
        synchronized (erVar.f430565u) {
            ((zd2.v0) erVar.business(zd2.v0.class)).V2.clear();
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "result or jump_infos size is %d", Integer.valueOf(list.size()));
            if (!list.isEmpty()) {
                ((zd2.v0) erVar.business(zd2.v0.class)).V2.addAll(list);
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    qb2.h hVar = (qb2.h) it.next();
                    com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "wording:%s, businessType:%d, jumpType:%d, extInfo:%s", hVar.f334415d.getWording(), Integer.valueOf(hVar.f334415d.getBusiness_type()), Integer.valueOf(hVar.f334415d.getJumpinfo_type()), hVar.f334415d.getExt_info());
                }
            }
        }
    }

    public static final void U3(er erVar, Set set, qb2.h hVar, com.tencent.mm.sdk.platformtools.r4 r4Var, FinderObject finderObject) {
        zd2.g6 g6Var = new zd2.g6(zd2.h6.f443822f, new hp(set, hVar, r4Var, erVar, finderObject), new ip(erVar), null, 8, null);
        zd2.o6 o6Var = (zd2.o6) erVar.business(zd2.o6.class);
        o6Var.getClass();
        ah0.v.V(new zd2.j6(o6Var, g6Var));
        erVar.D = g6Var;
    }

    public final void V3(qb2.h hVar) throws JSONException {
        String string;
        wf1 wf1Var;
        if (hVar == null || (wf1Var = hVar.f334419h) == null || (string = wf1Var.getString(0)) == null) {
            string = "";
        }
        if (TextUtils.isEmpty(string)) {
            return;
        }
        ArrayList arrayList = this.f430570z;
        if (arrayList.contains(string)) {
            return;
        }
        String strA4 = a4(hVar, 1);
        ViewGroup viewGroup = this.f430556J;
        if ((viewGroup != null && viewGroup.getVisibility() == 8) && f430552p1 == 65535 && TextUtils.isEmpty(this.f430563s)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "reportBannerAction 1", null);
            g4(strA4);
            arrayList.add(string);
        } else if (TextUtils.isEmpty(this.f430563s)) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "reportBannerAction 2", null);
            g4(strA4);
            arrayList.add(string);
        } else {
            if (wk5.i0.o(this.f430563s, string, false, 2, null)) {
                return;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "reportBannerAction 3", null);
            g4(strA4);
            arrayList.add(string);
        }
    }

    public final com.tencent.mm.pluginsdk.ui.span.d0 W3(String str, String str2, final int i16) {
        com.tencent.mm.pluginsdk.ui.span.d0 d0Var = new com.tencent.mm.pluginsdk.ui.span.d0(str);
        if (!(str2 == null || str2.length() == 0)) {
            int I = wk5.n0.I(d0Var, str2, 0, false, 6, null);
            d0Var.b(new StyleSpan() { // from class: com.tencent.mm.plugin.finder.live.controller.LivePromoteBannerController$generateMMSS$1
                /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
                {
                    super(0);
                }

                @Override // android.text.style.StyleSpan, android.text.style.CharacterStyle
                public void updateDrawState(TextPaint textPaint) {
                    super.updateDrawState(textPaint);
                    oj.o0(textPaint, 0.8f);
                    int i17 = i16;
                    if (i17 == -1 || textPaint == null) {
                        return;
                    }
                    textPaint.setColor(i17);
                }
            }, I, str2.length() + I, 33);
        }
        return d0Var;
    }

    public final String X3(String str, int i16) throws JSONException {
        JSONObject jSONObject = new JSONObject();
        if (str == null) {
            str = "";
        }
        jSONObject.putOpt("bannerid", str);
        jSONObject.putOpt("type", Integer.valueOf(i16));
        String string = jSONObject.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        return string;
    }

    public final int Y3(qb2.h hVar) {
        wf1 wf1Var;
        wf1 wf1Var2;
        wf1 wf1Var3;
        wf1 wf1Var4;
        boolean z16 = false;
        if ((hVar == null || (wf1Var4 = hVar.f334419h) == null || wf1Var4.getInteger(15) != 1) ? false : true) {
            if ((hVar == null || (wf1Var3 = hVar.f334419h) == null || wf1Var3.getInteger(1) != 1) ? false : true) {
                return 4;
            }
        }
        if ((hVar == null || (wf1Var2 = hVar.f334419h) == null || wf1Var2.getInteger(15) != 1) ? false : true) {
            return 3;
        }
        if (hVar != null && (wf1Var = hVar.f334419h) != null && wf1Var.getInteger(1) == 1) {
            z16 = true;
        }
        return z16 ? 2 : 1;
    }

    /* JADX WARN: Removed duplicated region for block: B:78:0x002a  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.String a4(qb2.h r8, int r9) throws org.json.JSONException {
        /*
            r7 = this;
            r0 = 0
            r1 = 1
            if (r8 == 0) goto L11
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r2 = r8.f334415d
            if (r2 == 0) goto L11
            int r2 = r2.getJumpinfo_type()
            r3 = 3
            if (r2 != r3) goto L11
            r2 = r1
            goto L12
        L11:
            r2 = r0
        L12:
            if (r2 == 0) goto L2a
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r2 = r8.f334415d
            com.tencent.mm.protocal.protobuf.NativeInfo r2 = r2.getNative_info()
            if (r2 == 0) goto L26
            int r2 = r2.getNative_type()
            r3 = 29
            if (r2 != r3) goto L26
            r2 = r1
            goto L27
        L26:
            r2 = r0
        L27:
            if (r2 == 0) goto L2a
            goto L2b
        L2a:
            r1 = r0
        L2b:
            r2 = 0
            if (r1 == 0) goto L9c
            java.lang.String r1 = ""
            if (r8 == 0) goto L42
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r3 = r8.f334415d
            if (r3 == 0) goto L42
            com.tencent.mm.protocal.protobuf.NativeInfo r3 = r3.getNative_info()
            if (r3 == 0) goto L42
            java.lang.String r3 = r3.getNecessary_params()
            if (r3 != 0) goto L43
        L42:
            r3 = r1
        L43:
            java.lang.String r4 = "jump native necessary_params:%s"
            java.lang.Object[] r5 = new java.lang.Object[]{r3}
            java.lang.String r6 = "Finder.LivePromoteBannerController"
            com.tencent.mm.sdk.platformtools.m2.j(r6, r4, r5)
            org.json.JSONObject r4 = new org.json.JSONObject     // Catch: org.json.JSONException -> L54
            r4.<init>(r3)     // Catch: org.json.JSONException -> L54
            goto L5b
        L54:
            r3 = move-exception
            java.lang.Object[] r4 = new java.lang.Object[r0]
            com.tencent.mm.sdk.platformtools.m2.n(r6, r3, r1, r4)
            r4 = r2
        L5b:
            if (r4 == 0) goto L65
            java.lang.String r3 = "queryWord"
            java.lang.String r3 = r4.optString(r3, r1)
            goto L66
        L65:
            r3 = r2
        L66:
            if (r3 != 0) goto L69
            r3 = r1
        L69:
            if (r8 == 0) goto L73
            wq4.wf1 r8 = r8.f334419h
            if (r8 == 0) goto L73
            java.lang.String r2 = r8.getString(r0)
        L73:
            org.json.JSONObject r8 = new org.json.JSONObject
            r8.<init>()
            if (r2 != 0) goto L7b
            goto L7c
        L7b:
            r1 = r2
        L7c:
            java.lang.String r0 = "bannerid"
            r8.putOpt(r0, r1)
            java.lang.String r0 = "type"
            java.lang.Integer r9 = java.lang.Integer.valueOf(r9)
            r8.putOpt(r0, r9)
            java.lang.String r9 = "search_word"
            r8.putOpt(r9, r3)
            java.lang.String r8 = r8.toString()
            java.lang.String r9 = "toString(...)"
            kotlin.jvm.internal.o.f(r8, r9)
            goto Laa
        L9c:
            if (r8 == 0) goto La6
            wq4.wf1 r8 = r8.f334419h
            if (r8 == 0) goto La6
            java.lang.String r2 = r8.getString(r0)
        La6:
            java.lang.String r8 = r7.X3(r2, r9)
        Laa:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.a4(qb2.h, int):java.lang.String");
    }

    public final void b4(di5.a aVar) {
        Context context;
        ConstraintLayout constraintLayout = this.E;
        ViewGroup viewGroup = constraintLayout != null ? (ViewGroup) constraintLayout.findViewById(R.id.r2k) : null;
        ViewGroup viewGroup2 = this.f430556J;
        int[] iArrS = viewGroup2 != null ? ah0.v.s(viewGroup2) : null;
        int[] iArrS2 = viewGroup != null ? ah0.v.s(viewGroup) : null;
        int width = viewGroup != null ? viewGroup.getWidth() : 0;
        int height = viewGroup != null ? viewGroup.getHeight() : 0;
        ViewGroup viewGroup3 = this.f430556J;
        if (viewGroup3 == null || (context = viewGroup3.getContext()) == null) {
            return;
        }
        int i16 = context.getResources().getDisplayMetrics().widthPixels;
        float fB = is4.a.b(context, 414);
        float f16 = i16;
        ValueAnimator duration = ValueAnimator.ofFloat((fB <= f16 || fB <= 0.0f || f16 <= 0.0f) ? 1.0f : f16 / fB, 0.2f).setDuration(300L);
        duration.addUpdateListener(new up(viewGroup, iArrS, iArrS2, this, width, height));
        duration.addListener(new vp(this, aVar));
        this.P = duration;
        duration.start();
    }

    public final boolean c4(qb2.h hVar) {
        String string;
        boolean z16;
        wf1 wf1Var = hVar != null ? hVar.f334419h : null;
        dd2.e eVar = (dd2.e) ((oh5.n) ((com.tencent.mm.feature.finder.live.v4) bv4.n0.c(com.tencent.mm.feature.finder.live.v4.class)).f63107y).getValue();
        if (wf1Var == null || (string = wf1Var.getString(0)) == null) {
            string = "";
        }
        eVar.getClass();
        if (TextUtils.isEmpty(string)) {
            return false;
        }
        if (eVar.f210249f.contains(string)) {
            return true;
        }
        synchronized (eVar) {
            z52.e eVar2 = new z52.e();
            eVar2.field_dislikeBannerId = string;
            z16 = eVar.get(eVar2, new String[0]);
        }
        return z16;
    }

    public final boolean d4(qb2.h hVar) {
        FinderJumpInfo finderJumpInfo;
        NativeInfo native_info;
        FinderJumpInfo finderJumpInfo2;
        NativeInfo native_info2;
        FinderJumpInfo finderJumpInfo3;
        if ((hVar == null || (finderJumpInfo3 = hVar.f334415d) == null || finderJumpInfo3.getJumpinfo_type() != 3) ? false : true) {
            if ((hVar == null || (finderJumpInfo2 = hVar.f334415d) == null || (native_info2 = finderJumpInfo2.getNative_info()) == null || native_info2.getNative_type() != 5) ? false : true) {
                return true;
            }
            if ((hVar == null || (finderJumpInfo = hVar.f334415d) == null || (native_info = finderJumpInfo.getNative_info()) == null || native_info.getNative_type() != 9) ? false : true) {
                return true;
            }
        }
        return false;
    }

    public final boolean e4(int i16) {
        FinderJumpInfo finderJumpInfo;
        ArrayList arrayList = this.f430569y;
        if (arrayList.size() <= 0) {
            return false;
        }
        Object obj = arrayList.get(i16 % arrayList.size());
        qb2.h hVar = obj instanceof qb2.h ? (qb2.h) obj : null;
        if (!((hVar == null || (finderJumpInfo = hVar.f334415d) == null || finderJumpInfo.getJumpinfo_type() != 3) ? false : true)) {
            return false;
        }
        NativeInfo native_info = hVar.f334415d.getNative_info();
        return native_info != null && native_info.getNative_type() == 28;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:75:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0054 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:88:? A[LOOP:0: B:48:0x0006->B:88:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void f4() {
        /*
            r9 = this;
            java.util.ArrayList r0 = r9.f430569y
            java.util.Iterator r0 = r0.iterator()
        L6:
            boolean r1 = r0.hasNext()
            r2 = 0
            r3 = 1
            r4 = 0
            if (r1 == 0) goto L55
            java.lang.Object r1 = r0.next()
            r5 = r1
            c75.c r5 = (c75.c) r5
            boolean r6 = r5 instanceof qb2.h
            if (r6 == 0) goto L1e
            r7 = r5
            qb2.h r7 = (qb2.h) r7
            goto L1f
        L1e:
            r7 = r2
        L1f:
            if (r7 == 0) goto L2e
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r7 = r7.f334415d
            if (r7 == 0) goto L2e
            int r7 = r7.getJumpinfo_type()
            r8 = 3
            if (r7 != r8) goto L2e
            r7 = r3
            goto L2f
        L2e:
            r7 = r4
        L2f:
            if (r7 == 0) goto L51
            if (r6 == 0) goto L36
            r2 = r5
            qb2.h r2 = (qb2.h) r2
        L36:
            if (r2 == 0) goto L4c
            com.tencent.mm.protocal.protobuf.FinderJumpInfo r2 = r2.f334415d
            if (r2 == 0) goto L4c
            com.tencent.mm.protocal.protobuf.NativeInfo r2 = r2.getNative_info()
            if (r2 == 0) goto L4c
            int r2 = r2.getNative_type()
            r5 = 29
            if (r2 != r5) goto L4c
            r2 = r3
            goto L4d
        L4c:
            r2 = r4
        L4d:
            if (r2 == 0) goto L51
            r2 = r3
            goto L52
        L51:
            r2 = r4
        L52:
            if (r2 == 0) goto L6
            r2 = r1
        L55:
            if (r2 == 0) goto L58
            goto L59
        L58:
            r3 = r4
        L59:
            if (r3 == 0) goto L6b
            java.lang.Class<tb0.u0> r0 = tb0.u0.class
            bv4.m r0 = bv4.n0.c(r0)
            tb0.u0 r0 = (tb0.u0) r0
            sb0.e3 r0 = (sb0.e3) r0
            r0.getClass()
            mh4.l2.o()
        L6b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.f4():void");
    }

    public final void g4(String actionResult) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "reportBannerAction  result:%s", actionResult);
        if (md2.k4.f304092a.A1()) {
            bv4.m mVarC = bv4.n0.c(yc2.h0.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            pp2.qa.L6((pp2.qa) mVarC, yc2.i4.N, actionResult, null, 4, null);
        } else {
            yc2.p0 p0Var = (yc2.p0) bv4.n0.c(yc2.p0.class);
            p0Var.getClass();
            kotlin.jvm.internal.o.g(actionResult, "actionResult");
            yc2.p0.Ma(p0Var, yc2.q3.M, actionResult, 0L, null, null, null, null, null, 252, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:150:0x0072  */
    /* JADX WARN: Removed duplicated region for block: B:156:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:163:0x009f  */
    /* JADX WARN: Removed duplicated region for block: B:168:0x00be  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h4() {
        /*
            Method dump skipped, instructions count: 442
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.h4():void");
    }

    public final void i4() throws Resources.NotFoundException {
        Context context;
        wf1 wf1Var;
        ViewGroup viewGroup;
        ViewGroup viewGroup2;
        ViewGroup viewGroup3;
        ViewGroup viewGroup4;
        ViewGroup viewGroup5 = this.f430556J;
        if (viewGroup5 == null || (context = viewGroup5.getContext()) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var = new com.tencent.mm.plugin.finder.view.w2(context);
        this.R = w2Var;
        w2Var.f(R.layout.br9);
        com.tencent.mm.plugin.finder.view.w2 w2Var2 = this.R;
        if (w2Var2 != null) {
            w2Var2.a();
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var3 = this.R;
        String string = null;
        TextView textView = (w2Var3 == null || (viewGroup4 = w2Var3.f125232y) == null) ? null : (TextView) viewGroup4.findViewById(R.id.c9z);
        com.tencent.mm.plugin.finder.view.w2 w2Var4 = this.R;
        TextView textView2 = (w2Var4 == null || (viewGroup3 = w2Var4.f125232y) == null) ? null : (TextView) viewGroup3.findViewById(R.id.nc4);
        com.tencent.mm.plugin.finder.view.w2 w2Var5 = this.R;
        TextView textView3 = (w2Var5 == null || (viewGroup2 = w2Var5.f125232y) == null) ? null : (TextView) viewGroup2.findViewById(R.id.nqr);
        com.tencent.mm.plugin.finder.view.w2 w2Var6 = this.R;
        TextView textView4 = (w2Var6 == null || (viewGroup = w2Var6.f125232y) == null) ? null : (TextView) viewGroup.findViewById(R.id.r59);
        if (textView != null) {
            textView.setOnClickListener(new sq(this));
        }
        h12.f fVar = h12.f.f257991a;
        h12.f.a(fVar, context, textView2, 20.0f, 0.0f, 8, null);
        h12.f.a(fVar, context, textView3, 15.0f, 0.0f, 8, null);
        h12.f.a(fVar, context, textView, 17.0f, 0.0f, 8, null);
        h12.f.a(fVar, context, textView4, 14.0f, 0.0f, 8, null);
        if (textView3 != null) {
            String string2 = context.getResources().getString(R.string.m5b);
            kotlin.jvm.internal.o.f(string2, "getString(...)");
            String string3 = context.getResources().getString(R.string.m5h);
            kotlin.jvm.internal.o.f(string3, "getString(...)");
            textView3.setText(W3(string2, string3, -1));
        }
        if (textView4 != null) {
            String string4 = context.getResources().getString(R.string.m5a);
            kotlin.jvm.internal.o.f(string4, "getString(...)");
            String string5 = context.getResources().getString(R.string.m5h);
            kotlin.jvm.internal.o.f(string5, "getString(...)");
            textView4.setText(W3(string4, string5, Color.parseColor("#997B3413")));
        }
        if (textView2 != null) {
            com.tencent.mm.ui.sj.a(textView2);
        }
        if (textView != null) {
            com.tencent.mm.ui.sj.a(textView);
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var7 = this.R;
        if (w2Var7 != null) {
            w2Var7.i();
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var8 = this.R;
        if (w2Var8 != null) {
            w2Var8.f125225r = new tq(this);
        }
        c75.c cVar = this.f430562r;
        qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
        if (hVar != null && (wf1Var = hVar.f334419h) != null) {
            string = wf1Var.getString(0);
        }
        g4(X3(string, 6));
    }

    public final void j4(String query) {
        kotlin.jvm.internal.o.g(query, "query");
        mh4.d2 d2Var = new mh4.d2();
        ViewGroup viewGroup = this.f430556J;
        d2Var.f305075a = viewGroup != null ? viewGroup.getContext() : null;
        d2Var.f305076b = 130;
        d2Var.f305078d = query;
        d2Var.f305077c = 0;
        ((sb0.e3) ((tb0.u0) bv4.n0.c(tb0.u0.class))).getClass();
        d2Var.f305079e = mh4.l2.f(130);
        d2Var.f305080f = true;
        d2Var.f305082h = true;
        d2Var.f305083i = false;
        d2Var.B = true;
        d2Var.A = false;
        d2Var.f305088n = 2;
        d2Var.f305095u = false;
        d2Var.f305089o = is4.a.d(com.tencent.mm.sdk.platformtools.a3.f181960a, R.color.aaw);
        d2Var.f305090p = false;
        ((com.tencent.mm.plugin.websearch.d1) ((mh4.w0) bv4.n0.c(mh4.w0.class))).Ba(d2Var);
        k4();
    }

    @Override // d72.b, d72.l0
    public boolean k() {
        return ((zd2.v0) business(zd2.v0.class)).V1 != 2;
    }

    public final void k4() {
        kotlinx.coroutines.q2 q2Var = this.B;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        if (this.f430569y.size() > 1) {
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            this.B = k0Var != null ? ld2.u.o(k0Var, kotlinx.coroutines.p1.f293216c, null, new zq(this, null), 2, null) : null;
        } else {
            RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.f430558n;
            if (recyclerHorizontalViewPager != null) {
                recyclerHorizontalViewPager.setFrozeTouch(true);
            }
            this.B = null;
        }
    }

    public final void l4() {
        if (this.f430560p) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "startPollingBannerData is done", null);
            return;
        }
        if (!this.f430568x.isEmpty()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "bannerJumpInfosList is not empty, return", null);
            return;
        }
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "startPollingBannerData", null);
        this.f430560p = true;
        op2 op2Var = new op2();
        qb2.nc ncVar = qb2.nc.f334681a;
        qb2.nc.f334695h.e(3, op2Var, new cr(this, pp2.class), false);
    }

    /* JADX WARN: Removed duplicated region for block: B:598:0x017c  */
    /* JADX WARN: Removed duplicated region for block: B:641:0x0206  */
    /* JADX WARN: Removed duplicated region for block: B:701:0x02d4  */
    /* JADX WARN: Removed duplicated region for block: B:704:0x02d8  */
    /* JADX WARN: Removed duplicated region for block: B:961:0x0212 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:973:0x01c0 A[SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void m4() throws org.json.JSONException {
        /*
            Method dump skipped, instructions count: 1957
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: y62.er.m4():void");
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveActivate() {
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveDeactivate() {
        super.onLiveDeactivate();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveEnd() {
        super.onLiveEnd();
        d72.c0 c0Var = this.K;
        if (c0Var != null) {
            c0Var.c(8);
        }
        com.tencent.mm.plugin.finder.view.w2 w2Var = this.R;
        if (w2Var != null) {
            w2Var.h();
        }
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveMsg(g21 g21Var) {
        super.onLiveMsg(g21Var);
        if (((zd2.v0) business(zd2.v0.class)).W2 != null) {
            com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
            com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
            if (k0Var != null) {
                ld2.u.o(k0Var, null, null, new ep(this, null), 3, null);
            }
        }
        kotlinx.coroutines.q2 q2Var = this.N;
        if ((q2Var == null || ((kotlinx.coroutines.b3) q2Var).P()) ? false : true) {
            kotlinx.coroutines.q2 q2Var2 = this.N;
            if ((q2Var2 == null || ((kotlinx.coroutines.b3) q2Var2).Q()) ? false : true) {
                return;
            }
        }
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.N = ld2.u.p(this, kotlinx.coroutines.internal.b0.f293133a, null, new jp(this, null), 2, null);
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onLiveStart(v61 v61Var) throws JSONException {
        Intent intent;
        byte[] byteArrayExtra;
        Intent intent2;
        super.onLiveStart(v61Var);
        l4();
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null && (intent = mMActivityA3.getIntent()) != null && (byteArrayExtra = intent.getByteArrayExtra("FINDER_JUMP_INFO_WITH_OUTSIDE")) != null) {
            if (!(!(byteArrayExtra.length == 0))) {
                byteArrayExtra = null;
            }
            if (byteArrayExtra != null) {
                MMActivity mMActivityA32 = A3();
                if (mMActivityA32 != null && (intent2 = mMActivityA32.getIntent()) != null) {
                    intent2.removeExtra("FINDER_JUMP_INFO_WITH_OUTSIDE");
                }
                com.tencent.mm.protobuf.f from = new i71().parseFrom(byteArrayExtra);
                kotlin.jvm.internal.o.e(from, "null cannot be cast to non-null type com.tencent.mm.protocal.protobuf.FinderJumpInfoWithOutside");
                i71 i71Var = (i71) from;
                FinderJumpInfo finderJumpInfo = (FinderJumpInfo) i71Var.getCustom(1);
                if (finderJumpInfo == null) {
                    finderJumpInfo = new FinderJumpInfo();
                }
                qb2.h hVar = new qb2.h(finderJumpInfo);
                ArrayList arrayList = new ArrayList();
                LinkedList<FinderObject> list = i71Var.getList(0);
                kotlin.jvm.internal.o.f(list, "getObjects(...)");
                for (FinderObject finderObject : list) {
                    kotlin.jvm.internal.o.d(finderObject);
                    arrayList.add(new xd2.m(finderObject));
                }
                hVar.f334416e.addAll(arrayList);
                com.tencent.mm.plugin.finder.live.view.kc kcVar = this.f208501e;
                com.tencent.mm.plugin.finder.live.view.k0 k0Var = kcVar instanceof com.tencent.mm.plugin.finder.live.view.k0 ? (com.tencent.mm.plugin.finder.live.view.k0) kcVar : null;
                this.f430557m = k0Var != null ? ld2.u.o(k0Var, null, null, new nq(this, hVar, null), 3, null) : null;
            }
        }
        m4();
    }

    @Override // com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewMount(ViewGroup pluginLayout) throws JSONException, Resources.NotFoundException {
        Context context;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        super.onViewMount(pluginLayout);
        x52.nl nlVar = x52.nl.f420402a;
        ((o32.h) x52.nl.f420600y5).getClass();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "onViewMount value=", null);
        if (((zd2.v0) business(zd2.v0.class)).C4()) {
            return;
        }
        Context context2 = pluginLayout.getContext();
        kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
        if (((AppCompatActivity) context2).getIntent().hasExtra("KEY_MINI_APP_AD_FLOW_INFO")) {
            return;
        }
        this.f430556J = (ViewGroup) F3(R.id.fj9);
        ConstraintLayout constraintLayout = (ConstraintLayout) G3(R.id.r2p, R.id.r2q);
        this.E = constraintLayout;
        TextView textView = constraintLayout != null ? (TextView) constraintLayout.findViewById(R.id.c9z) : null;
        ConstraintLayout constraintLayout2 = this.E;
        TextView textView2 = constraintLayout2 != null ? (TextView) constraintLayout2.findViewById(R.id.obc) : null;
        ConstraintLayout constraintLayout3 = this.E;
        TextView textView3 = constraintLayout3 != null ? (TextView) constraintLayout3.findViewById(R.id.nqr) : null;
        ConstraintLayout constraintLayout4 = this.E;
        ImageView imageView = constraintLayout4 != null ? (ImageView) constraintLayout4.findViewById(R.id.bys) : null;
        ConstraintLayout constraintLayout5 = this.E;
        TextView textView4 = constraintLayout5 != null ? (TextView) constraintLayout5.findViewById(R.id.r59) : null;
        ViewGroup viewGroup = this.f430556J;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            h12.f fVar = h12.f.f257991a;
            h12.f.a(fVar, context, textView2, 20.0f, 0.0f, 8, null);
            h12.f.a(fVar, context, textView3, 15.0f, 0.0f, 8, null);
            TextView textView5 = textView4;
            h12.f.a(fVar, context, textView, 17.0f, 0.0f, 8, null);
            h12.f.a(fVar, context, textView5, 14.0f, 0.0f, 8, null);
            if (textView3 != null) {
                String string = context.getResources().getString(R.string.m5b);
                kotlin.jvm.internal.o.f(string, "getString(...)");
                String string2 = context.getResources().getString(R.string.m5h);
                kotlin.jvm.internal.o.f(string2, "getString(...)");
                textView3.setText(W3(string, string2, -1));
            }
            if (textView5 != null) {
                String string3 = context.getResources().getString(R.string.m5f);
                kotlin.jvm.internal.o.f(string3, "getString(...)");
                String string4 = context.getResources().getString(R.string.m5h);
                kotlin.jvm.internal.o.f(string4, "getString(...)");
                textView5.setText(W3(string3, string4, Color.parseColor("#667B3413")));
            }
            if (textView != null) {
                com.tencent.mm.ui.sj.a(textView);
            }
            if (textView2 != null) {
                com.tencent.mm.ui.sj.a(textView2);
            }
        }
        ConstraintLayout constraintLayout6 = this.E;
        if (constraintLayout6 != null) {
            constraintLayout6.setOnClickListener(xp.f432187d);
        }
        if (textView != null) {
            textView.setOnClickListener(new zp(this));
        }
        if (imageView != null) {
            imageView.setOnClickListener(new aq(this));
        }
        ViewGroup viewGroup2 = this.f430556J;
        if (viewGroup2 != null) {
            viewGroup2.addOnLayoutChangeListener(this.L);
            this.f430558n = (RecyclerHorizontalViewPager) viewGroup2.findViewById(R.id.af4);
            this.H = (RoundedCornerFrameLayout) viewGroup2.findViewById(R.id.mw7);
            TextView textView6 = (TextView) viewGroup2.findViewById(R.id.mw8);
            this.I = textView6;
            if (textView6 != null) {
                textView6.setTextSize(0, is4.a.a(viewGroup2.getContext(), 14.0f));
            }
            this.G = (RoundCornerConstraintLayout) viewGroup2.findViewById(R.id.k3t);
            this.F = (FrameLayout) viewGroup2.findViewById(R.id.k3u);
            RecyclerHorizontalViewPager recyclerHorizontalViewPager = this.f430558n;
            if (recyclerHorizontalViewPager != null) {
                recyclerHorizontalViewPager.setHasFixedSize(false);
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager2 = this.f430558n;
            if (recyclerHorizontalViewPager2 != null) {
                recyclerHorizontalViewPager2.setItemViewCacheSize(0);
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager3 = this.f430558n;
            if (recyclerHorizontalViewPager3 != null) {
                recyclerHorizontalViewPager3.setDisallowInterceptWhenHorizontalScroll(true);
            }
            Context context3 = viewGroup2.getContext();
            kotlin.jvm.internal.o.f(context3, "getContext(...)");
            FinderLinearLayoutManager finderLinearLayoutManager = new FinderLinearLayoutManager(context3);
            finderLinearLayoutManager.f124614x = 160.0f;
            finderLinearLayoutManager.f7557u = 0;
            finderLinearLayoutManager.setItemPrefetchEnabled(false);
            finderLinearLayoutManager.Q(0);
            RecyclerHorizontalViewPager recyclerHorizontalViewPager4 = this.f430558n;
            if (recyclerHorizontalViewPager4 != null) {
                recyclerHorizontalViewPager4.setLayoutManager(finderLinearLayoutManager);
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager5 = this.f430558n;
            if (recyclerHorizontalViewPager5 != null) {
                recyclerHorizontalViewPager5.setPageChangeListener(new cq(this));
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager6 = this.f430558n;
            if (recyclerHorizontalViewPager6 != null) {
                recyclerHorizontalViewPager6.setOnTouchListener(new dq(this));
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager7 = this.f430558n;
            if (recyclerHorizontalViewPager7 != null) {
                recyclerHorizontalViewPager7.setOnInterceptTouchEvent(new eq(this));
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager8 = this.f430558n;
            ViewGroup.LayoutParams layoutParams = recyclerHorizontalViewPager8 != null ? recyclerHorizontalViewPager8.getLayoutParams() : null;
            kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.LayoutParams");
            layoutParams.width = is4.a.b(viewGroup2.getContext(), f430555y0);
            layoutParams.height = is4.a.b(viewGroup2.getContext(), f430554x0);
            RecyclerHorizontalViewPager recyclerHorizontalViewPager9 = this.f430558n;
            if (recyclerHorizontalViewPager9 != null) {
                recyclerHorizontalViewPager9.setLayoutParams(layoutParams);
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager10 = this.f430558n;
            if (recyclerHorizontalViewPager10 != null) {
                recyclerHorizontalViewPager10.setCanMakeCancelAsUp(false);
            }
            fq fqVar = new fq(this, new c75.s() { // from class: com.tencent.mm.plugin.finder.live.controller.LivePromoteBannerController$initView$5
                @Override // c75.s
                public r getItemConvert(int type) {
                    return new j();
                }
            }, this.f430569y);
            fqVar.f20416o = new hq(this, viewGroup2);
            fqVar.f20415n = new iq(this);
            this.f430559o = fqVar;
            FrameLayout frameLayout = this.F;
            if (frameLayout != null) {
                frameLayout.setOnClickListener(new jq(this, viewGroup2));
            }
            RecyclerHorizontalViewPager recyclerHorizontalViewPager11 = this.f430558n;
            if (recyclerHorizontalViewPager11 != null) {
                recyclerHorizontalViewPager11.setAdapter(this.f430559o);
            }
            d72.c0 c0Var = new d72.c0(viewGroup2, this);
            this.K = c0Var;
            this.f208505i = new wp(c0Var);
            c0Var.c(8);
            ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).pe(viewGroup2.findViewById(R.id.fi3), "finder_live_more_banner");
            if (((com.tencent.mm.plugin.finder.live.view.k0) pluginLayout).getLiveRole() == 0) {
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).da(viewGroup2.findViewById(R.id.fi3), new oq(this));
                ((kq1.a) ((lq1.v) bv4.n0.c(lq1.v.class))).ae(viewGroup2.findViewById(R.id.fi3), 8, 25561);
            }
            ViewGroup.LayoutParams layoutParams2 = viewGroup2.getLayoutParams();
            kotlin.jvm.internal.o.e(layoutParams2, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
            ((ViewGroup.MarginLayoutParams) layoutParams2).setMarginEnd((int) (I3() ? viewGroup2.getContext().getResources().getDimension(R.dimen.db) : viewGroup2.getContext().getResources().getDimension(R.dimen.cn)));
            View viewFindViewById = viewGroup2.findViewById(R.id.fi3);
            if (((zd2.v0) business(zd2.v0.class)).E4()) {
                viewFindViewById.setPadding(viewFindViewById.getPaddingLeft(), viewFindViewById.getPaddingTop(), viewFindViewById.getPaddingRight(), 0);
            }
        }
        if (!((zd2.v0) business(zd2.v0.class)).H5) {
            ((xb0.h3) ((yb0.x2) bv4.n0.c(yb0.x2.class))).aa();
        }
        Context context4 = pluginLayout.getContext();
        kotlin.jvm.internal.o.f(context4, "getContext(...)");
        d05.z zVar = d05.z.f207384a;
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        androidx.lifecycle.c1 c1VarA = zVar.a((AppCompatActivity) context4).a(bd2.v.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        if (((zd2.v0) business(zd2.v0.class)).W4()) {
            l4();
        }
        m4();
    }

    @Override // d72.b, com.tencent.mm.plugin.finder.live.controller.base.LiveRoomController
    public void onViewUnmount(ViewGroup pluginLayout) {
        Intent intent;
        vh0.p pVar;
        Context context;
        bd2.q qVar;
        kotlin.jvm.internal.o.g(pluginLayout, "pluginLayout");
        this.f208505i = null;
        this.T.clear();
        com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "unMount", null);
        ViewGroup viewGroup = this.f430556J;
        if (viewGroup != null && (context = viewGroup.getContext()) != null) {
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            bd2.v vVar = (bd2.v) zVar.a((AppCompatActivity) context).a(bd2.v.class);
            if (!vVar.f14521e) {
                c75.c cVar = this.A;
                qb2.h hVar = cVar instanceof qb2.h ? (qb2.h) cVar : null;
                if (hVar != null && vVar.f14524h.contains(hVar) && (qVar = vVar.f14522f) != null) {
                    qVar.j();
                }
            }
        }
        th0.q qVarE = qb2.nc.f334681a.e();
        boolean z16 = ((qVarE == null || (pVar = qVarE.D) == null) ? false : pVar.f381735i) && ((zd2.v0) business(zd2.v0.class)).f444147f5 == 3;
        ((zd2.v0) business(zd2.v0.class)).getClass();
        if (!z16 && !((zd2.v0) business(zd2.v0.class)).H5) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.LivePromoteBannerController", "landscape click don't clear webview controller", null);
            yb0.x2 x2Var = (yb0.x2) bv4.n0.c(yb0.x2.class);
            if (x2Var != null) {
                ((xb0.h3) x2Var).aa();
            }
        }
        this.f430561q = false;
        this.f430560p = false;
        this.f430566v = 0L;
        this.f430564t = -1;
        this.f430562r = null;
        this.A = null;
        this.f430563s = "";
        this.f430568x.clear();
        this.f430570z.clear();
        this.f430569y.clear();
        WxRecyclerAdapter wxRecyclerAdapter = this.f430559o;
        if (wxRecyclerAdapter != null) {
            wxRecyclerAdapter.notifyDataSetChanged();
        }
        f430553q1 = null;
        this.f430567w = false;
        MMActivity mMActivityA3 = A3();
        if (mMActivityA3 != null && (intent = mMActivityA3.getIntent()) != null) {
            intent.removeExtra("FINDER_JUMP_INFO_WITH_OUTSIDE");
        }
        kotlinx.coroutines.q2 q2Var = this.B;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var2 = this.N;
        if (q2Var2 != null) {
            kotlinx.coroutines.o2.a(q2Var2, null, 1, null);
        }
        kotlinx.coroutines.q2 q2Var3 = this.f430557m;
        if (q2Var3 != null) {
            kotlinx.coroutines.o2.a(q2Var3, null, 1, null);
        }
        ((zd2.v0) business(zd2.v0.class)).Y2 = false;
        ViewGroup viewGroup2 = this.f430556J;
        if (viewGroup2 != null) {
            viewGroup2.removeOnLayoutChangeListener(this.L);
        }
        this.f430556J = null;
        this.f430558n = null;
        this.F = null;
        this.E = null;
        this.G = null;
        this.H = null;
        this.I = null;
        this.K = null;
        this.f430559o = null;
        com.tencent.mm.plugin.finder.view.w2 w2Var = this.R;
        if (w2Var != null) {
            w2Var.h();
        }
        ValueAnimator valueAnimator = this.P;
        if (valueAnimator != null) {
            valueAnimator.cancel();
        }
        ValueAnimator valueAnimator2 = this.Q;
        if (valueAnimator2 != null) {
            valueAnimator2.cancel();
        }
    }
}
