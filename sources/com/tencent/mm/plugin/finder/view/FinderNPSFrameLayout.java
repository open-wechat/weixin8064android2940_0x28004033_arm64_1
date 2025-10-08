package com.tencent.mm.plugin.finder.view;

import android.content.Context;
import android.util.AttributeSet;
import android.util.Base64;
import android.widget.FrameLayout;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.viewmodel.component.is;
import com.tencent.mm.plugin.finder.viewmodel.component.js;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.plugin.finder.viewmodel.component.ks;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragmentActivity;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;
import wq4.al2;
import wq4.bl2;
import wq4.cl2;
import wq4.uc2;
import wq4.vc2;
import wq4.wc2;

@Metadata(d1 = {"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u00012\u00020\u0002B\u001d\b\u0007\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0004\b\u000f\u0010\u0010J\u0006\u0010\u0004\u001a\u00020\u0003R\u001a\u0010\n\u001a\u00020\u00058\u0016X\u0096\u0004\u00a2\u0006\f\n\u0004\b\u0006\u0010\u0007\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0011"}, d2 = {"Lcom/tencent/mm/plugin/finder/view/FinderNPSFrameLayout;", "Landroid/widget/FrameLayout;", "Lji2/k;", "", "getCurPos", "Lkotlinx/coroutines/x0;", "p", "Lkotlinx/coroutines/x0;", "getMainScope", "()Lkotlinx/coroutines/x0;", "mainScope", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderNPSFrameLayout extends FrameLayout implements ji2.k {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f123513q = 0;

    /* renamed from: d, reason: collision with root package name */
    public int f123514d;

    /* renamed from: e, reason: collision with root package name */
    public WeakReference f123515e;

    /* renamed from: f, reason: collision with root package name */
    public c75.s0 f123516f;

    /* renamed from: g, reason: collision with root package name */
    public MMActivity f123517g;

    /* renamed from: h, reason: collision with root package name */
    public BaseFinderFeed f123518h;

    /* renamed from: i, reason: collision with root package name */
    public is f123519i;

    /* renamed from: m, reason: collision with root package name */
    public vc2 f123520m;

    /* renamed from: n, reason: collision with root package name */
    public FrameLayout f123521n;

    /* renamed from: o, reason: collision with root package name */
    public ji2.j f123522o;

    /* renamed from: p, reason: collision with root package name and from kotlin metadata */
    public final kotlinx.coroutines.x0 mainScope;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public FinderNPSFrameLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        kotlin.jvm.internal.o.g(context, "context");
        Object objA = kotlinx.coroutines.r3.a(null, 1, null);
        kotlinx.coroutines.o0 o0Var = kotlinx.coroutines.p1.f293214a;
        this.mainScope = kotlinx.coroutines.y0.a(((kotlinx.coroutines.b3) objA).plus(kotlinx.coroutines.internal.b0.f293133a));
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0180  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x019b  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x01a5  */
    /* JADX WARN: Removed duplicated region for block: B:7:0x001c  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final java.lang.Object a(com.tencent.mm.plugin.finder.view.FinderNPSFrameLayout r19, wq4.wc2 r20, boolean r21, kotlin.coroutines.Continuation r22) {
        /*
            Method dump skipped, instructions count: 441
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.view.FinderNPSFrameLayout.a(com.tencent.mm.plugin.finder.view.FinderNPSFrameLayout, wq4.wc2, boolean, kotlin.coroutines.Continuation):java.lang.Object");
    }

    public final void b() {
        WeakReference weakReference;
        com.tencent.mm.plugin.finder.feed.j8 j8Var;
        Context context = getContext();
        int i16 = com.tencent.mm.ui.widget.dialog.c4.f198366n;
        com.tencent.mm.ui.widget.dialog.b4 b4Var = new com.tencent.mm.ui.widget.dialog.b4(context);
        b4Var.f198353c = getContext().getString(R.string.f47835mr1);
        b4Var.b(R.raw.check_mark_regular);
        b4Var.c();
        BaseFinderFeed baseFinderFeed = this.f123518h;
        if (baseFinderFeed == null || (weakReference = this.f123515e) == null || (j8Var = (com.tencent.mm.plugin.finder.feed.j8) weakReference.get()) == null) {
            return;
        }
        c(js.f126803f);
        is isVar = this.f123519i;
        if (isVar != null) {
            isVar.f126690a = ks.f126927m;
        }
        j8Var.w0(baseFinderFeed);
    }

    public final void c(js reportType) {
        wc2 wc2Var;
        kotlin.jvm.internal.o.g(reportType, "reportType");
        is isVar = this.f123519i;
        if (isVar == null || (wc2Var = isVar.f126699j) == null) {
            return;
        }
        d(wc2Var, reportType);
    }

    public final void d(wc2 wc2Var, js jsVar) {
        int i16;
        is isVar = this.f123519i;
        if (isVar == null || isVar.f126690a == ks.f126927m) {
            return;
        }
        long j16 = isVar.f126691b;
        Long l16 = (Long) isVar.f126698i.get(Long.valueOf(wc2Var.getLong(0)));
        long jLongValue = l16 != null ? l16.longValue() : 0L;
        long jCurrentTimeMillis = jsVar == js.f126802e ? System.currentTimeMillis() : 0L;
        long jCurrentTimeMillis2 = jsVar == js.f126803f ? System.currentTimeMillis() : 0L;
        bl2 bl2Var = new bl2();
        BaseFinderFeed baseFinderFeed = this.f123518h;
        if (baseFinderFeed != null) {
            long itemId = baseFinderFeed.getItemId();
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            bl2Var.set(0, fx1.b.s(itemId));
        }
        bl2Var.set(1, Integer.valueOf(isVar.f126693d + 1));
        vc2 vc2Var = this.f123520m;
        if (vc2Var != null) {
            nz.r rVar = (nz.r) bv4.n0.c(nz.r.class);
            long j17 = vc2Var.getLong(0);
            ((mz.m) rVar).getClass();
            bl2Var.set(3, fx1.b.s(j17));
            nz.r rVar2 = (nz.r) bv4.n0.c(nz.r.class);
            long j18 = vc2Var.getLong(3);
            ((mz.m) rVar2).getClass();
            bl2Var.set(2, fx1.b.s(j18));
        }
        bl2Var.set(4, Integer.valueOf(isVar.f126692c));
        LinkedList linkedList = new LinkedList();
        int i17 = 0;
        for (Object obj : isVar.f126694e) {
            int i18 = i17 + 1;
            if (i17 < 0) {
                ph5.c0.p();
                throw null;
            }
            long jLongValue2 = ((Number) obj).longValue();
            Long l17 = (Long) ph5.n0.Y(isVar.f126695f, i17);
            long jLongValue3 = l17 != null ? l17.longValue() : 0L;
            cl2 cl2Var = new cl2();
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            cl2Var.set(0, fx1.b.s(jLongValue2));
            ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
            cl2Var.set(1, fx1.b.s(jLongValue3));
            byte[] bytes = isVar.f126697h.getBytes(wk5.c.f393260a);
            kotlin.jvm.internal.o.f(bytes, "getBytes(...)");
            cl2Var.set(2, Base64.encodeToString(bytes, 0));
            cl2Var.getList(3).addAll(isVar.f126696g);
            linkedList.add(cl2Var);
            i17 = i18;
        }
        bl2Var.set(5, linkedList);
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(7, fx1.b.s(jLongValue));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(8, fx1.b.s(jCurrentTimeMillis));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(9, fx1.b.s(j16));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(10, fx1.b.s(jCurrentTimeMillis2));
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(11, fx1.b.c());
        ((mz.m) ((nz.r) bv4.n0.c(nz.r.class))).getClass();
        bl2Var.set(12, fx1.b.d());
        String string = bl2Var.toJSON().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        int iOrdinal = jsVar.ordinal();
        if (iOrdinal == 0) {
            i16 = 47;
        } else if (iOrdinal == 1) {
            i16 = 48;
        } else {
            if (iOrdinal != 2) {
                throw new oh5.j();
            }
            i16 = 118;
        }
        fk2.i0.f(fk2.i0.f230361a, al2VarJ3, this.f123518h, i16, string, null, null, 48, null);
        com.tencent.mm.sdk.platformtools.m2.j("FinderNPSFrameLayout", "report NPS: ".concat(string), null);
    }

    /* renamed from: getCurPos, reason: from getter */
    public final int getF123514d() {
        return this.f123514d;
    }

    public kotlinx.coroutines.x0 getMainScope() {
        return this.mainScope;
    }

    @Override // ji2.k
    public void n1(wc2 question, uc2 answer, String inputText, List mutliAnswerIDs) {
        wc2 wc2Var;
        LinkedList list;
        Object next;
        kotlin.jvm.internal.o.g(question, "question");
        kotlin.jvm.internal.o.g(answer, "answer");
        kotlin.jvm.internal.o.g(inputText, "inputText");
        kotlin.jvm.internal.o.g(mutliAnswerIDs, "mutliAnswerIDs");
        is isVar = this.f123519i;
        if (isVar != null) {
            isVar.f126697h = inputText;
            ArrayList arrayList = new ArrayList();
            Iterator it = mutliAnswerIDs.iterator();
            while (true) {
                if (!it.hasNext()) {
                    break;
                }
                Object next2 = it.next();
                String string = next2 != null ? next2.toString() : null;
                if (string != null) {
                    arrayList.add(string);
                }
            }
            isVar.f126696g = ph5.z.x0(arrayList.toArray(new String[0]));
            is isVar2 = this.f123519i;
            if (isVar2 != null) {
                Long lValueOf = Long.valueOf(answer.getLong(0));
                List list2 = isVar2.f126695f;
                if (!list2.contains(lValueOf)) {
                    list2.add(Long.valueOf(answer.getLong(0)));
                }
            }
            d(question, js.f126802e);
            int integer = answer.getInteger(5);
            if (integer == 1) {
                b();
                return;
            }
            if (integer != 2) {
                return;
            }
            vc2 vc2Var = this.f123520m;
            if (vc2Var == null || (list = vc2Var.getList(1)) == null) {
                wc2Var = null;
            } else {
                Iterator it5 = list.iterator();
                while (true) {
                    if (!it5.hasNext()) {
                        next = null;
                        break;
                    } else {
                        next = it5.next();
                        if (((wc2) next).getLong(0) == answer.getLong(6)) {
                            break;
                        }
                    }
                }
                wc2Var = (wc2) next;
            }
            if (wc2Var != null) {
                kotlinx.coroutines.l.d(getMainScope(), null, null, new ce(this, wc2Var, null), 3, null);
            } else {
                b();
            }
        }
    }

    @Override // ji2.k
    public void onCloseNPS() {
        throw new oh5.k("An operation is not implemented: Not yet implemented");
    }
}
