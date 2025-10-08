package a62;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.e4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.y2;
import com.tencent.mm.ui.pg;
import com.tencent.mm.ui.qg;
import com.tencent.mm.ui.widget.MMNeat7extView;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.TreeSet;
import kotlin.jvm.internal.o;
import ph5.z;
import rg0.j1;
import wq4.a16;
import zd2.b2;

/* loaded from: classes3.dex */
public final class d implements g {

    /* renamed from: a, reason: collision with root package name */
    public ViewGroup f1400a;

    /* renamed from: b, reason: collision with root package name */
    public final TreeSet f1401b;

    /* renamed from: c, reason: collision with root package name */
    public f f1402c;

    public d(ViewGroup viewGroup) {
        this.f1400a = viewGroup;
        TreeSet treeSet = new TreeSet(b.f1398d);
        z.p0(new f[0], treeSet);
        this.f1401b = treeSet;
    }

    public final void a() {
        f fVar = (f) this.f1401b.pollFirst();
        if (fVar == null) {
            return;
        }
        fVar.f1408b = this;
        j jVar = (j) fVar;
        ViewGroup viewGroup = this.f1400a;
        Context context = viewGroup != null ? viewGroup.getContext() : null;
        if (context == null) {
            context = a3.f181960a;
            o.f(context, "getContext(...)");
        }
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.czb, this.f1400a, false);
        o.d(viewInflate);
        MMNeat7extView mMNeat7extView = (MMNeat7extView) viewInflate.findViewById(R.id.o4e);
        a16 a16VarI3 = ((b2) jVar.f1413e.business(b2.class)).I3();
        Object objValueOf = a16VarI3 != null ? Integer.valueOf(a16VarI3.getInteger(0)) : 30L;
        g gVar = jVar.f1408b;
        if (gVar == null) {
            o.o("partHost");
            throw null;
        }
        ViewGroup viewGroup2 = ((d) gVar).f1400a;
        Context context2 = viewGroup2 != null ? viewGroup2.getContext() : null;
        if (context2 == null) {
            context2 = a3.f181960a;
            o.f(context2, "getContext(...)");
        }
        String string = context2.getResources().getString(R.string.dkn);
        o.f(string, "getString(...)");
        String str = String.format(string, Arrays.copyOf(new Object[]{String.valueOf(objValueOf)}, 1));
        o.f(str, "format(...)");
        mMNeat7extView.b(str);
        fVar.f1409c = viewInflate;
        ViewGroup viewGroup3 = this.f1400a;
        if (viewGroup3 != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewGroup3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "tryTipImmediate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewGroup3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewGroup3, "com/tencent/mm/plugin/finder/live/bottomtip/BottomTipManager", "tryTipImmediate", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        ViewGroup viewGroup4 = this.f1400a;
        if (viewGroup4 != null) {
            viewGroup4.removeAllViews();
        }
        ViewGroup viewGroup5 = this.f1400a;
        if (viewGroup5 != null) {
            viewGroup5.addView(viewInflate);
        }
        j1.u().d().x(y2.USERINFO_FINDER_FREE_FLOAT_MSG_TIP_BOOLEAN_SYNC, Boolean.TRUE);
        e4 e4Var = jVar.f1414f;
        e4Var.d();
        e4Var.c(8000L, 8000L);
        ViewGroup viewGroup6 = this.f1400a;
        if (viewGroup6 != null) {
            viewGroup6.setOnClickListener(new c(fVar));
        }
        ViewGroup viewGroup7 = this.f1400a;
        ViewGroup.LayoutParams layoutParams = viewGroup7 != null ? viewGroup7.getLayoutParams() : null;
        RelativeLayout.LayoutParams layoutParams2 = layoutParams instanceof RelativeLayout.LayoutParams ? (RelativeLayout.LayoutParams) layoutParams : null;
        if (layoutParams2 == null) {
            layoutParams2 = new RelativeLayout.LayoutParams(-2, -2);
        }
        layoutParams2.leftMargin = yq.h.a(a3.f181960a, 12);
        pg pgVarA = qg.a(a3.f181960a);
        int[] iArr = new int[2];
        fVar.f1407a.getLocationInWindow(iArr);
        m2.j("BottomTipManager", "calculateMargBottom x=" + iArr[0] + " y=" + iArr[1], null);
        layoutParams2.bottomMargin = (pgVarA.f196355b - iArr[1]) - yq.h.a(a3.f181960a, 8);
        f fVar2 = this.f1402c;
        if (fVar2 != null) {
            fVar2.a();
        }
        this.f1402c = fVar;
    }
}
