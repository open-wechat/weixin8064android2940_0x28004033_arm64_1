package com.tencent.mm.plugin.emojicapture.ui.capture;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Matrix;
import android.util.AttributeSet;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowInsets;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.tencent.mm.R;
import com.tencent.mm.plugin.emojicapture.ui.editor.EditorItemContainer;
import com.tencent.mm.plugin.emojicapture.ui.editor.EmojiEditorItemView;
import com.tencent.mm.plugin.emojicapture.ui.editor.text.FontAnimTextView;
import com.tencent.mm.sticker.ui.view.CaptureStickerHint;
import com.tencent.mm.storage.emotion.EmojiInfo;
import cv1.n;
import fv1.c0;
import java.util.Iterator;
import ji5.k;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ou4.j;
import ph5.x0;

@Metadata(d1 = {"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u0001B!\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u0012\u0006\u0010\u0014\u001a\u00020\u000b\u00a2\u0006\u0004\b\u0015\u0010\u0016B\u001b\b\u0016\u0012\u0006\u0010\u0011\u001a\u00020\u0010\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\u0004\b\u0015\u0010\u0017J\u0010\u0010\u0005\u001a\u00020\u00042\b\u0010\u0003\u001a\u0004\u0018\u00010\u0002J\u0010\u0010\b\u001a\u00020\u00042\b\u0010\u0007\u001a\u0004\u0018\u00010\u0006J\b\u0010\n\u001a\u0004\u0018\u00010\tJ\u0006\u0010\f\u001a\u00020\u000bJ\b\u0010\r\u001a\u0004\u0018\u00010\u0002J\u0006\u0010\u000f\u001a\u00020\u000e\u00a8\u0006\u0018"}, d2 = {"Lcom/tencent/mm/plugin/emojicapture/ui/capture/CaptureDecoration;", "Landroidx/constraintlayout/widget/ConstraintLayout;", "Lcom/tencent/mm/storage/emotion/EmojiInfo;", "emojiInfo", "Loh5/f0;", "setImitateEmoji", "Lou4/j;", "stickerInfo", "setStickerInfo", "", "getText", "", "getTextColor", "getAttachEmoji", "Landroid/graphics/Matrix;", "getAttachEmojiMatrix", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-emojicapture_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class CaptureDecoration extends ConstraintLayout {
    public EmojiInfo A;
    public j B;

    /* renamed from: v, reason: collision with root package name */
    public final EditorItemContainer f93119v;

    /* renamed from: w, reason: collision with root package name */
    public final FontAnimTextView f93120w;

    /* renamed from: x, reason: collision with root package name */
    public final CaptureStickerHint f93121x;

    /* renamed from: y, reason: collision with root package name */
    public final View f93122y;

    /* renamed from: z, reason: collision with root package name */
    public EmojiEditorItemView f93123z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public CaptureDecoration(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        o.g(context, "context");
        View.inflate(context, R.layout.f44825a62, this);
        View viewFindViewById = findViewById(R.id.d_t);
        o.f(viewFindViewById, "findViewById(...)");
        EditorItemContainer editorItemContainer = (EditorItemContainer) viewFindViewById;
        this.f93119v = editorItemContainer;
        View viewFindViewById2 = findViewById(R.id.daf);
        o.f(viewFindViewById2, "findViewById(...)");
        this.f93120w = (FontAnimTextView) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.da7);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f93121x = (CaptureStickerHint) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.d_y);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f93122y = viewFindViewById4;
        editorItemContainer.setDeleteEnalbe(false);
    }

    /* renamed from: getAttachEmoji, reason: from getter */
    public final EmojiInfo getA() {
        return this.A;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v1 */
    /* JADX WARN: Type inference failed for: r1v2 */
    /* JADX WARN: Type inference failed for: r1v3, types: [java.lang.Object] */
    public final Matrix getAttachEmojiMatrix() {
        EmojiEditorItemView next;
        Matrix touchMatrix;
        Iterator it = this.f93119v.getAllItemViews().iterator();
        while (true) {
            if (!it.hasNext()) {
                next = 0;
                break;
            }
            next = it.next();
            if (((c0) next) instanceof EmojiEditorItemView) {
                break;
            }
        }
        EmojiEditorItemView emojiEditorItemView = next instanceof EmojiEditorItemView ? next : null;
        return (emojiEditorItemView == null || (touchMatrix = emojiEditorItemView.getTouchMatrix()) == null) ? new Matrix() : touchMatrix;
    }

    public final String getText() {
        CharSequence f93239h = this.f93120w.getF93239h();
        if (f93239h != null) {
            return f93239h.toString();
        }
        return null;
    }

    public final int getTextColor() {
        int f93244p = this.f93120w.getF93244p();
        if (f93244p == 0) {
            return -1;
        }
        int[] iArr = n.f206416a;
        int i16 = iArr[0];
        int iRed = Color.red(f93244p) - Color.red(i16);
        int iGreen = Color.green(f93244p) - Color.green(i16);
        int iBlue = Color.blue(f93244p) - Color.blue(i16);
        double dSqrt = Math.sqrt((iRed * iRed) + (iGreen * iGreen) + (iBlue * iBlue));
        x0 it = new k(1, 6).iterator();
        while (((ji5.j) it).f280347f) {
            int i17 = iArr[it.b()];
            int iRed2 = Color.red(f93244p) - Color.red(i17);
            int iGreen2 = Color.green(f93244p) - Color.green(i17);
            int iBlue2 = Color.blue(f93244p) - Color.blue(i17);
            double dSqrt2 = Math.sqrt((iRed2 * iRed2) + (iGreen2 * iGreen2) + (iBlue2 * iBlue2));
            if (Double.compare(dSqrt, dSqrt2) > 0) {
                i16 = i17;
                dSqrt = dSqrt2;
            }
        }
        Integer numValueOf = Integer.valueOf(i16);
        if (numValueOf != null) {
            return numValueOf.intValue();
        }
        return -1;
    }

    @Override // android.view.View
    public WindowInsets onApplyWindowInsets(WindowInsets windowInsets) {
        if (windowInsets == null) {
            WindowInsets windowInsetsOnApplyWindowInsets = super.onApplyWindowInsets(windowInsets);
            o.f(windowInsetsOnApplyWindowInsets, "onApplyWindowInsets(...)");
            return windowInsetsOnApplyWindowInsets;
        }
        View view = this.f93122y;
        ViewGroup.LayoutParams layoutParams = view.getLayoutParams();
        ViewGroup.MarginLayoutParams marginLayoutParams = layoutParams instanceof ViewGroup.MarginLayoutParams ? (ViewGroup.MarginLayoutParams) layoutParams : null;
        if (marginLayoutParams != null) {
            marginLayoutParams.topMargin = getResources().getDimensionPixelSize(R.dimen.a7u) + windowInsets.getSystemWindowInsetTop();
            view.setLayoutParams(marginLayoutParams);
        }
        WindowInsets windowInsetsOnApplyWindowInsets2 = super.onApplyWindowInsets(windowInsets);
        o.f(windowInsetsOnApplyWindowInsets2, "onApplyWindowInsets(...)");
        return windowInsetsOnApplyWindowInsets2;
    }

    public final void setImitateEmoji(EmojiInfo emojiInfo) {
        this.A = emojiInfo;
    }

    /* JADX WARN: Removed duplicated region for block: B:10:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void setStickerInfo(ou4.j r14) {
        /*
            Method dump skipped, instructions count: 300
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.emojicapture.ui.capture.CaptureDecoration.setStickerInfo(ou4.j):void");
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public CaptureDecoration(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
