package kj3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Rect;
import android.view.MotionEvent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.PhotoEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes10.dex */
public final class c0 extends c {
    public final String C;
    public final int D;
    public final Matrix E;
    public a0 F;

    public c0(Context context) {
        super(context);
        this.C = "MicroMsg.TipItemView";
        this.D = lk.a(context, 32);
        this.E = new Matrix();
        setTextSize(getResources().getDimension(R.dimen.v6));
    }

    public final Bitmap c(a0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        setSourceDataType(e.f290626h);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        PhotoEditText photoEditText = new PhotoEditText(context);
        photoEditText.setPadding(getPaddingLeft(), getPaddingTop(), getPaddingLeft(), getPaddingTop());
        photoEditText.setTextColor(item.f290592h);
        photoEditText.setTextBackground(item.f290593i);
        photoEditText.setTextSize(0, getTextSize());
        photoEditText.setText(item.f290591g);
        photoEditText.setSingleLine(false);
        photoEditText.setTypeface(photoEditText.getTypeface(), 1);
        if (item.f290593i == 0 && item.f290592h != -16777216) {
            ah0.v.c(photoEditText);
        }
        Rect rect = xh3.n.f423882c;
        int i16 = rect.left;
        int i17 = this.D;
        photoEditText.setMaxWidth(i17 >= i16 ? rect.width() - ((i17 - rect.left) * 2) : rect.width());
        photoEditText.measure(0, 0);
        int iWidth = (photoEditText.getMeasuredWidth() <= 0 || photoEditText.getMeasuredWidth() > rect.width()) ? rect.width() : photoEditText.getMeasuredWidth();
        int iHeight = (photoEditText.getMeasuredHeight() <= 0 || photoEditText.getMeasuredHeight() > rect.height()) ? rect.height() : photoEditText.getMeasuredHeight();
        m2.j(this.C, "measuredWidth:" + photoEditText.getMeasuredWidth() + " , measuredHeight:" + photoEditText.getMeasuredHeight(), null);
        Bitmap.Config config = Bitmap.Config.ARGB_8888;
        ArrayList arrayList = new ArrayList();
        arrayList.add(config);
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(iHeight));
        arrayList.add(Integer.valueOf(iWidth));
        Object obj = new Object();
        Collections.reverse(arrayList);
        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/item/TipItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        Bitmap bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
        ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/item/TipItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        kotlin.jvm.internal.o.f(bitmapCreateBitmap, "createBitmap(...)");
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        photoEditText.draw(canvas);
        canvas.save();
        canvas.translate(getPaddingLeft(), getPaddingTop());
        photoEditText.getLayout().draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    @Override // kj3.c, kj3.n
    public a f() {
        a aVarF = super.f();
        if (aVarF != null) {
            aVarF.f290585a = e.f290626h;
        }
        return aVarF;
    }

    @Override // kj3.c, jk3.s
    public a getEditorData() {
        Matrix matrix;
        a0 a0Var = this.F;
        if (a0Var != null && (matrix = a0Var.f290590f) != null) {
            matrix.set(getTouchTracker().f270595g);
        }
        a0 a0Var2 = this.F;
        if (a0Var2 != null) {
            a0Var2.f290585a = e.f290626h;
        }
        return this.F;
    }

    @Override // kj3.c, jk3.s
    public jk3.j getType() {
        return jk3.j.f280648e;
    }

    @Override // kj3.c, android.view.View
    public boolean onTouchEvent(MotionEvent event) {
        kotlin.jvm.internal.o.g(event, "event");
        Matrix matrix = this.E;
        matrix.set(getTouchTracker().f270595g);
        boolean zOnTouchEvent = super.onTouchEvent(event);
        getTouchTracker().f270595g.set(matrix);
        return zOnTouchEvent;
    }

    public final void setText(a0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.F = item;
        setText(item.f290591g);
        Bitmap bitmapC = c(item);
        setSourceDataType(e.f290626h);
        setColor(item.f290592h);
        setTextBg(item.f290593i);
        int iA = item.f290594j;
        if (iA != 0) {
            iA += lk.a(getContext(), 24);
        }
        setMarginBottom(iA);
        setBitmap(bitmapC);
        if (getBitmap() != null) {
            float fHeight = (((getValidRect().height() - lk.a(getContext(), 128)) - nk.c(getContext())) - getMarginBottom()) - r4.getHeight();
            xh3.n nVar = xh3.n.f423880a;
            int i16 = xh3.n.f423882c.left;
            int i17 = this.D;
            getTouchTracker().f270595g.setTranslate(i17 >= i16 ? i17 : i16, fHeight);
        }
        postInvalidate();
    }
}
