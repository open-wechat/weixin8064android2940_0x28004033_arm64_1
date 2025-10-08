package com.tencent.mm.plugin.textstatus.convert.topic;

import android.content.Context;
import android.content.res.Resources;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.RecyclerView;
import c75.s0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.plugin.textstatus.ui.TextStatusExpandMoreFriendsView;
import com.tencent.mm.plugin.textstatus.ui.jf;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.qg;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import nt0.kc;
import rd5.t0;
import rd5.u0;

/* loaded from: classes10.dex */
public final class q extends a {

    /* renamed from: f, reason: collision with root package name */
    public final HashMap f163429f;

    /* renamed from: g, reason: collision with root package name */
    public final HashMap f163430g;

    /* renamed from: h, reason: collision with root package name */
    public final float f163431h;

    /* renamed from: i, reason: collision with root package name */
    public final float f163432i;

    /* renamed from: m, reason: collision with root package name */
    public final int f163433m;

    /* renamed from: n, reason: collision with root package name */
    public final int f163434n;

    /* renamed from: o, reason: collision with root package name */
    public final float f163435o;

    /* renamed from: p, reason: collision with root package name */
    public final float f163436p;

    /* renamed from: q, reason: collision with root package name */
    public final b64.f f163437q;

    /* renamed from: r, reason: collision with root package name */
    public final HashMap f163438r;

    /* renamed from: s, reason: collision with root package name */
    public final int f163439s;

    /* renamed from: t, reason: collision with root package name */
    public final float f163440t;

    /* renamed from: u, reason: collision with root package name */
    public RecyclerView f163441u;

    /* renamed from: v, reason: collision with root package name */
    public final Context f163442v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f163443w;

    public q(int i16, Context activity) throws Resources.NotFoundException {
        int dimensionPixelOffset;
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f163429f = new HashMap();
        this.f163430g = new HashMap();
        this.f163431h = a3.f181960a.getResources().getDimension(R.dimen.f36506cn);
        this.f163432i = a3.f181960a.getResources().getDimension(R.dimen.f36490c9);
        Integer numValueOf = Integer.valueOf(R.dimen.f36532dd);
        int dimensionPixelOffset2 = 0;
        if (numValueOf != null) {
            dimensionPixelOffset = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf.intValue());
        } else {
            dimensionPixelOffset = 0;
        }
        this.f163433m = dimensionPixelOffset;
        Integer numValueOf2 = Integer.valueOf(R.dimen.f36506cn);
        if (numValueOf2 != null) {
            dimensionPixelOffset2 = a3.f181960a.getResources().getDimensionPixelOffset(numValueOf2.intValue());
        }
        this.f163434n = dimensionPixelOffset2;
        this.f163435o = a3.f181960a.getResources().getDimension(R.dimen.f36550dv);
        this.f163436p = a3.f181960a.getResources().getDimension(R.dimen.f36489c8);
        this.f163437q = r44.f0.f341985a.M(tf1.a.a());
        this.f163438r = new HashMap();
        this.f163439s = qg.a(a3.f181960a).f196354a;
        this.f163440t = 1.3f;
        this.f163442v = activity;
    }

    public static final void o(q qVar, qb3.p pVar, s0 s0Var, c64.c cVar, View view) {
        String strA;
        String string;
        qVar.getClass();
        if (pVar == qb3.p.f335235f) {
            m2.j("MicroMsg.TextStatus.SquareItemConvert", "handleListLoadStateChanged: UIRefresh size=" + cVar.f19818d.f341982b.size() + ", itemHash=" + cVar.hashCode() + ", holderHash=" + s0Var.hashCode(), null);
            boolean z16 = qVar.f163443w;
            r44.e eVar = cVar.f19818d;
            if (!z16) {
                int i16 = (int) (((((qVar.f163439s - qVar.f163433m) - qVar.f163434n) - qVar.f163435o) / 2) * qVar.f163440t);
                int size = eVar.f341982b.size();
                float f16 = qVar.f163436p;
                if (size <= 2) {
                    view.getLayoutParams().height = ((int) f16) + i16;
                }
                if (3 <= size && size < 5) {
                    int iCeil = (int) Math.ceil(size / 2);
                    view.getLayoutParams().height = (i16 * iCeil) + (iCeil * ((int) f16));
                }
                if (size > 4) {
                    Context context = s0Var.f20431e;
                    kotlin.jvm.internal.o.f(context, "getContext(...)");
                    d05.z zVar = d05.z.f207384a;
                    if (!(context instanceof AppCompatActivity)) {
                        throw new IllegalStateException("Check failed.".toString());
                    }
                    HashMap map = (HashMap) ((jf) zVar.a((AppCompatActivity) context).a(jf.class)).f164096d;
                    String str = eVar.f341981a;
                    if ((map.containsKey(str) && kotlin.jvm.internal.o.b(map.get(str), Boolean.TRUE)) || !map.containsKey(str)) {
                        Context context2 = view.getContext();
                        kotlin.jvm.internal.o.f(context2, "getContext(...)");
                        TextStatusExpandMoreFriendsView textStatusExpandMoreFriendsView = new TextStatusExpandMoreFriendsView(context2, null, 0, 6, null);
                        textStatusExpandMoreFriendsView.measure(0, 0);
                        view.getLayoutParams().height = (i16 * 2) + (((int) f16) * 2) + textStatusExpandMoreFriendsView.getMeasuredHeight();
                    } else {
                        int iCeil2 = (int) Math.ceil(size / 2);
                        view.getLayoutParams().height = (i16 * iCeil2) + (iCeil2 * ((int) f16));
                    }
                }
            }
            ImageView imageView = (ImageView) s0Var.n(R.id.d0v);
            imageView.setVisibility(0);
            if (p64.i.a().J()) {
                ViewGroup.LayoutParams layoutParams = imageView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams2 = (LinearLayout.LayoutParams) layoutParams;
                layoutParams2.setMarginStart((int) qVar.f163431h);
                imageView.setLayoutParams(layoutParams2);
            }
            View viewN = s0Var.n(R.id.f42062ii3);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/textstatus/convert/topic/SquareItemConvert", "initStatusTitle", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/textstatus/model/topic/SameTopicFriendsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/textstatus/convert/topic/SquareItemConvert", "initStatusTitle", "(Lcom/tencent/mm/view/recyclerview/SimpleViewHolder;Lcom/tencent/mm/plugin/textstatus/model/topic/SameTopicFriendsItem;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            TextView textView = (TextView) s0Var.n(R.id.om7);
            ImageView imageView2 = (ImageView) s0Var.n(R.id.hnv);
            boolean zJ = p64.i.a().J();
            Context context3 = qVar.f163442v;
            if (zJ) {
                imageView2.setVisibility(8);
                textView.setTextColor(context3.getResources().getColor(R.color.f36050t8));
                ViewGroup.LayoutParams layoutParams3 = textView.getLayoutParams();
                kotlin.jvm.internal.o.e(layoutParams3, "null cannot be cast to non-null type android.widget.LinearLayout.LayoutParams");
                LinearLayout.LayoutParams layoutParams4 = (LinearLayout.LayoutParams) layoutParams3;
                layoutParams4.topMargin = (int) qVar.f163432i;
                textView.setLayoutParams(layoutParams4);
                textView.setTextSize(0, context3.getResources().getDimension(R.dimen.f36443b3));
            } else {
                oj.p0(textView.getPaint());
                imageView2.setVisibility(0);
                if (p64.i.a().x()) {
                    String strB = b64.c.b((b64.f) eVar.f341982b.get(0));
                    b64.f fVar = qVar.f163437q;
                    if (!kotlin.jvm.internal.o.b(strB, fVar != null ? b64.c.b(fVar) : null)) {
                        HashMap map2 = new HashMap();
                        Iterator it = eVar.f341982b.iterator();
                        while (it.hasNext()) {
                            String str2 = ((b64.f) it.next()).field_IconID;
                            if (map2.containsKey(str2)) {
                                Integer num = (Integer) map2.get(str2);
                                kotlin.jvm.internal.o.d(str2);
                                map2.put(str2, Integer.valueOf(num != null ? num.intValue() + 1 : 1));
                            } else {
                                kotlin.jvm.internal.o.d(str2);
                                map2.put(str2, 1);
                            }
                        }
                        HashSet hashSet = new HashSet();
                        int iIntValue = 0;
                        for (Map.Entry entry : map2.entrySet()) {
                            if (((Number) entry.getValue()).intValue() >= iIntValue) {
                                iIntValue = ((Number) entry.getValue()).intValue();
                                hashSet.add(entry.getKey());
                            }
                        }
                        if (hashSet.size() != 1) {
                            Iterator it5 = eVar.f341982b.iterator();
                            while (true) {
                                if (!it5.hasNext()) {
                                    strA = b64.c.a((b64.f) eVar.f341982b.get(0));
                                    break;
                                }
                                b64.f fVar2 = (b64.f) it5.next();
                                if (hashSet.contains(fVar2.field_IconID)) {
                                    strA = fVar2.field_IconID;
                                    break;
                                }
                            }
                        } else {
                            Iterator it6 = hashSet.iterator();
                            kotlin.jvm.internal.o.f(it6, "iterator(...)");
                            strA = it6.hasNext() ? (String) it6.next() : b64.c.a((b64.f) eVar.f341982b.get(0));
                        }
                    } else {
                        strA = fVar.field_IconID;
                    }
                    if (strA == null) {
                        strA = b64.c.a((b64.f) eVar.f341982b.get(0));
                    }
                } else {
                    strA = b64.c.a((b64.f) eVar.f341982b.get(0));
                }
                p64.f.U(p64.i.a(), imageView2, strA, s44.d.OUTLINED, s44.b.FG_0, (b64.f) eVar.f341982b.get(0), false, true, 32, null);
            }
            int size2 = eVar.f341982b.size();
            if (size2 > 0) {
                e64.o0 o0VarX = ja0.i0.x((ja0.i0) eVar.f341982b.get(0), false, 1, null);
                b64.f fVarM = r44.f0.f341985a.M(tf1.a.a());
                int i17 = kotlin.jvm.internal.o.b(fVarM != null ? fVarM.field_UserName : null, ((b64.f) eVar.f341982b.get(0)).field_UserName) ? size2 == 1 ? 4 : 3 : 2;
                if (p64.i.a().J()) {
                    long jF = kc.f(((b64.f) eVar.f341982b.get(0)).field_CreateTime) / 3600;
                    string = jF < 1 ? context3.getResources().getString(R.string.jx8) : context3.getResources().getString(R.string.jx6, Long.valueOf(jF));
                } else {
                    string = p64.i.a().F() ? context3.getResources().getString(R.string.jvq, Integer.valueOf(eVar.f341982b.size())) : p64.i.a().c(o0VarX, size2, p64.i.a().m(o0VarX), i17);
                }
                kotlin.jvm.internal.o.d(string);
                m2.j("MicroMsg.TextStatus.SquareItemConvert", "initStatusTitle: " + string + ", type=" + i17 + ", firstUser=" + ((b64.f) eVar.f341982b.get(0)).field_UserName + ", itemSize=" + eVar.f341982b.size() + ", itemHash=" + cVar.hashCode(), null);
                if (string.length() == 0) {
                    if (i17 == 1) {
                        string = context3.getResources().getString(R.string.jvt, Integer.valueOf(eVar.f341982b.size()), p64.i.a().m(ja0.i0.x((ja0.i0) eVar.f341982b.get(0), false, 1, null)));
                        kotlin.jvm.internal.o.d(string);
                    } else if (i17 == 3) {
                        string = context3.getResources().getString(R.string.jvu, Integer.valueOf(eVar.f341982b.size() - 1), p64.i.a().m(ja0.i0.x((ja0.i0) eVar.f341982b.get(0), false, 1, null)));
                        kotlin.jvm.internal.o.d(string);
                    } else if (i17 != 4) {
                        string = context3.getResources().getString(R.string.jvs, Integer.valueOf(eVar.f341982b.size()), p64.i.a().m(ja0.i0.x((ja0.i0) eVar.f341982b.get(0), false, 1, null)));
                        kotlin.jvm.internal.o.d(string);
                    } else {
                        string = context3.getResources().getString(R.string.jvr, p64.i.a().m(ja0.i0.x((ja0.i0) eVar.f341982b.get(0), false, 1, null)));
                        kotlin.jvm.internal.o.d(string);
                    }
                }
                textView.setText(string);
            }
        }
    }

    @Override // c75.r
    public int e() {
        return R.layout.doo;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x019a  */
    /* JADX WARN: Type inference failed for: r8v1, types: [java.lang.Object, java.util.List] */
    @Override // c75.r
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void h(c75.s0 r24, c75.c r25, int r26, int r27, boolean r28, java.util.List r29) {
        /*
            Method dump skipped, instructions count: 586
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.textstatus.convert.topic.q.h(c75.s0, c75.c, int, int, boolean, java.util.List):void");
    }

    @Override // com.tencent.mm.plugin.textstatus.convert.topic.a
    public void n(Context context, c64.c item) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(item, "item");
        String str = item.f19818d.f341981a;
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        MvvmList mvvmList = (MvvmList) this.f163429f.get(str);
        kotlin.jvm.internal.h0 h0Var = new kotlin.jvm.internal.h0();
        Object obj = this.f163430g.get(str);
        h0Var.f292782d = obj;
        if (obj != null && this.f163349e > 0) {
            int size = ((List) obj).size();
            int i16 = this.f163349e;
            if (size >= i16 + 1) {
                this.f163443w = true;
                int size2 = ((List) h0Var.f292782d).size();
                while (i16 < size2) {
                    if (mvvmList != null) {
                        mvvmList.t((pb3.d) ((List) h0Var.f292782d).get(i16));
                    }
                    i16++;
                }
                Object obj2 = h0Var.f292782d;
                List listSubList = ((List) obj2).subList(this.f163349e + 1, ((List) obj2).size());
                ArrayList arrayList = new ArrayList(ph5.d0.q(listSubList, 10));
                Iterator it = listSubList.iterator();
                while (it.hasNext()) {
                    arrayList.add(((d) it.next()).f163361e);
                }
                m2.j("MicroMsg.TextStatus.SquareItemConvert", "[closeArrowClick] otherFriendsList = " + arrayList, null);
                u0 u0Var = t0.f344539d;
                l lVar = new l(this, mvvmList, item, h0Var, arrayList);
                t0 t0Var = (t0) u0Var;
                t0Var.getClass();
                t0Var.z(lVar, 150L, false);
            }
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((HashMap) ((jf) zVar.a((AppCompatActivity) context).a(jf.class)).f164096d).put(str, Boolean.TRUE);
    }

    public void p(Context context, String str) {
        kotlin.jvm.internal.o.g(context, "context");
        if (str == null || wk5.n0.K(str)) {
            return;
        }
        MvvmList mvvmList = (MvvmList) this.f163429f.get(str);
        List list = (List) this.f163430g.get(str);
        if (list != null && this.f163349e > 0) {
            int size = list.size();
            int i16 = this.f163349e;
            if (size >= i16 + 1) {
                if (mvvmList != null) {
                    mvvmList.t((pb3.d) list.get(i16));
                }
                List listSubList = list.subList(this.f163349e + 1, list.size());
                if (mvvmList != null) {
                    MvvmList.o(mvvmList, listSubList, false, 2, null);
                }
            }
        }
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        ((HashMap) ((jf) zVar.a((AppCompatActivity) context).a(jf.class)).f164096d).put(str, Boolean.FALSE);
    }
}
