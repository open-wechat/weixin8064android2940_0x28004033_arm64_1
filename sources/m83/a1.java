package m83;

import android.os.Bundle;
import android.view.View;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.e3;
import com.tencent.mm.plugin.multitalk.ui.widget.projector.recyclerview.ScreenThumbLayoutManager;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public final class a1 extends kotlin.jvm.internal.q implements di5.p {

    /* renamed from: d */
    public final /* synthetic */ b1 f303369d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a1(b1 b1Var) {
        super(2);
        this.f303369d = b1Var;
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        View view = (View) obj;
        int iIntValue = ((Number) obj2).intValue();
        kotlin.jvm.internal.o.g(view, "view");
        m2.j("MicroMsg.ScreenProjectReportHelper", "markClickThumb", null);
        com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
        g0Var.B(1538L, 10L, 1L);
        b1 b1Var = this.f303369d;
        if (iIntValue != b1Var.f303389m) {
            Bundle bundle = new Bundle();
            bundle.putInt("thumb_flip_target_position", iIntValue);
            b1Var.f303378b.e(a.f303354n, bundle);
            if (b1Var.f303384h != null && iIntValue >= 0) {
                StringBuilder sb6 = new StringBuilder();
                sb6.append(iIntValue + 1);
                sb6.append('/');
                sb6.append(b1Var.f303390n);
                String string = sb6.toString();
                y0 y0Var = b1Var.f303386j;
                if (y0Var != null) {
                    y0Var.e(string);
                }
                p83.b bVar = b1Var.f303383g;
                if (bVar != null) {
                    bVar.f325786i = iIntValue;
                    bVar.notifyDataSetChanged();
                }
                ScreenThumbLayoutManager screenThumbLayoutManager = b1Var.f303381e;
                if (screenThumbLayoutManager != null) {
                    RecyclerView recyclerView = b1Var.f303384h;
                    kotlin.jvm.internal.o.d(recyclerView);
                    screenThumbLayoutManager.smoothScrollToPosition(recyclerView, new e3(), iIntValue);
                }
                m2.j("MicroMsg.ScreenProjectReportHelper", "markClickThumbFlipPage", null);
                g0Var.B(1538L, 11L, 1L);
            }
        }
        return oh5.f0.f319900a;
    }
}
