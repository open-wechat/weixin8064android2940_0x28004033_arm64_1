package tb4;

import android.graphics.RectF;
import android.view.View;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import com.tencent.mm.vfs.w6;
import java.util.HashMap;
import org.json.JSONArray;

/* loaded from: classes12.dex */
public final class q4 extends ki3.a {

    /* renamed from: f, reason: collision with root package name */
    public final RectF f363289f;

    /* renamed from: g, reason: collision with root package name */
    public final RectF f363290g;

    /* renamed from: h, reason: collision with root package name */
    public final RelativeLayout f363291h;

    /* renamed from: i, reason: collision with root package name */
    public final int f363292i;

    /* renamed from: m, reason: collision with root package name */
    public final int f363293m;

    /* renamed from: n, reason: collision with root package name */
    public final int f363294n;

    /* renamed from: o, reason: collision with root package name */
    public final vb4.a f363295o;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q4(ViewGroup parent, ui3.z status) {
        HashMap mapC;
        super(status, null);
        kotlin.jvm.internal.o.g(parent, "parent");
        kotlin.jvm.internal.o.g(status, "status");
        this.f363289f = new RectF();
        this.f363290g = new RectF();
        View viewFindViewById = parent.findViewById(R.id.f42708l41);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        RelativeLayout relativeLayout = (RelativeLayout) viewFindViewById;
        this.f363291h = relativeLayout;
        this.f363292i = parent.getContext().getResources().getDimensionPixelSize(R.dimen.f36528d9);
        this.f363293m = parent.getContext().getResources().getDimensionPixelSize(R.dimen.f36490c9);
        this.f363294n = parent.getContext().getResources().getDimensionPixelSize(R.dimen.by);
        this.f363295o = new vb4.a();
        ad.b(parent.getContext()).inflate(R.layout.a5w, (ViewGroup) relativeLayout, true);
        View viewFindViewById2 = relativeLayout.findViewById(R.id.aft);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        WeImageView weImageView = (WeImageView) viewFindViewById2;
        View viewFindViewById3 = relativeLayout.findViewById(R.id.imc);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        View viewFindViewById4 = relativeLayout.findViewById(R.id.imj);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        weImageView.setIconColor(-1);
        weImageView.setVisibility(8);
        relativeLayout.setVisibility(8);
        vb4.b bVar = vb4.b.f380871a;
        if (r4.H("FINDER_CONFIG_USER_KEY").getInt("USERINFO_FINDER_SHOW_IMAGE_ENHANCEMENT_SETTING_INT_SYNC", 0) == 1) {
            try {
                mapC = bVar.c(new JSONArray(w6.N(vb4.b.f380872b)));
            } catch (Exception unused) {
                mapC = vb4.b.f380873c;
            }
            if (mapC != null) {
                HashMap map = vb4.b.f380874d;
                map.clear();
                map.putAll(mapC);
                vb4.b.f380871a.d();
            }
        }
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
    }

    public final void z(RectF rect) {
        kotlin.jvm.internal.o.g(rect, "rect");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.VideoPreviewDecorationPlugin", "setVisibleRect:" + rect + ", animator:0, isRunning:" + ((Object) null), null);
        RectF rectF = this.f363289f;
        if (kotlin.jvm.internal.o.b(rectF, rect)) {
            this.f363290g.set(rect);
            return;
        }
        rectF.set(rect);
        RelativeLayout relativeLayout = this.f363291h;
        ViewGroup.LayoutParams layoutParams = relativeLayout.getLayoutParams();
        kotlin.jvm.internal.o.e(layoutParams, "null cannot be cast to non-null type android.view.ViewGroup.MarginLayoutParams");
        ViewGroup.MarginLayoutParams marginLayoutParams = (ViewGroup.MarginLayoutParams) layoutParams;
        float fHeight = ((int) rectF.top) + rectF.height();
        int i16 = this.f363292i;
        int i17 = this.f363293m;
        marginLayoutParams.topMargin = (int) ((fHeight - i16) - i17);
        marginLayoutParams.leftMargin = (int) (((rectF.width() + rectF.left) - i16) - i17);
        relativeLayout.setLayoutParams(marginLayoutParams);
    }
}
