package ko2;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import pp2.k9;
import pp2.qa;
import wq4.rv1;
import wq4.xv4;
import yc2.q1;

/* loaded from: classes.dex */
public final class c0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rv1 f292591d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ e0 f292592e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ String f292593f;

    public c0(rv1 rv1Var, e0 e0Var, String str) {
        this.f292591d = rv1Var;
        this.f292592e = e0Var;
        this.f292593f = str;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Intent intent = new Intent();
        rv1 rv1Var = this.f292591d;
        xv4 xv4Var = (xv4) rv1Var.getCustom(16);
        intent.putExtra("rawUrl", xv4Var != null ? xv4Var.getString(3) : null);
        intent.putExtra("convertActivityFromTranslucent", true);
        e0 e0Var = this.f292592e;
        oq4.l.j(e0Var.f111732d, "webview", ".ui.tools.WebViewUI", intent, null);
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        String string = rv1Var.getString(4);
        if (string == null) {
            string = "";
        }
        linkedHashMap.put("notice_id", string);
        bv4.m mVarC = bv4.n0.c(qa.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        qa qaVar = (qa) mVarC;
        q1 q1Var = q1.A;
        Context context = e0Var.f111732d;
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        qa.j5(qaVar, q1Var, linkedHashMap, null, String.valueOf(((jz) ((k9) zVar.a((AppCompatActivity) context).c(k9.class))).J3().getInteger(5)), null, this.f292593f, false, 84, null);
        ie0.a.h(this, "com/tencent/mm/plugin/finder/view/notice/NoticeBigCardWidget$refreshView$8", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
