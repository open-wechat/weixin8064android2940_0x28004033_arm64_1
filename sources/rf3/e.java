package rf3;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.kinda.framework.widget.tools.ResourcesUtils;
import com.tencent.mm.R;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMFragmentActivity;
import pp4.u;
import tw4.t4;

/* loaded from: classes.dex */
public final class e implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ f f344935d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Activity f344936e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f344937f;

    public e(f fVar, Activity activity, int i16) {
        this.f344935d = fVar;
        this.f344936e = activity;
        this.f344937f = i16;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int itemId = menuItem.getItemId();
        Activity activity = this.f344936e;
        f fVar = this.f344935d;
        if (itemId == 1) {
            fVar.getClass();
            ((g70.f) ((h70.j) n0.c(h70.j.class))).getClass();
            boolean zA = u.a(activity, "android.permission.CAMERA", 16, "", "");
            Boolean boolValueOf = Boolean.valueOf(zA);
            boolean z16 = x8.f182599a;
            m2.j("MicroMsg.DescImageAddItemConvert", "summerper checkPermission checkCamera[%b], stack[%s], activity[%s]", boolValueOf, new c4(), activity);
            if (zA) {
                j70.o oVar = (j70.o) n0.c(j70.o.class);
                String strL = vj0.b.L();
                String str = "microMsg." + System.currentTimeMillis() + ResourcesUtils.JPG;
                ((i70.e) oVar).getClass();
                if (g7.k(activity, strL, str, 100)) {
                    return;
                }
                co.a.makeText(activity, activity.getString(R.string.igw), 1).show();
                return;
            }
            return;
        }
        int i17 = this.f344937f;
        if (itemId == 2) {
            fVar.getClass();
            int i18 = 9 - i17;
            if (i18 > 0) {
                Intent intent = new Intent();
                intent.putExtra("max_select_count", i18);
                intent.putExtra("show_header_view", false);
                intent.putExtra("query_source_type", 19);
                intent.putExtra("send_btn_string", activity.getResources().getString(R.string.f46412v5));
                intent.addFlags(67108864);
                intent.putExtra("gallery_report_tag", 19);
                oq4.l.n(activity, "gallery", ".ui.GalleryEntryUI", intent, 200);
                return;
            }
            return;
        }
        if (itemId != 3) {
            return;
        }
        if (fVar.f344939f == null) {
            m2.e("MicroMsg.DescImageAddItemConvert", "targetUserName shouldn't be null", null);
            return;
        }
        int i19 = 9 - i17;
        if (i19 > 0) {
            if (!(activity instanceof MMFragmentActivity)) {
                m2.e("MicroMsg.DescImageAddItemConvert", "selectChatImage: context is not MMFragmentActivity", null);
                return;
            }
            ((do1.d) ((ln.k) n0.c(ln.k.class))).aa((MMFragmentActivity) activity, fVar.f344939f, "image", i19, "", fVar.f344940g, c.f344933a);
        }
    }
}
