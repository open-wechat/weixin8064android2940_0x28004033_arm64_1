package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature.appmsg.ui.RecordDetailUI;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.ui.chatting.viewitems.mvvmview.ChattingRecordMvvmView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class u0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.p pVar = new ju0.p();
        pVar.f284249f = R.drawable.f38815d34;
        xn4.h hVar = item.f348870e;
        pVar.f284247d = hVar.getString(hVar.f329097d + 0);
        pVar.f284248e = hVar.getString(hVar.f329097d + 1);
        pVar.f284250g = new t0(this, item);
        mvvmView.setViewModel(pVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        String xml;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        xn4.h hVar = item.f348870e;
        xn4.h0 h0VarL = hVar.L();
        if (h0VarL == null || (xml = h0VarL.toXml()) == null) {
            xml = "";
        }
        rs.f fVar = new rs.f();
        rs.f fVar2 = this.f215885e;
        fVar.z(fVar2.p());
        fVar.B(fVar2.s());
        fVar.C(fVar2.t());
        fVar.A(fVar2.r());
        fVar.y(0);
        fVar.D(xml);
        fVar.G(hVar.getString(hVar.f329097d + 0));
        fVar.E(false);
        fVar.x(fVar2.k() + 1);
        Intent intent = new Intent(view.getContext(), (Class<?>) RecordDetailUI.class);
        intent.putExtra("params", fVar.toJson().toString());
        Context context = view.getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailRecordItemConvert", "onClickFromRefer", "(Landroid/view/View;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailRecordItemConvert", "onClickFromRefer", "(Landroid/view/View;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        ChattingRecordMvvmView chattingRecordMvvmView = new ChattingRecordMvvmView(context, null, 0, 6, null);
        chattingRecordMvvmView.setId(R.id.tr_);
        containerView.addView(chattingRecordMvvmView, -2, -2);
    }
}
