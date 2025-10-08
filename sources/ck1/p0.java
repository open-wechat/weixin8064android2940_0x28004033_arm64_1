package ck1;

import android.content.Context;
import android.view.MenuItem;
import com.tencent.mm.R;
import com.tencent.mm.plugin.brandservice.ui.EnterpriseBizContactListView;
import com.tencent.mm.sdk.platformtools.x8;
import tw4.t4;

/* loaded from: classes7.dex */
public class p0 implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ s0 f24527d;

    public p0(s0 s0Var) {
        this.f24527d = s0Var;
    }

    @Override // tw4.t4
    public void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        s0 s0Var = this.f24527d;
        if (!x8.K0(s0Var.f24543d) && menuItem.getItemId() == 1) {
            String str = s0Var.f24543d;
            EnterpriseBizContactListView enterpriseBizContactListView = (EnterpriseBizContactListView) s0Var.f24546g.get();
            if (enterpriseBizContactListView == null) {
                return;
            }
            Context context = enterpriseBizContactListView.getContext();
            tw4.e1.z(context, context.getString(R.string.c17), "", context.getString(R.string.c16), context.getString(R.string.f46319sg), new r0(s0Var, str, context), null);
        }
    }
}
