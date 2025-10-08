package tj2;

import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.plugin.finder.assist.j0;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import kotlinx.coroutines.y0;
import tw4.t4;

/* loaded from: classes3.dex */
public final class z implements t4 {

    /* renamed from: d */
    public final /* synthetic */ a0 f365057d;

    public z(a0 a0Var) {
        this.f365057d = a0Var;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        int i18;
        int itemId = menuItem.getItemId();
        a0 a0Var = this.f365057d;
        if (itemId == 4387) {
            MMActivity mMActivity = a0Var.f364968d;
            if (gp.b.v(mMActivity) || gp.b.e(mMActivity)) {
                return;
            }
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            boolean zA = pp4.u.a(mMActivity, "android.permission.CAMERA", 18, "", "");
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            m2.j("PostMediaWidget", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), mMActivity);
            if (zA) {
                kotlinx.coroutines.l.d(y0.b(), null, null, new p(a0Var, null), 3, null);
                return;
            }
            return;
        }
        if (itemId != 4388) {
            return;
        }
        ArrayList arrayList = a0Var.f364979r;
        int size = arrayList != null ? arrayList.size() : 0;
        ArrayList arrayList2 = a0Var.f364974m;
        int size2 = arrayList2 != null ? arrayList2.size() : 0;
        if (size2 < 9 || size < 9) {
            Intent intent = new Intent();
            intent.putExtra("album_from_finder_add_media", true);
            if (size2 != 0 || size >= 9) {
                return;
            }
            if (size == 0) {
                i18 = 3;
                i17 = 9;
            } else {
                i17 = 9 - size;
                i18 = 1;
            }
            ((j0) n0.c(j0.class)).we(a0Var.f364968d, intent, i18, i17, 4388);
        }
    }
}
