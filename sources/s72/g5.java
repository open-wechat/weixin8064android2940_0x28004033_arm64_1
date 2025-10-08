package s72;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import java.util.ArrayList;
import java.util.Collections;
import wq4.al2;
import wq4.jp1;

/* loaded from: classes2.dex */
public final class g5 extends u42.c {

    /* renamed from: e, reason: collision with root package name */
    public final String f352978e;

    /* renamed from: f, reason: collision with root package name */
    public kotlinx.coroutines.q2 f352979f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f352980g;

    /* renamed from: h, reason: collision with root package name */
    public di5.a f352981h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g5(u42.g store) {
        super(store);
        kotlin.jvm.internal.o.g(store, "store");
        this.f352978e = "LiveLongPressTipsController";
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void C3() {
        /*
            Method dump skipped, instructions count: 484
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.g5.C3():void");
    }

    /* JADX WARN: Removed duplicated region for block: B:23:0x004b  */
    @Override // u42.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void D3() {
        /*
            Method dump skipped, instructions count: 322
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: s72.g5.D3():void");
    }

    @Override // u42.c
    public void F3(View view, Intent intent) {
        kotlin.jvm.internal.o.g(view, "view");
        M3();
    }

    @Override // u42.c
    public void G3(View view) {
        String string;
        FinderItem feedObject;
        jp1 liveInfo;
        kotlin.jvm.internal.o.g(view, "view");
        v42.e eVar = (v42.e) B3(v42.e.class);
        al2 al2VarQ3 = eVar != null ? ((v32.l) eVar).Q3() : null;
        com.tencent.mm.plugin.finder.assist.u3 u3Var = com.tencent.mm.plugin.finder.assist.u3.f97096a;
        yc2.q1 q1Var = yc2.q1.O2;
        oh5.l[] lVarArr = new oh5.l[1];
        BaseFinderFeed baseFinderFeed = this.f369882d.f369889h;
        if (baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (liveInfo = feedObject.getLiveInfo()) == null || (string = Long.valueOf(liveInfo.getLong(0)).toString()) == null) {
            string = "";
        }
        lVarArr[0] = new oh5.l("liveid", string);
        u3Var.d(al2VarQ3, q1Var, ph5.c1.h(lVarArr));
    }

    @Override // u42.c
    public void I3() {
        M3();
    }

    public final void M3() {
        c75.s0 s0Var = this.f369882d.f369890i;
        View viewN = s0Var != null ? s0Var.n(R.id.sxp) : null;
        if (viewN != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewN, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveLongPressTipsController", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewN.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewN, "com/tencent/mm/plugin/finder/live/convert/convertcontroller/LiveLongPressTipsController", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        kotlinx.coroutines.q2 q2Var = this.f352979f;
        if (q2Var != null) {
            kotlinx.coroutines.o2.a(q2Var, null, 1, null);
        }
        this.f352981h = null;
    }
}
