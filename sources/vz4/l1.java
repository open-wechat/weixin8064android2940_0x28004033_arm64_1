package vz4;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.PorterDuff;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.storage.i8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class l1 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ i8 f387698d;

    /* renamed from: e */
    public final /* synthetic */ nx4.c f387699e;

    /* renamed from: f */
    public final /* synthetic */ bn4.b f387700f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(i8 i8Var, nx4.c cVar, bn4.b bVar) {
        super(1);
        this.f387698d = i8Var;
        this.f387699e = cVar;
        this.f387700f = bVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws Resources.NotFoundException {
        Bitmap bitmapE0;
        ImageView it = (ImageView) obj;
        kotlin.jvm.internal.o.g(it, "it");
        i8 i8Var = this.f387698d;
        boolean zB = com.tencent.mm.ui.chatting.viewitems.x1.b(i8Var, i8Var.I0());
        nx4.c cVar = this.f387699e;
        if (zB) {
            bitmapE0 = null;
        } else {
            ((c30.i) ((d30.c0) bv4.n0.c(d30.c0.class))).getClass();
            bitmapE0 = com.tencent.mm.modelimage.c2.ya().e0(i8Var, i8Var.I0(), is4.a.g(cVar.g()), false);
        }
        if (bitmapE0 == null || bitmapE0.isRecycled()) {
            wu0.f fVar = new wu0.f();
            int i16 = it.getLayoutParams().width;
            int i17 = it.getLayoutParams().height;
            int color = cVar.g().getColor(R.color.FG_4);
            int color2 = cVar.g().getColor(R.color.BW_0_Alpha_0_0_4);
            boolean z16 = com.tencent.mm.sdk.platformtools.x.f182570a;
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(i17));
            arrayList.add(Integer.valueOf(i16));
            Object obj2 = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj2, arrayList.toArray(), "com/tencent/mm/sdk/platformtools/BitmapUtil", "createIconBitmapWithBg", "(IIIIIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/sdk/platformtools/BitmapUtil", "createIconBitmapWithBg", "(IIIIIF)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            Canvas canvas = new Canvas(bitmapCreateBitmap);
            Drawable drawable = com.tencent.mm.sdk.platformtools.a3.f181960a.getResources().getDrawable(R.raw.picture_filled);
            int i18 = (int) (i16 * 0.625f);
            int i19 = (int) (i17 * 0.625f);
            int i26 = (i16 - i18) / 2;
            int i27 = (i17 - i19) / 2;
            drawable.setBounds(i26, i27, i18 + i26, i19 + i27);
            drawable.draw(canvas);
            canvas.drawColor(color, PorterDuff.Mode.SRC_IN);
            canvas.drawColor(color2, PorterDuff.Mode.DST_OVER);
            fVar.f417295p = new BitmapDrawable(bitmapCreateBitmap);
            fVar.f417303x = com.tencent.mm.ui.chatting.viewitems.i1.j();
            fVar.f417282c = true;
            fVar.f417286g = au.a.a();
            fVar.f417305z = new xp4.m0(0);
            fVar.A = new xp4.v(0);
            int iB = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
            int iB2 = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 50);
            fVar.f417289j = iB;
            fVar.f417290k = iB2;
            fVar.f417280a = true;
            fVar.f417299t = true;
            fVar.f417300u = is4.a.b(com.tencent.mm.sdk.platformtools.a3.f181960a, 1);
            vu0.a aVarB = vu0.a.b();
            bn4.b bVar = this.f387700f;
            String string = bVar.getString(bVar.f17155e + 14);
            if (wk5.n0.K(string)) {
                bn4.a aVar = (bn4.a) bVar.getCustom(bVar.f17155e + 8);
                string = aVar != null ? aVar.A() : null;
            }
            aVarB.h(string, it, fVar.a());
        } else {
            it.setImageBitmap(bitmapE0);
        }
        return oh5.f0.f319900a;
    }
}
