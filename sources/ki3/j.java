package ki3;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import org.json.JSONException;
import wq4.r95;

/* loaded from: classes4.dex */
public final class j implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ViewGroup f290096d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f290097e;

    /* renamed from: f, reason: collision with root package name */
    public final RelativeLayout f290098f;

    /* renamed from: g, reason: collision with root package name */
    public final ImageView f290099g;

    /* renamed from: h, reason: collision with root package name */
    public r95 f290100h;

    public j(ViewGroup parent, ui3.z status) {
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f290096d = parent;
        this.f290097e = status;
        View viewFindViewById = parent.findViewById(R.id.d7l);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.f290098f = relativeLayout;
        View viewFindViewById2 = parent.findViewById(R.id.d7j);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        View viewFindViewById3 = parent.findViewById(R.id.d7k);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById3;
        this.f290099g = imageView;
        this.f290100h = new r95();
        ((ImageView) viewFindViewById2).setImageDrawable(gk.e(parent.getContext(), R.raw.icons_filled_location, -1));
        imageView.setImageDrawable(parent.getContext().getResources().getDrawable(R.raw.popvideo_post_selected));
        relativeLayout.setOnClickListener(this);
        nk.b(parent.getContext());
    }

    public final void a() {
        Intent intent = new Intent();
        intent.putExtra("get_poi_classify_id", this.f290100h.f408900i);
        intent.putExtra("get_poi_from_scene", "story");
        intent.putExtra("get_city", this.f290100h.f408897f);
        intent.putExtra("poi_show_none", true);
        intent.putExtra("select_radio_icon_color", "#0E9CE6");
        oq4.l.n(this.f290096d.getContext(), "nearlife", "com.tencent.mm.plugin.nearlife.ui.CheckInLifeUI", intent, 2);
        com.tencent.mm.plugin.report.service.c1.e(22, 10);
    }

    @Override // ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        if (2 == i16 && i17 == -1 && intent != null) {
            r95 r95Var = this.f290100h;
            String stringExtra = intent.getStringExtra("get_poi_name");
            boolean z16 = x8.f182599a;
            if (stringExtra == null) {
                stringExtra = "";
            }
            r95Var.f408898g = stringExtra;
            r95 r95Var2 = this.f290100h;
            String stringExtra2 = intent.getStringExtra("get_city");
            r95Var2.f408897f = stringExtra2 != null ? stringExtra2 : "";
            this.f290100h.f408896e = intent.getFloatExtra("get_lat", -1000.0f);
            this.f290100h.f408895d = intent.getFloatExtra("get_lng", -1000.0f);
            this.f290100h.f408900i = intent.getStringExtra("get_poi_classify_id");
            boolean z17 = (x8.K0(this.f290100h.f408898g) && x8.K0(this.f290100h.f408897f)) ? false : true;
            ImageView imageView = this.f290099g;
            if (z17) {
                imageView.setVisibility(0);
            } else {
                imageView.setVisibility(8);
            }
            Bundle bundle = new Bundle();
            bundle.putByteArray("PARAM_EDIT_POI_INFO", this.f290100h.toByteArray());
            this.f290097e.l(ui3.y.N, bundle);
        }
    }

    @Override // ki3.r2
    public boolean onBackPress() {
        return false;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/EditAddPoiPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        if (!i9.SessionLocation.k(view != null ? view.getContext() : null, null)) {
            ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditAddPoiPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        a();
        yi3.h.f437076a.d(10);
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/EditAddPoiPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void reset() {
        this.f290100h = new r95();
        this.f290099g.setVisibility(8);
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        this.f290098f.setVisibility(i16);
    }
}
