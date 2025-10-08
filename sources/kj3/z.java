package kj3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;
import wk5.n0;
import wq4.r95;

/* loaded from: classes10.dex */
public final class z extends c {
    public final String C;
    public final int D;
    public final int E;
    public final int F;
    public final Matrix G;
    public s H;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z(Context context) {
        super(context);
        kotlin.jvm.internal.o.g(context, "context");
        this.C = "MicroMsg.PositionItemView";
        this.D = -1;
        this.E = -1;
        this.F = lk.a(context, 32);
        this.G = new Matrix();
    }

    public final Bitmap c(s sVar) {
        this.H = sVar;
        RelativeLayout relativeLayout = new RelativeLayout(getContext());
        View viewInflate = LayoutInflater.from(getContext()).inflate(R.layout.cwe, (ViewGroup) relativeLayout, true);
        TextView textView = (TextView) viewInflate.findViewById(R.id.bws);
        TextView textView2 = (TextView) viewInflate.findViewById(R.id.kys);
        ImageView imageView = (ImageView) viewInflate.findViewById(R.id.npg);
        ImageView imageView2 = (ImageView) viewInflate.findViewById(R.id.nph);
        kotlin.jvm.internal.o.d(textView);
        ah0.v.c(textView);
        kotlin.jvm.internal.o.d(textView2);
        ah0.v.c(textView2);
        textView.setText(sVar.f290653g);
        String str = sVar.f290654h;
        textView2.setText(str);
        imageView.setImageDrawable(gk.e(getContext(), R.raw.icons_filled_location, -1));
        if (TextUtils.isEmpty(n0.q0(str).toString())) {
            textView.setTextSize(0, lk.a(getContext(), 20));
            imageView2.setVisibility(8);
            textView2.setVisibility(8);
        }
        if (TextUtils.isEmpty(n0.q0(sVar.f290653g).toString())) {
            textView2.setTextSize(0, lk.a(getContext(), 20));
            textView.setVisibility(8);
            imageView2.setVisibility(8);
        }
        Rect rect = xh3.n.f423882c;
        int i16 = rect.left;
        int i17 = this.F;
        textView2.setMaxWidth(i17 >= i16 ? rect.width() - ((i17 - rect.left) * 2) : rect.width());
        viewInflate.measure(0, 0);
        viewInflate.layout(0, 0, viewInflate.getMeasuredWidth(), viewInflate.getMeasuredHeight());
        m2.j(this.C, sVar + " parent.measuredWidth:" + viewInflate.getMeasuredWidth() + " , parent.measuredHeight:" + viewInflate.getMeasuredHeight(), null);
        int iWidth = (viewInflate.getMeasuredWidth() <= 0 || viewInflate.getMeasuredWidth() > rect.width()) ? rect.width() : viewInflate.getMeasuredWidth();
        int iHeight = (viewInflate.getMeasuredHeight() <= 0 || viewInflate.getMeasuredHeight() > rect.height()) ? rect.height() : viewInflate.getMeasuredHeight();
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/item/PositionItemView", "createPositionBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/LocationItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/item/PositionItemView", "createPositionBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/LocationItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        relativeLayout.draw(new Canvas(bitmapCreateBitmap));
        setColor(this.D);
        setTextBg(this.E);
        setSourceDataType(e.f290625g);
        setLocation(sVar);
        setBitmap(bitmapCreateBitmap);
        return bitmapCreateBitmap;
    }

    public final void d(s item) {
        kotlin.jvm.internal.o.g(item, "item");
        c(item);
        setViewMatrix(item.f290590f);
        getTouchTracker().f270595g.set(item.f290590f);
        setSourceDataType(e.f290625g);
    }

    @Override // kj3.c, jk3.s
    public a getEditorData() {
        return this.H;
    }

    @Override // kj3.c, jk3.s
    public jk3.j getType() {
        return jk3.j.f280649f;
    }

    @Override // kj3.c, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Matrix matrix = this.G;
        matrix.set(getTouchTracker().f270595g);
        boolean zOnTouchEvent = super.onTouchEvent(event);
        getTouchTracker().f270595g.set(matrix);
        return zOnTouchEvent;
    }

    public final void setLocation(r95 location) {
        kotlin.jvm.internal.o.g(location, "location");
        String City = location.f408897f;
        kotlin.jvm.internal.o.f(City, "City");
        String poiName = location.f408898g;
        kotlin.jvm.internal.o.f(poiName, "poiName");
        c(new s(City, poiName, location.f408895d, location.f408896e, new Matrix()));
        if (getBitmap() != null) {
            float fHeight = ((getValidRect().height() - lk.a(getContext(), 128)) - nk.c(getContext())) - r8.getHeight();
            xh3.n nVar = xh3.n.f423880a;
            int i16 = xh3.n.f423882c.left;
            int i17 = this.F;
            getTouchTracker().f270595g.setTranslate(i17 >= i16 ? i17 : i16, fHeight);
        }
    }

    @Override // kj3.c, jk3.s
    public void setValidArea(Rect validRect) {
        kotlin.jvm.internal.o.g(validRect, "validRect");
        getValidRect().set(validRect);
    }
}
