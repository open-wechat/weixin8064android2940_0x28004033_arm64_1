package fe2;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.view.ViewGroup;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.live.controller.base.LiveRoomControllerStore;
import com.tencent.mm.plugin.finder.live.widget.wl;
import java.util.ArrayList;
import java.util.Collections;
import qb2.nc;
import qb2.qd;

/* loaded from: classes3.dex */
public final class a5 extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l5 f228023d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f228024e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f228025f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ boolean f228026g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a5(l5 l5Var, kotlin.jvm.internal.h0 h0Var, int i16, boolean z16) {
        super(0);
        this.f228023d = l5Var;
        this.f228024e = h0Var;
        this.f228025f = i16;
        this.f228026g = z16;
    }

    @Override // di5.a
    public Object invoke() {
        Bitmap bitmap;
        xd2.m data;
        LiveRoomControllerStore liveRoomControllerStore;
        ni0.s liveCore;
        wl loadingTipWidget;
        ImageView imageView;
        Bitmap bitmapCreateBitmap;
        ka2.w wVar;
        ViewGroup viewGroup;
        ((rd5.t0) rd5.t0.f344539d).h(qd.f334839d, "Finder.LiveExceptionMonitor");
        td2.c cVar = this.f228023d.f389183c;
        zd2.h hVar = null;
        if (cVar == null || (loadingTipWidget = cVar.getLoadingTipWidget()) == null || (imageView = loadingTipWidget.f113535d) == null) {
            bitmap = null;
        } else {
            l5 l5Var = this.f228023d;
            if (!((zd2.x0) l5Var.c(zd2.x0.class)).S3() || (wVar = l5Var.F0) == null || (viewGroup = wVar.f3734d) == null) {
                bitmapCreateBitmap = null;
            } else {
                int width = viewGroup.getWidth();
                int height = viewGroup.getHeight();
                Bitmap.Config config = Bitmap.Config.ARGB_8888;
                ArrayList arrayList = new ArrayList();
                arrayList.add(config);
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Integer.valueOf(height));
                arrayList.add(Integer.valueOf(width));
                Object obj = new Object();
                Collections.reverse(arrayList);
                ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/fluent/ViewFluentPerformerKt", "getDrawBitmap", "(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
                ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/ui/fluent/ViewFluentPerformerKt", "getDrawBitmap", "(Landroid/view/View;Landroid/view/View;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
                kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(bitmapCreateBitmap);
                imageView.draw(canvas);
                viewGroup.draw(canvas);
            }
            bitmap = bitmapCreateBitmap;
        }
        td2.c cVar2 = this.f228023d.f389183c;
        if (cVar2 != null && (liveCore = cVar2.getLiveCore()) != null) {
            AppCompatActivity appCompatActivity = this.f228023d.f389182b;
            Boolean bool = (Boolean) this.f228024e.f292782d;
            boolean zBooleanValue = bool != null ? bool.booleanValue() : true;
            int i16 = this.f228025f;
            Bitmap bitmap2 = ((zd2.v0) this.f228023d.c(zd2.v0.class)).A4;
            boolean z16 = this.f228026g;
            zd2.w wVar2 = (zd2.w) this.f228023d.c(zd2.w.class);
            zd2.f fVar = (zd2.f) wVar2.f444284o.getValue();
            if (fVar == zd2.f.f443760g || fVar == zd2.f.f443761h) {
                com.tencent.mm.sdk.platformtools.m2.j("LiveAdVideoSlice", "getLivingVideoViewToMiniWindow state:" + fVar + " videoView:" + wVar2.f444285p, null);
                zd2.h hVar2 = wVar2.f444285p;
                if (hVar2 != null) {
                    hVar2.setOnVideoError(new zd2.m(wVar2));
                }
                zd2.h hVar3 = wVar2.f444285p;
                if (hVar3 != null) {
                    hVar3.setOnProgressChange(new zd2.n(wVar2));
                }
                zd2.h hVar4 = wVar2.f444285p;
                if (hVar4 != null) {
                    hVar4.setOnVideoComplete(new zd2.o(wVar2));
                }
                zd2.h hVar5 = wVar2.f444285p;
                if (hVar5 != null) {
                    hVar5.setOnProgressChange(null);
                }
                zd2.h hVar6 = wVar2.f444285p;
                if (hVar6 != null) {
                    hVar6.setOnFirstFrameRendered(null);
                }
                hVar = wVar2.f444285p;
            }
            liveCore.E(new uh0.a(appCompatActivity, zBooleanValue, false, i16, 0, bitmap2, z16, hVar, false, bitmap, false, 1296, null));
        }
        td2.c cVar3 = this.f228023d.f389183c;
        if (cVar3 != null && (data = cVar3.getData()) != null && (liveRoomControllerStore = data.f422692f) != null) {
            d72.y.f208552a.b(liveRoomControllerStore);
        }
        if (ah0.v.y(((zd2.v0) this.f228023d.c(zd2.v0.class)).W1, 524288)) {
            nc.f334681a.W();
        }
        nc.f334681a.P();
        ((zd2.a5) this.f228023d.c(zd2.a5.class)).B3();
        return oh5.f0.f319900a;
    }
}
