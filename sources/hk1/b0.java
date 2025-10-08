package hk1;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.c1;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.tools.l6;
import com.tencent.mm.ui.widget.dialog.r3;
import java.util.ArrayList;

/* loaded from: classes3.dex */
public final class b0 extends UIComponent {

    /* renamed from: d */
    public r3 f262342d;

    /* renamed from: e */
    public final androidx.lifecycle.j0 f262343e;

    /* renamed from: f */
    public final oh5.g f262344f;

    /* renamed from: g */
    public final oh5.g f262345g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b0(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f262343e = new androidx.lifecycle.j0();
        this.f262344f = oh5.h.a(new v(activity));
        this.f262345g = oh5.h.a(new w(activity));
    }

    public final void B3(qb3.p pVar, MvvmList mvvmList) {
        Object qVar;
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
        ArrayList arrayList = mvvmList.f143239o;
        qb3.f fVar = mvvmList.f143231d;
        kotlin.jvm.internal.o.e(fVar, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.data.BizPCRecentReadDataSource");
        if (((jk1.g) fVar).f280508f) {
            qVar = p.f262389a;
        } else {
            qb3.p pVar2 = qb3.p.f335235f;
            if (pVar == pVar2 && arrayList.isEmpty()) {
                qVar = s.f262392a;
            } else {
                qb3.p pVar3 = qb3.p.f335234e;
                qVar = ((pVar == pVar3 || pVar == qb3.p.f335233d) && arrayList.isEmpty()) ? r.f262391a : ((pVar == pVar3 || pVar == qb3.p.f335233d) && mvvmList.f143236i) ? new q(u.f262394e) : (pVar != pVar2 || mvvmList.f143236i) ? new q(u.f262393d) : new q(u.f262395f);
            }
        }
        this.f262343e.postValue(qVar);
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onCreateAfter(Bundle bundle) {
        super.onCreateAfter(bundle);
        AppCompatActivity activity = getActivity();
        kotlin.jvm.internal.o.e(activity, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
        BizPCRecentReadUI bizPCRecentReadUI = (BizPCRecentReadUI) activity;
        Activity context = getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA = zVar.a((AppCompatActivity) context).a(o.class);
        kotlin.jvm.internal.o.f(c1VarA, "get(...)");
        o oVar = (o) c1VarA;
        oVar.C3().f143245u.observe(bizPCRecentReadUI, new a0(this, oVar));
        TextView textView = (TextView) ((View) ((oh5.n) this.f262345g).getValue()).findViewById(R.id.lm3);
        AppCompatActivity activity2 = getActivity();
        kotlin.jvm.internal.o.e(activity2, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
        BizPCRecentReadUI bizPCRecentReadUI2 = (BizPCRecentReadUI) activity2;
        Activity context2 = getContext();
        kotlin.jvm.internal.o.g(context2, "context");
        if (!(context2 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA2 = zVar.a((AppCompatActivity) context2).a(o.class);
        kotlin.jvm.internal.o.f(c1VarA2, "get(...)");
        o oVar2 = (o) c1VarA2;
        Activity context3 = getContext();
        kotlin.jvm.internal.o.g(context3, "context");
        if (!(context3 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA3 = zVar.a((AppCompatActivity) context3).a(b0.class);
        kotlin.jvm.internal.o.f(c1VarA3, "get(...)");
        textView.setOnClickListener(new y(bizPCRecentReadUI2, oVar2, (b0) c1VarA3));
        l6.a(textView);
        AppCompatActivity activity3 = getActivity();
        kotlin.jvm.internal.o.e(activity3, "null cannot be cast to non-null type com.tencent.mm.plugin.brandservice.ui.personalcenter.recentread.BizPCRecentReadUI");
        BizPCRecentReadUI bizPCRecentReadUI3 = (BizPCRecentReadUI) activity3;
        Activity context4 = getContext();
        kotlin.jvm.internal.o.g(context4, "context");
        if (!(context4 instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        c1 c1VarA4 = zVar.a((AppCompatActivity) context4).a(o.class);
        kotlin.jvm.internal.o.f(c1VarA4, "get(...)");
        this.f262343e.observe(bizPCRecentReadUI3, new z((o) c1VarA4, this, bizPCRecentReadUI3));
    }
}
