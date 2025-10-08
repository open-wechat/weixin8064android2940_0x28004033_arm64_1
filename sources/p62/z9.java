package p62;

import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import wq4.rv1;

/* loaded from: classes.dex */
public final class z9 implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ gb f325267d;

    /* renamed from: e */
    public final /* synthetic */ String f325268e;

    public z9(gb gbVar, String str) {
        this.f325267d = gbVar;
        this.f325268e = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        String string;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$6$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        gb gbVar = this.f325267d;
        rv1 rv1Var = gbVar.I;
        if (rv1Var == null || (string = rv1Var.getString(4)) == null) {
            string = "";
        }
        linkedHashMap.put("notice_id", string);
        bv4.m mVarC = bv4.n0.c(pp2.qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        pp2.qa qaVar = (pp2.qa) mVarC;
        yc2.q1 q1Var = yc2.q1.f434339z;
        String str = gbVar.L;
        if (str == null) {
            kotlin.jvm.internal.o.o(gl.d4.COL_USERNAME);
            throw null;
        }
        pp2.qa.j5(qaVar, q1Var, linkedHashMap, null, "200", null, str, false, 84, null);
        Intent intent = new Intent();
        intent.putExtra("rawUrl", this.f325268e);
        oq4.l.j(gbVar.getContext(), "webview", ".ui.tools.WebViewUI", intent, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/live/component/FinderLiveVisitorNoticeQRCodeUIC$initView$6$3$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
