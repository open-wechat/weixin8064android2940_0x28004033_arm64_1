package kj3;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Rect;
import android.graphics.Typeface;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.PhotoEditText;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import java.util.Collections;
import wq4.ne0;

/* loaded from: classes10.dex */
public final class b0 extends c {
    public final String C;
    public a0 D;
    public String E;

    public b0(Context context) {
        super(context);
        this.C = "MicroMsg.TextItemView";
        setTextSize(getResources().getDimension(R.dimen.v2));
        this.E = "";
    }

    public final Bitmap c(a0 item) {
        Bitmap bitmapCreateBitmap;
        kotlin.jvm.internal.o.g(item, "item");
        setSourceDataType(e.f290623e);
        Context context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        PhotoEditText photoEditText = new PhotoEditText(context);
        int iB = is4.a.b(getContext(), 16);
        int iB2 = is4.a.b(getContext(), 8);
        photoEditText.setPadding(iB, iB2, iB, iB2);
        photoEditText.setTextColor(item.f290592h);
        photoEditText.setTextBackground(item.f290593i);
        photoEditText.setTextSize(0, getTextSize());
        photoEditText.setText(String.valueOf(item.f290591g));
        photoEditText.setSingleLine(false);
        if (!(item.f290595k.length() > 0)) {
            photoEditText.setTypeface(photoEditText.getTypeface(), 1);
        } else if (w6.k(item.f290595k)) {
            photoEditText.setTypeface(Typeface.createFromFile(item.f290595k));
        } else {
            photoEditText.setTypeface(Typeface.DEFAULT);
        }
        if (item.f290593i == 0 && item.f290592h != -16777216) {
            ah0.v.c(photoEditText);
        }
        Rect rect = xh3.n.f423882c;
        int iWidth = rect.width();
        if (iWidth > 0) {
            photoEditText.setMaxWidth(iWidth);
        }
        photoEditText.measure(0, 0);
        int iWidth2 = (photoEditText.getMeasuredWidth() <= 0 || photoEditText.getMeasuredWidth() > rect.width()) ? rect.width() : photoEditText.getMeasuredWidth();
        int iHeight = (photoEditText.getMeasuredHeight() <= 0 || photoEditText.getMeasuredHeight() > rect.height()) ? rect.height() : photoEditText.getMeasuredHeight();
        if (iWidth2 <= 0 || iHeight <= 0) {
            m2.s(this.C, "create bitmap size error: " + iWidth2 + ", " + iHeight, null);
            Bitmap.Config config = Bitmap.Config.ARGB_8888;
            ArrayList arrayList = new ArrayList();
            arrayList.add(config);
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            arrayList.add(1);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/item/TextItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList.get(0)).intValue(), ((Integer) arrayList.get(1)).intValue(), (Bitmap.Config) arrayList.get(2));
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/item/TextItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        } else {
            Bitmap.Config config2 = Bitmap.Config.ARGB_8888;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(config2);
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(Integer.valueOf(iHeight));
            arrayList2.add(Integer.valueOf(iWidth2));
            Object obj2 = new Object();
            Collections.reverse(arrayList2);
            ie0.a.d(obj2, arrayList2.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/item/TextItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
            bitmapCreateBitmap = Bitmap.createBitmap(((Integer) arrayList2.get(0)).intValue(), ((Integer) arrayList2.get(1)).intValue(), (Bitmap.Config) arrayList2.get(2));
            ie0.a.e(obj2, bitmapCreateBitmap, "com/tencent/mm/plugin/recordvideo/ui/editor/item/TextItemView", "createBitmap", "(Lcom/tencent/mm/plugin/recordvideo/ui/editor/item/TextItem;)Landroid/graphics/Bitmap;", "android/graphics/Bitmap_EXEC_", "createBitmap", "(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;");
        }
        kotlin.jvm.internal.o.d(bitmapCreateBitmap);
        Canvas canvas = new Canvas(bitmapCreateBitmap);
        photoEditText.draw(canvas);
        canvas.save();
        canvas.translate(iB, iB2);
        photoEditText.getLayout().draw(canvas);
        canvas.restore();
        return bitmapCreateBitmap;
    }

    public final lj3.c d(a0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        lj3.c cVar = new lj3.c(c(item), item.f290590f);
        ne0 ne0Var = new ne0();
        mj3.d dVar = item.f290587c;
        ne0Var.f405607d = dVar.c();
        ne0Var.f405608e = dVar.b();
        cVar.f298359c = ne0Var;
        return cVar;
    }

    public final void e(float f16, float f17) {
        if (f16 == 0.0f) {
            return;
        }
        if (f17 == 0.0f) {
            return;
        }
        getTouchTracker().f270595g.setScale(f16, f17);
    }

    @Override // kj3.c, kj3.n
    public a f() {
        a aVarF = super.f();
        a0 a0Var = this.D;
        if (a0Var != null) {
            if (aVarF != null) {
                mj3.d range = a0Var.f290587c;
                kotlin.jvm.internal.o.g(range, "range");
                aVarF.f290587c.d(range.c(), range.b());
            }
            if (aVarF != null) {
                aVarF.f290588d = a0Var.f290588d;
            }
            if (aVarF instanceof a0) {
                a0 a0Var2 = (a0) aVarF;
                String str = this.E;
                a0Var2.getClass();
                kotlin.jvm.internal.o.g(str, "<set-?>");
                a0Var2.f290595k = str;
            }
        }
        return aVarF;
    }

    @Override // kj3.c, jk3.s
    public a getEditorData() {
        return this.D;
    }

    public final String getFont() {
        return this.E;
    }

    @Override // kj3.c, jk3.s
    public jk3.j getType() {
        return jk3.j.f280647d;
    }

    public final void k(a0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        setText(item);
        setViewMatrix(item.f290590f);
        getTouchTracker().f270595g.set(item.f290590f);
        setSourceDataType(e.f290623e);
    }

    public final void setFont(String str) {
        kotlin.jvm.internal.o.g(str, "<set-?>");
        this.E = str;
    }

    public final void setText(a0 item) {
        kotlin.jvm.internal.o.g(item, "item");
        this.D = item;
        Bitmap bitmapC = c(item);
        setText(item.f290591g);
        setSourceDataType(e.f290623e);
        setColor(item.f290592h);
        setTextBg(item.f290593i);
        this.E = item.f290595k;
        if (getBitmap() == null) {
            getTouchTracker().f270595g.postTranslate((-getWidth()) / 2.0f, -((((getDisplayRect().top + getDisplayRect().bottom) / 2) - ((getValidRect().top + getValidRect().bottom) / 2.0f)) + (getHeight() / 2.0f)));
        }
        if (getBitmap() != null) {
            getTouchTracker().f270595g.preTranslate(r7.getWidth() / 2.0f, r7.getHeight() / 2.0f);
        }
        setBitmap(bitmapC);
        postInvalidate();
    }
}
