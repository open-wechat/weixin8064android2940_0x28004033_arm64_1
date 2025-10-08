package com.tencent.mm.ui.chatting.view;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Canvas;
import android.graphics.Path;
import android.graphics.RectF;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.widget.RelativeLayout;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.sdk.platformtools.a3;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0002\b\u0007\n\u0002\u0010\b\n\u0002\b\u0013\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0007\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010(\u001a\u00020'\u0012\n\b\u0002\u0010*\u001a\u0004\u0018\u00010)\u0012\b\b\u0002\u0010+\u001a\u00020\n\u00a2\u0006\u0004\b,\u0010-R$\u0010\t\u001a\u0004\u0018\u00010\u00028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0003\u0010\u0004\u001a\u0004\b\u0005\u0010\u0006\"\u0004\b\u0007\u0010\bR\"\u0010\u0011\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u000b\u0010\f\u001a\u0004\b\r\u0010\u000e\"\u0004\b\u000f\u0010\u0010R\"\u0010\u0015\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0012\u0010\f\u001a\u0004\b\u0013\u0010\u000e\"\u0004\b\u0014\u0010\u0010R\"\u0010\u0019\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0016\u0010\f\u001a\u0004\b\u0017\u0010\u000e\"\u0004\b\u0018\u0010\u0010R\"\u0010\u001d\u001a\u00020\n8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001a\u0010\f\u001a\u0004\b\u001b\u0010\u000e\"\u0004\b\u001c\u0010\u0010R\u0017\u0010#\u001a\u00020\u001e8\u0006\u00a2\u0006\f\n\u0004\b\u001f\u0010 \u001a\u0004\b!\u0010\"R\u0017\u0010&\u001a\u00020\u001e8\u0006\u00a2\u0006\f\n\u0004\b$\u0010 \u001a\u0004\b%\u0010\"\u00a8\u0006."}, d2 = {"Lcom/tencent/mm/ui/chatting/view/BubbleCornorLayout;", "Landroid/widget/RelativeLayout;", "", "d", "Ljava/lang/String;", "getBUBBLE_ORIENTATION", "()Ljava/lang/String;", "setBUBBLE_ORIENTATION", "(Ljava/lang/String;)V", "BUBBLE_ORIENTATION", "", "e", "I", "getBUBBLE_RADIUS", "()I", "setBUBBLE_RADIUS", "(I)V", "BUBBLE_RADIUS", "f", "getBUBBLE_OFFSET", "setBUBBLE_OFFSET", "BUBBLE_OFFSET", "g", "getCORNER_RADIUS", "setCORNER_RADIUS", "CORNER_RADIUS", "h", "getEXTRA_PADDING", "setEXTRA_PADDING", "EXTRA_PADDING", "Landroid/graphics/Path;", "i", "Landroid/graphics/Path;", "getMFinalPath", "()Landroid/graphics/Path;", "mFinalPath", "m", "getMBubbleCornerPath", "mBubbleCornerPath", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyle", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "app_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class BubbleCornorLayout extends RelativeLayout {

    /* renamed from: d, reason: collision with root package name and from kotlin metadata */
    public String BUBBLE_ORIENTATION;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public int BUBBLE_RADIUS;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public int BUBBLE_OFFSET;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public int CORNER_RADIUS;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public int EXTRA_PADDING;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final Path mFinalPath;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final Path mBubbleCornerPath;

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public BubbleCornorLayout(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        kotlin.jvm.internal.o.g(context, "context");
    }

    /* JADX WARN: Removed duplicated region for block: B:20:0x004b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final android.graphics.Matrix a(float r7, float r8) {
        /*
            r6 = this;
            int r8 = r6.BUBBLE_OFFSET
            android.graphics.Matrix r0 = new android.graphics.Matrix
            r0.<init>()
            java.lang.String r1 = r6.BUBBLE_ORIENTATION
            r2 = 0
            if (r1 == 0) goto L4b
            int r3 = r1.hashCode()
            r4 = 3317767(0x32a007, float:4.649182E-39)
            if (r3 == r4) goto L3a
            r4 = 3387192(0x33af38, float:4.746467E-39)
            if (r3 == r4) goto L34
            r4 = 108511772(0x677c21c, float:4.6598146E-35)
            if (r3 == r4) goto L20
            goto L4b
        L20:
            java.lang.String r3 = "right"
            boolean r1 = r1.equals(r3)
            if (r1 != 0) goto L29
            goto L4b
        L29:
            float r8 = (float) r8
            r1 = 1
            float r1 = (float) r1
            float r2 = r8 - r1
            r8 = 1127481344(0x43340000, float:180.0)
            r0.postRotate(r8)
            goto L4c
        L34:
            java.lang.String r7 = "none"
            r1.equals(r7)
            goto L4b
        L3a:
            java.lang.String r7 = "left"
            boolean r7 = r1.equals(r7)
            if (r7 != 0) goto L43
            goto L4b
        L43:
            float r7 = (float) r8
            r0.postRotate(r2)
            r5 = r2
            r2 = r7
            r7 = r5
            goto L4c
        L4b:
            r7 = r2
        L4c:
            r0.postTranslate(r7, r2)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.view.BubbleCornorLayout.a(float, float):android.graphics.Matrix");
    }

    public final int getBUBBLE_OFFSET() {
        return this.BUBBLE_OFFSET;
    }

    public final String getBUBBLE_ORIENTATION() {
        return this.BUBBLE_ORIENTATION;
    }

    public final int getBUBBLE_RADIUS() {
        return this.BUBBLE_RADIUS;
    }

    public final int getCORNER_RADIUS() {
        return this.CORNER_RADIUS;
    }

    public final int getEXTRA_PADDING() {
        return this.EXTRA_PADDING;
    }

    public final Path getMBubbleCornerPath() {
        return this.mBubbleCornerPath;
    }

    public final Path getMFinalPath() {
        return this.mFinalPath;
    }

    @Override // android.view.View
    public void onDraw(Canvas canvas) {
        kotlin.jvm.internal.o.g(canvas, "canvas");
        Path path = this.mFinalPath;
        path.rewind();
        float width = canvas.getWidth();
        float height = canvas.getHeight();
        String str = this.BUBBLE_ORIENTATION;
        if (str != null) {
            int iHashCode = str.hashCode();
            Path path2 = this.mBubbleCornerPath;
            if (iHashCode != 3317767) {
                if (iHashCode != 3387192) {
                    if (iHashCode == 108511772 && str.equals("right")) {
                        path.addPath(path2, a(width, height));
                        RectF rectF = new RectF(this.EXTRA_PADDING, -1.0f, (width - this.BUBBLE_RADIUS) + 1, height);
                        int i16 = this.CORNER_RADIUS;
                        path.addRoundRect(rectF, i16, i16, Path.Direction.CW);
                    }
                } else if (str.equals(LiteAppCenter.FRAMEWORK_TYPE_NONE)) {
                    RectF rectF2 = new RectF(this.EXTRA_PADDING, 0.0f, width + 3, height);
                    int i17 = this.CORNER_RADIUS;
                    path.addRoundRect(rectF2, i17, i17, Path.Direction.CW);
                }
            } else if (str.equals("left")) {
                path.addPath(path2, a(width, height));
                RectF rectF3 = new RectF(this.BUBBLE_RADIUS, 0.0f, width - this.EXTRA_PADDING, height);
                int i18 = this.CORNER_RADIUS;
                path.addRoundRect(rectF3, i18, i18, Path.Direction.CW);
            }
        }
        canvas.clipPath(path);
        super.onDraw(canvas);
    }

    public final void setBUBBLE_OFFSET(int i16) {
        this.BUBBLE_OFFSET = i16;
    }

    public final void setBUBBLE_ORIENTATION(String str) {
        this.BUBBLE_ORIENTATION = str;
    }

    public final void setBUBBLE_RADIUS(int i16) {
        this.BUBBLE_RADIUS = i16;
    }

    public final void setCORNER_RADIUS(int i16) {
        this.CORNER_RADIUS = i16;
    }

    public final void setEXTRA_PADDING(int i16) {
        this.EXTRA_PADDING = i16;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public BubbleCornorLayout(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        kotlin.jvm.internal.o.g(context, "context");
        this.BUBBLE_ORIENTATION = LiteAppCenter.FRAMEWORK_TYPE_NONE;
        this.BUBBLE_RADIUS = is4.a.b(a3.f181960a, 4);
        this.BUBBLE_OFFSET = is4.a.b(a3.f181960a, 15);
        this.CORNER_RADIUS = is4.a.b(a3.f181960a, 4);
        this.mFinalPath = new Path();
        Path path = new Path();
        this.mBubbleCornerPath = path;
        setLayoutParams(new ViewGroup.LayoutParams(-1, -1));
        if (attributeSet != null) {
            TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, yi.t.f437022h);
            kotlin.jvm.internal.o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
            try {
                String string = typedArrayObtainStyledAttributes.getString(3);
                this.BUBBLE_ORIENTATION = string;
                if (string == null || string.length() == 0) {
                    this.BUBBLE_ORIENTATION = LiteAppCenter.FRAMEWORK_TYPE_NONE;
                }
                this.BUBBLE_RADIUS = typedArrayObtainStyledAttributes.getDimensionPixelSize(4, this.BUBBLE_RADIUS);
                this.BUBBLE_OFFSET = typedArrayObtainStyledAttributes.getDimensionPixelSize(2, this.BUBBLE_OFFSET);
                this.CORNER_RADIUS = typedArrayObtainStyledAttributes.getDimensionPixelSize(0, this.CORNER_RADIUS);
                this.EXTRA_PADDING = typedArrayObtainStyledAttributes.getDimensionPixelSize(1, this.EXTRA_PADDING);
            } finally {
                typedArrayObtainStyledAttributes.recycle();
            }
        }
        path.moveTo(-2.0f, 0.0f);
        float f16 = this.BUBBLE_RADIUS;
        float f17 = 1;
        path.lineTo(f16, (-f16) - f17);
        float f18 = this.BUBBLE_RADIUS;
        path.lineTo(f18, f17 + f18);
        path.close();
    }
}
