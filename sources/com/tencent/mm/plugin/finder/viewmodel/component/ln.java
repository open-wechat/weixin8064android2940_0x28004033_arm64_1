package com.tencent.mm.plugin.finder.viewmodel.component;

import android.app.Activity;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes2.dex */
public final class ln extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ pn f127028d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public ln(pn pnVar) {
        super(1);
        this.f127028d = pnVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        FinderObject it = (FinderObject) obj;
        kotlin.jvm.internal.o.g(it, "it");
        pn pnVar = this.f127028d;
        pnVar.K3(false);
        pn.B3(pnVar, false);
        View viewD3 = pnVar.D3();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(viewD3, arrayList.toArray(), "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewD3.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewD3, "com/tencent/mm/plugin/finder/viewmodel/component/FinderHorizontalVideoNewFormUIC$requestRefresh$1", "invoke", "(Lcom/tencent/mm/protocal/protobuf/FinderObject;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        Activity context = pnVar.getContext();
        kotlin.jvm.internal.o.g(context, "context");
        d05.z zVar = d05.z.f207384a;
        if (!(context instanceof AppCompatActivity)) {
            throw new IllegalStateException("Check failed.".toString());
        }
        pg pgVar = (pg) zVar.a((AppCompatActivity) context).a(pg.class);
        kotlin.jvm.internal.o.d(pgVar);
        pgVar.K3(true, false);
        pgVar.G3();
        return oh5.f0.f319900a;
    }
}
