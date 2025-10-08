package g55;

import android.text.Layout;
import android.text.Spannable;
import android.text.method.MetaKeyKeyListener;
import android.view.MotionEvent;
import android.view.ViewConfiguration;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;

/* loaded from: classes12.dex */
public abstract class c {
    public static boolean a(CustomTextView customTextView, Spannable spannable, MotionEvent motionEvent) {
        float x16;
        float y16;
        float y17;
        int actionMasked = motionEvent.getActionMasked();
        if (actionMasked == 0) {
            for (Object obj : (b[]) spannable.getSpans(0, spannable.length(), b.class)) {
                spannable.removeSpan(obj);
            }
            spannable.setSpan(new b(motionEvent.getX(), motionEvent.getY(), customTextView.getScrollX(), customTextView.getScrollY()), 0, 0, 17);
            return true;
        }
        if (actionMasked == 1) {
            b[] bVarArr = (b[]) spannable.getSpans(0, spannable.length(), b.class);
            for (b bVar : bVarArr) {
                spannable.removeSpan(bVar);
            }
            return bVarArr.length > 0 && bVarArr[0].f236166i;
        }
        if (actionMasked == 2) {
            b[] bVarArr2 = (b[]) spannable.getSpans(0, spannable.length(), b.class);
            if (bVarArr2.length > 0) {
                if (!bVarArr2[0].f236165h) {
                    float scaledTouchSlop = ViewConfiguration.get(customTextView.getContext()).getScaledTouchSlop();
                    if (Math.abs(motionEvent.getX() - bVarArr2[0].f236161d) >= scaledTouchSlop || Math.abs(motionEvent.getY() - bVarArr2[0].f236162e) >= scaledTouchSlop) {
                        bVarArr2[0].f236165h = true;
                    }
                }
                b bVar2 = bVarArr2[0];
                if (bVar2.f236165h) {
                    bVar2.f236166i = true;
                    if (((motionEvent.getMetaState() & 1) == 0 && MetaKeyKeyListener.getMetaState(spannable, 1) != 1 && MetaKeyKeyListener.getMetaState(spannable, 2048) == 0) ? false : true) {
                        x16 = motionEvent.getX() - bVarArr2[0].f236161d;
                        y16 = motionEvent.getY();
                        y17 = bVarArr2[0].f236162e;
                    } else {
                        x16 = bVarArr2[0].f236161d - motionEvent.getX();
                        y16 = bVarArr2[0].f236162e;
                        y17 = motionEvent.getY();
                    }
                    bVarArr2[0].f236161d = motionEvent.getX();
                    bVarArr2[0].f236162e = motionEvent.getY();
                    int scrollX = customTextView.getScrollX() + ((int) x16);
                    int scrollY = customTextView.getScrollY() + ((int) (y16 - y17));
                    int totalPaddingTop = customTextView.getTotalPaddingTop() + customTextView.getTotalPaddingBottom();
                    Layout layout = customTextView.getLayout();
                    int iMax = Math.max(Math.min(scrollY, layout.getHeight() - (customTextView.getHeight() - totalPaddingTop)), 0);
                    int scrollX2 = customTextView.getScrollX();
                    int scrollY2 = customTextView.getScrollY();
                    b(customTextView, layout, scrollX, iMax);
                    if (scrollX2 != customTextView.getScrollX() || scrollY2 != customTextView.getScrollY()) {
                        customTextView.cancelLongPress();
                    }
                    return true;
                }
            }
        }
        return false;
    }

    public static void b(CustomTextView customTextView, Layout layout, int i16, int i17) {
        int iMax;
        int i18;
        int width = customTextView.getWidth() - (customTextView.getTotalPaddingLeft() + customTextView.getTotalPaddingRight());
        int lineForVertical = layout.getLineForVertical(i17);
        Layout.Alignment paragraphAlignment = layout.getParagraphAlignment(lineForVertical);
        int iMax2 = 0;
        boolean z16 = layout.getParagraphDirection(lineForVertical) > 0;
        if (customTextView.getHorizontallyScrolling()) {
            int lineForVertical2 = layout.getLineForVertical((customTextView.getHeight() + i17) - (customTextView.getTotalPaddingTop() + customTextView.getTotalPaddingBottom()));
            iMax = 0;
            iMax2 = Integer.MAX_VALUE;
            while (lineForVertical <= lineForVertical2) {
                iMax2 = (int) Math.min(iMax2, layout.getLineLeft(lineForVertical));
                iMax = (int) Math.max(iMax, layout.getLineRight(lineForVertical));
                lineForVertical++;
            }
        } else {
            iMax = width;
        }
        int i19 = iMax - iMax2;
        if (i19 < width) {
            if (paragraphAlignment == Layout.Alignment.ALIGN_CENTER) {
                i18 = (width - i19) / 2;
            } else if ((z16 && paragraphAlignment == Layout.Alignment.ALIGN_OPPOSITE) || (!z16 && paragraphAlignment == Layout.Alignment.ALIGN_NORMAL)) {
                m2.j("Touch", "scrollto may err", null);
                i18 = width - i19;
            }
            iMax2 -= i18;
        } else {
            iMax2 = Math.max(Math.min(i16, iMax - width), iMax2);
        }
        customTextView.scrollTo(iMax2, i17);
    }
}
