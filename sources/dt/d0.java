package dt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIRecord;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class d0 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d0(rs.f uiParams, MvvmList<rs.b> mvvmList) {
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
        ju0.l lVar = new ju0.l();
        lVar.f284230e = new b0(item, this);
        lVar.f284231f = new c0(this, item);
        mvvmView.setViewModel(lVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        Intent intent;
        Bundle bundleExtra;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        rs.f fVar = this.f215885e;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        long jP = fVar.p();
        g73.a aVar = new g73.a(jP, fVar.t());
        i8 i8VarM = sn0.g0.U0.m(aVar);
        if (i8VarM == null) {
            return;
        }
        iz4.e eVar = (iz4.e) bv4.n0.c(iz4.e.class);
        String str = i8VarM.G;
        xn4.h hVar = item.f348870e;
        if (((fn.e) eVar).Ia(context, str, hVar.getString(hVar.f329097d + 10))) {
            return;
        }
        Intent intent2 = new Intent();
        intent2.setClassName(context, "com.tencent.mm.plugin.record.ui.RecordMsgImageUI");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMediaGalleryUIRecord()) == 1) {
            intent2.setClassName(context, "com.tencent.mm.ui.media.MediaGalleryContainerUI");
            d05.j0.a(intent2, h25.h.class);
            int[] iArr = new int[2];
            view.getLocationOnScreen(iArr);
            int width = view.getWidth();
            int height = view.getHeight();
            intent2.putExtra("img_gallery_left", iArr[0]);
            intent2.putExtra("img_gallery_top", iArr[1]);
            intent2.putExtra("img_gallery_width", width);
            intent2.putExtra("img_gallery_height", height);
        }
        intent2.putExtra("message_id", jP);
        intent2.putExtra("message_talker", aVar.a());
        intent2.putExtra("record_data_id", hVar.getString(hVar.f329097d + 3));
        intent2.putExtra("params", fVar.toJson().toString());
        intent2.putExtra("from_scene", 0);
        intent2.putExtra("chatTypeForAppbrand", vt0.d.a(aVar.a()));
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null && (intent = activity.getIntent()) != null && (bundleExtra = intent.getBundleExtra("_stat_obj")) != null) {
            intent2.putExtra("_stat_obj", bundleExtra);
        }
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent2);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailImgItemConvert", "goToImage", "(Landroid/view/View;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailUIParams;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailImgItemConvert", "goToImage", "(Landroid/view/View;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailUIParams;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MvvmView mvvmViewL = ((xz4.a) nVarAa).l(context);
        mvvmViewL.setId(R.id.tr_);
        containerView.addView(mvvmViewL, -2, -2);
    }
}
