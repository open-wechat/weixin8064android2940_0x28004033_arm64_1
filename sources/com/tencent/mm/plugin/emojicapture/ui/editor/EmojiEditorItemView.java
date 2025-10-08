package com.tencent.mm.plugin.emojicapture.ui.editor;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.Matrix;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.Rect;
import android.graphics.RectF;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewParent;
import av1.i;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.plugin.gif.k;
import com.tencent.mm.plugin.gif.u;
import kj3.a;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import lj3.c;
import vu1.e;
import vu1.f;

@Metadata(d1 = {"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\u0018\u00002\u00020\u00012\u00020\u0002B!\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u00a2\u0006\u0004\b\u0014\u0010\u0015B\u001b\b\u0016\u0012\u0006\u0010\u000f\u001a\u00020\u000e\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\u0004\b\u0014\u0010\u0016J\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0016J\n\u0010\b\u001a\u0004\u0018\u00010\u0007H\u0016J\u0012\u0010\u000b\u001a\u00020\u00052\b\u0010\n\u001a\u0004\u0018\u00010\tH\u0016J\u0006\u0010\r\u001a\u00020\f\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/editor/EmojiEditorItemView;", "Lcom/tencent/mm/emoji/view/EmojiStatusView;", "Lvu1/f;", "", "editing", "Loh5/f0;", "setEditing", "Lcom/tencent/mm/plugin/emojicapture/ui/editor/EditorItemContainer;", "getItemContainer", "Landroid/graphics/drawable/Drawable;", "drawable", "setImageDrawable", "Landroid/graphics/Matrix;", "getTouchMatrix", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class EmojiEditorItemView extends EmojiStatusView implements f {

    /* renamed from: r */
    public final e f93198r;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EmojiEditorItemView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f93198r = new i(this);
    }

    @Override // fv1.c0
    public void b(RectF bounds, float f16) {
        o.g(bounds, "bounds");
        i iVar = (i) this.f93198r;
        iVar.getClass();
        iVar.f9557c.set(bounds);
        iVar.f9558d.addRoundRect(new RectF(bounds.left, bounds.top, bounds.right, bounds.bottom), f16, f16, Path.Direction.CW);
        iVar.a();
    }

    @Override // kj3.n
    public a f() {
        return null;
    }

    @Override // vu1.f
    public EditorItemContainer getItemContainer() {
        if (!(getParent().getParent() instanceof EditorItemContainer)) {
            return null;
        }
        ViewParent parent = getParent().getParent();
        o.e(parent, "null cannot be cast to non-null type com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer");
        return (EditorItemContainer) parent;
    }

    public final Matrix getTouchMatrix() {
        return ((i) this.f93198r).f9556b.f270595g;
    }

    @Override // fv1.c0
    public boolean l() {
        return false;
    }

    @Override // kj3.n
    public lj3.a o(Matrix matrix) {
        float fE;
        if (getEmojiInfo() == null) {
            return null;
        }
        boolean z16 = getDrawable() instanceof BitmapDrawable;
        e eVar = this.f93198r;
        if (z16) {
            Drawable drawable = getDrawable();
            o.e(drawable, "null cannot be cast to non-null type android.graphics.drawable.BitmapDrawable");
            Bitmap bitmap = ((BitmapDrawable) drawable).getBitmap();
            Matrix matrix2 = new Matrix();
            matrix2.set(((i) eVar).f9556b.f270595g);
            if (matrix != null) {
                matrix2.postConcat(matrix);
            }
            return new c(bitmap, matrix2);
        }
        if (getDrawable() instanceof k) {
            Drawable drawable2 = getDrawable();
            o.e(drawable2, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMGIFDrawable");
            fE = ((k) drawable2).e();
        } else if (getDrawable() instanceof u) {
            Drawable drawable3 = getDrawable();
            o.e(drawable3, "null cannot be cast to non-null type com.tencent.mm.plugin.gif.MMWXGFDrawable");
            fE = ((u) drawable3).e();
        } else {
            fE = 1.0f;
        }
        Matrix matrix3 = new Matrix();
        matrix3.setScale(fE, fE);
        matrix3.postConcat(((i) eVar).f9556b.f270595g);
        if (matrix != null) {
            matrix3.postConcat(matrix);
        }
        IEmojiInfo emojiInfo = getEmojiInfo();
        o.d(emojiInfo);
        return new lj3.e(emojiInfo, matrix3);
    }

    @Override // android.widget.ImageView, android.view.View
    public void onDraw(Canvas canvas) {
        o.g(canvas, "canvas");
        canvas.save();
        e eVar = this.f93198r;
        i iVar = (i) eVar;
        iVar.getClass();
        if (iVar.f9562h) {
            canvas.clipPath(iVar.f9558d);
        }
        canvas.setMatrix(iVar.f9556b.f270595g);
        if (iVar.f9561g) {
            float f16 = iVar.f9559e.left;
            float f17 = iVar.f9563i;
            float f18 = iVar.f9567m / f17;
            float f19 = f16 - f18;
            float f26 = r1.top - f18;
            float f27 = r1.right + f18;
            float f28 = r1.bottom + f18;
            float f29 = (iVar.f9568n / 2) / f17;
            Paint paint = iVar.f9560f;
            paint.setStrokeWidth(iVar.f9566l / f17);
            float f36 = f19 - f29;
            float f37 = f26 - f29;
            float f38 = f19 + f29;
            float f39 = f26 + f29;
            canvas.drawRect(f36, f37, f38, f39, paint);
            float f46 = f27 - f29;
            float f47 = f27 + f29;
            canvas.drawRect(f46, f37, f47, f39, paint);
            float f48 = f28 - f29;
            float f49 = f29 + f28;
            canvas.drawRect(f46, f48, f47, f49, paint);
            canvas.drawRect(f36, f48, f38, f49, paint);
            canvas.drawLines(new float[]{f19, f26, f27, f26, f27, f26, f27, f28, f27, f28, f19, f28, f19, f28, f19, f26}, paint);
        }
        Drawable drawable = getDrawable();
        if (drawable != null) {
            drawable.draw(canvas);
        }
        canvas.restore();
        ((i) eVar).getClass();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0039  */
    @Override // android.view.View
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public boolean onTouchEvent(android.view.MotionEvent r14) {
        /*
            r13 = this;
            java.lang.String r0 = "event"
            kotlin.jvm.internal.o.g(r14, r0)
            vu1.e r0 = r13.f93198r
            av1.i r0 = (av1.i) r0
            r0.getClass()
            vu1.f r1 = r0.f9555a
            com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer r2 = r1.getItemContainer()
            ik3.e r3 = r0.f9556b
            boolean r4 = r3.a(r14)
            r5 = 0
            if (r4 == 0) goto Lc3
            if (r2 == 0) goto L20
            r2.a(r1, r14)
        L20:
            int r14 = r14.getActionMasked()
            float[] r2 = r0.f9569o
            r4 = 1073741824(0x40000000, float:2.0)
            r6 = 1
            if (r14 == 0) goto La4
            r7 = 2
            if (r14 == r6) goto L39
            if (r14 == r7) goto L35
            r8 = 3
            if (r14 == r8) goto L39
            goto Lbd
        L35:
            r0.f9562h = r5
            goto Lbd
        L39:
            r0.f9562h = r6
            ik3.b r14 = new ik3.b
            r14.<init>()
            float r8 = r0.f9565k
            r14.f270580c = r8
            float r8 = r0.f9564j
            r14.f270581d = r8
            float[] r8 = new float[r7]
            android.graphics.Rect r9 = r0.f9559e
            int r10 = r9.width()
            float r10 = (float) r10
            float r10 = r10 / r4
            r8[r5] = r10
            int r9 = r9.height()
            float r9 = (float) r9
            float r9 = r9 / r4
            r8[r6] = r9
            r14.f270579b = r8
            android.graphics.RectF r8 = new android.graphics.RectF
            android.graphics.RectF r9 = r0.f9557c
            float r10 = r9.left
            float r11 = r9.top
            float r12 = r9.right
            float r9 = r9.bottom
            r8.<init>(r10, r11, r12, r9)
            r14.f270578a = r8
            float[] r7 = new float[r7]
            int r8 = r3.f270604p
            float r8 = (float) r8
            float r8 = r8 / r4
            r7[r5] = r8
            int r8 = r3.f270603o
            float r8 = (float) r8
            float r8 = r8 / r4
            r7[r6] = r8
            android.graphics.Matrix r4 = r3.f270595g
            r4.mapPoints(r7)
            android.graphics.RectF r4 = r14.f270578a
            r8 = r7[r5]
            r7 = r7[r6]
            boolean r4 = r4.contains(r8, r7)
            if (r4 != 0) goto L99
            android.graphics.RectF r4 = new android.graphics.RectF
            r5 = r2[r5]
            r2 = r2[r6]
            r4.<init>(r5, r2, r5, r2)
            r14.f270578a = r4
        L99:
            android.graphics.Matrix r2 = r3.f270595g
            av1.h r3 = new av1.h
            r3.<init>(r0)
            r14.a(r2, r3)
            goto Lbd
        La4:
            r0.f9562h = r6
            r14 = r1
            android.view.View r14 = (android.view.View) r14
            r14.bringToFront()
            int r14 = r3.f270604p
            float r14 = (float) r14
            float r14 = r14 / r4
            r2[r5] = r14
            int r14 = r3.f270603o
            float r14 = (float) r14
            float r14 = r14 / r4
            r2[r6] = r14
            android.graphics.Matrix r14 = r3.f270595g
            r14.mapPoints(r2)
        Lbd:
            android.view.View r1 = (android.view.View) r1
            r1.invalidate()
            r5 = r6
        Lc3:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.editor.EmojiEditorItemView.onTouchEvent(android.view.MotionEvent):boolean");
    }

    @Override // fv1.c0
    public void setEditing(boolean z16) {
        i iVar = (i) this.f93198r;
        iVar.f9561g = z16;
        Object obj = iVar.f9555a;
        o.e(obj, "null cannot be cast to non-null type android.view.View");
        ((View) obj).postInvalidate();
    }

    @Override // androidx.appcompat.widget.AppCompatImageView, android.widget.ImageView
    public void setImageDrawable(Drawable drawable) {
        super.setImageDrawable(drawable);
        if (drawable != null) {
            e eVar = this.f93198r;
            int intrinsicWidth = drawable.getIntrinsicWidth();
            int intrinsicHeight = drawable.getIntrinsicHeight();
            i iVar = (i) eVar;
            ik3.e eVar2 = iVar.f9556b;
            eVar2.f270604p = intrinsicWidth;
            eVar2.f270603o = intrinsicHeight;
            Rect rect = iVar.f9559e;
            rect.right = intrinsicWidth;
            rect.bottom = intrinsicHeight;
            iVar.a();
            drawable.setBounds(0, 0, drawable.getIntrinsicWidth(), drawable.getIntrinsicHeight());
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiEditorItemView(Context context) {
        this(context, null);
        o.g(context, "context");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EmojiEditorItemView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
