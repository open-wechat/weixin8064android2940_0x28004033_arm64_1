package com.tencent.mm.plugin.finder.live.viewmodel;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.Collections;
import java.util.Date;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import org.json.JSONObject;
import pp2.qa;
import wq4.bh1;
import wq4.cw1;
import wq4.rv1;
import wq4.s62;
import wq4.xu4;

/* loaded from: classes.dex */
public final class b7 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f110510d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ w7 f110511e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ boolean f110512f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f110513g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b7(rv1 rv1Var, w7 w7Var, boolean z16, kotlin.jvm.internal.h0 h0Var, Continuation continuation) {
        super(2, continuation);
        this.f110510d = rv1Var;
        this.f110511e = w7Var;
        this.f110512f = z16;
        this.f110513g = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new b7(this.f110510d, this.f110511e, this.f110512f, this.f110513g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws JSONException {
        b7 b7Var = (b7) create((kotlinx.coroutines.x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        b7Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        s5 s5Var;
        kotlinx.coroutines.flow.i2 i2Var;
        kotlinx.coroutines.flow.i2 i2Var2;
        zd2.q6 q6Var;
        LinkedList linkedList;
        LinkedList linkedList2;
        cw1 cw1Var;
        cw1 cw1Var2;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        rv1 rv1Var = this.f110510d;
        long integer = rv1Var.getInteger(0) * 1000;
        int integer2 = rv1Var.getInteger(20);
        w7 w7Var = this.f110511e;
        if (integer2 == 1) {
            TextView textView = w7Var.f111036s;
            if (textView != null) {
                textView.setText(w7Var.getRootView().getContext().getResources().getString(R.string.mi8));
            }
        } else {
            Date date = new Date(integer);
            Calendar calendar = Calendar.getInstance();
            calendar.setTime(date);
            int i16 = calendar.get(2) + 1;
            int i17 = calendar.get(5);
            md2.j4 j4Var = md2.j4.f304079a;
            String strZ = j4Var.z(calendar.get(11));
            String strZ2 = j4Var.z(calendar.get(12));
            int i18 = (!(w7Var.getContext().getResources().getConfiguration().orientation == 2) || js4.e.f284028g <= 1.0f) ? rv1Var.getInteger(18) == 1 ? R.string.m97 : R.string.m0i : R.string.lup;
            TextView textView2 = w7Var.f111036s;
            if (textView2 != null) {
                textView2.setText(w7Var.getRootView().getContext().getResources().getString(i18, new Integer(i16), new Integer(i17), strZ, strZ2));
            }
        }
        String string = rv1Var.getString(3);
        if (string != null) {
            if (!(string.length() > 0)) {
                string = null;
            }
            if (string != null) {
                tb2.e eVar = w7Var.A;
                kotlinx.coroutines.flow.i2 i2Var3 = eVar != null ? ((zd2.z0) eVar.a(zd2.z0.class)).f444370q : null;
                if (i2Var3 != null) {
                    ((kotlinx.coroutines.flow.g3) i2Var3).i(string);
                }
            }
        }
        String string2 = rv1Var.getString(23);
        if (string2 != null) {
            if (!(string2.length() > 0)) {
                string2 = null;
            }
            if (string2 != null) {
                tb2.e eVar2 = w7Var.A;
                kotlinx.coroutines.flow.i2 i2Var4 = eVar2 != null ? ((zd2.z0) eVar2.a(zd2.z0.class)).f444371r : null;
                if (i2Var4 != null) {
                    ((kotlinx.coroutines.flow.g3) i2Var4).i(string2);
                }
            }
        }
        xu4 xu4Var = (xu4) rv1Var.getCustom(10);
        if ((xu4Var != null && xu4Var.getBoolean(0)) && this.f110512f) {
            tb2.e eVar3 = w7Var.A;
            if (eVar3 != null && (i2Var2 = ((zd2.z0) eVar3.a(zd2.z0.class)).f444372s) != null && (q6Var = (zd2.q6) ((kotlinx.coroutines.flow.g3) i2Var2).getValue()) != null) {
                bh1 bh1Var = new bh1();
                s62 s62Var = new s62();
                xu4 xu4Var2 = (xu4) rv1Var.getCustom(10);
                if (xu4Var2 == null || (cw1Var2 = (cw1) xu4Var2.getCustom(6)) == null || (linkedList = cw1Var2.getList(1)) == null) {
                    linkedList = new LinkedList();
                }
                s62Var.set(0, linkedList);
                xu4 xu4Var3 = (xu4) rv1Var.getCustom(10);
                if (xu4Var3 == null || (cw1Var = (cw1) xu4Var3.getCustom(6)) == null || (linkedList2 = cw1Var.getList(2)) == null) {
                    linkedList2 = new LinkedList();
                }
                s62Var.set(1, linkedList2);
                LinkedList linkedList3 = new LinkedList();
                linkedList3.addAll(s62Var.getList(0));
                linkedList3.addAll(s62Var.getList(1));
                s62Var.set(2, linkedList3);
                bh1Var.set(2, s62Var);
                bh1Var.set(0, 2);
                xu4 xu4Var4 = (xu4) rv1Var.getCustom(10);
                bh1Var.set(1, Integer.valueOf(xu4Var4 != null ? xu4Var4.getInteger(1) : 0));
                q6Var.i(bh1Var);
                q6Var.f444032e = q6Var.a(0);
            }
            tb2.e eVar4 = w7Var.A;
            zd2.q6 q6Var2 = (eVar4 == null || (i2Var = ((zd2.z0) eVar4.a(zd2.z0.class)).f444372s) == null) ? null : (zd2.q6) ((kotlinx.coroutines.flow.g3) i2Var).getValue();
            if (q6Var2 != null) {
                q6Var2.f444041n = true;
            }
            com.tencent.mm.plugin.finder.live.plugin.i iVar = w7Var.f111027g;
            if (iVar != null && (s5Var = (s5) iVar.T0(s5.class)) != null) {
                s5.Q3(s5Var, null, 1, null);
            }
        }
        View view = w7Var.f111035r;
        if (view != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC$setLiveNoticeInfo$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/live/viewmodel/FinderLivePostUIC$setLiveNoticeInfo$2$1", "invokeSuspend", "(Ljava/lang/Object;)Ljava/lang/Object;", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        bv4.m mVarC = bv4.n0.c(yc2.h0.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        yc2.a1 a1Var = yc2.a1.f433727e;
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("type", "1");
        jSONObject.put("notice_id", String.valueOf(rv1Var.getString(4)));
        qa.wf(qaVar, 51L, jSONObject.toString(), null, 4, null);
        View view2 = w7Var.f111035r;
        if (view2 != null) {
            view2.setOnClickListener(new a7(w7Var, rv1Var, this.f110513g));
        }
        return oh5.f0.f319900a;
    }
}
