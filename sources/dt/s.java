package dt;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.oj;
import java.util.ArrayList;
import java.util.Collections;
import pa0.f2;
import vj.j8;

/* loaded from: classes7.dex */
public final class s extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(rs.f uiParams, MvvmList<rs.b> mvvmList) {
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
        ju0.h hVar = new ju0.h();
        xn4.h hVar2 = item.f348870e;
        String string = hVar2.getString(hVar2.f329097d + 0);
        kotlin.jvm.internal.o.g(string, "<set-?>");
        hVar.f284183d = string;
        String strE0 = x8.e0(hVar2.getLong(hVar2.f329097d + 11));
        if (strE0 == null) {
            strE0 = "";
        }
        hVar.f284184e = strE0;
        hVar.f284185f = R.drawable.f38815d34;
        String strP = hVar2.p();
        hVar.f284187h = x8.G0(strP) ? oj.C() ? R.raw.app_attach_file_icon_photo_dark : R.raw.app_attach_file_icon_photo : x8.F0(strP) ? R.raw.app_attach_file_icon_video : ((f2) ((j8) bv4.n0.c(j8.class))).da(strP) ? oj.C() ? R.raw.ting_file_voice_icon_dark : R.raw.ting_file_voice_icon_light : ((as.s) ((bs.a0) bv4.n0.c(bs.a0.class))).aa(strP);
        hVar.f284201y = new r(this, containerView, item);
        mvvmView.setViewModel(hVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        q(context, item);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MvvmView mvvmViewF = ((xz4.a) nVarAa).f(context);
        mvvmViewF.setId(R.id.tr_);
        containerView.addView(mvvmViewF, -2, -2);
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0067  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x015a  */
    /* JADX WARN: Removed duplicated region for block: B:28:? A[RETURN, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void q(android.content.Context r17, rs.b r18) {
        /*
            Method dump skipped, instructions count: 358
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: dt.s.q(android.content.Context, rs.b):void");
    }

    public final void r(Context context, rs.b bVar) {
        String xml;
        Intent intent = new Intent();
        intent.setClassName(context, "com.tencent.mm.plugin.record.ui.RecordMsgFileUI");
        rs.f fVar = this.f215885e;
        intent.putExtra("message_id", fVar.p());
        intent.putExtra("message_talker", fVar.t());
        xn4.w wVar = fVar.f348878e;
        if (wVar == null || (xml = wVar.toXml()) == null) {
            xml = "";
        }
        intent.putExtra("record_xml", xml);
        xn4.h hVar = bVar.f348870e;
        intent.putExtra("record_data_id", hVar.getString(hVar.f329097d + 3));
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFileItemConvert", "startLegacyFileUI", "(Landroid/content/Context;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/feature/appmsg/ui/item/RecordDetailFileItemConvert", "startLegacyFileUI", "(Landroid/content/Context;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }
}
