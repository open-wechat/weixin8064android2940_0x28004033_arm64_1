package wd2;

import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;
import com.tencent.mm.protocal.protobuf.MiniAppInfo;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;
import java.util.Collections;
import pp2.p7;

/* loaded from: classes.dex */
public final class v4 extends UIComponent implements p7 {

    /* renamed from: d */
    public static int f391129d;

    /* renamed from: e */
    public static FinderJumpInfo f391130e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
    }

    public void B3(int i16, FinderJumpInfo finderJumpInfo, boolean z16) {
        f391129d = i16;
        f391130e = finderJumpInfo;
        boolean z17 = true;
        if (finderJumpInfo != null) {
            MiniAppInfo mini_app_info = finderJumpInfo.getMini_app_info();
            String app_id = mini_app_info != null ? mini_app_info.getApp_id() : null;
            MiniAppInfo mini_app_info2 = finderJumpInfo.getMini_app_info();
            String path = mini_app_info2 != null ? mini_app_info2.getPath() : null;
            if (app_id != null && path != null) {
                ((com.tencent.mm.plugin.appbrand.service.m5) bv4.n0.c(com.tencent.mm.plugin.appbrand.service.m5.class)).l4("", app_id, path, 0);
            }
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderLiveSelfUIC", "flag:" + i16 + ", isFromCache:" + z16, null);
        if (!z16) {
            rg0.j1.u().d().x(com.tencent.mm.storage.y2.USERINFO_FINDER_SELF_UI_SHOW_ORDER_INT_SYNC, Integer.valueOf(i16));
        }
        View viewFindViewById = findViewById(R.id.hpr);
        if (viewFindViewById != null) {
            x52.c2 c2Var = x52.c2.f420104a;
            if (((Number) ((o32.g) ((oh5.n) x52.c2.f420112i).getValue()).p()).intValue() != 1 || f391129d != 1 || (((Number) c2Var.a().p()).intValue() != 0 && (((Number) c2Var.a().p()).intValue() != 1 || f391130e == null))) {
                z17 = false;
            }
            if (!z17) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC", "refreshLiveOrder", "(ILcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC", "refreshLiveOrder", "(ILcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                return;
            }
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(0);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC", "refreshLiveOrder", "(ILcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/live/viewmodel/component/FinderLiveSelfUIC", "refreshLiveOrder", "(ILcom/tencent/mm/protocal/protobuf/FinderJumpInfo;Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setOnClickListener(new u4(this, finderJumpInfo));
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        x52.c2 c2Var = x52.c2.f420104a;
        if (((Number) ((o32.g) ((oh5.n) x52.c2.K).getValue()).p()).intValue() == 1) {
            f391129d = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_SELF_UI_SHOW_ORDER_INT_SYNC, 0);
        }
        B3(f391129d, f391130e, true);
    }
}
