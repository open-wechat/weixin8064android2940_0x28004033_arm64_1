package com.tencent.mm.ui.widget.cedit.move;

import android.os.Build;
import android.text.Layout;
import android.text.NoCopySpan;
import android.text.Selection;
import android.text.Spannable;
import android.text.style.ClickableSpan;
import android.view.ActionMode;
import android.view.KeyEvent;
import android.view.MotionEvent;
import android.view.textclassifier.TextLinks;
import com.tencent.mm.ui.widget.cedit.edit.CustomTextView;
import e55.e0;
import f55.g;
import g55.a;

/* loaded from: classes12.dex */
public class LinkMovementMethod extends ScrollingMovementMethod {
    private static final int CLICK = 1;
    private static final int DOWN = 3;
    private static Object FROM_BELOW = new NoCopySpan.Concrete();
    private static final int HIDE_FLOATING_TOOLBAR_DELAY_MS = 200;
    private static final int UP = 2;
    private static LinkMovementMethod sInstance;
    private String TAG = "cmEdit.LinkMovementMethod";

    private boolean action(int i16, CustomTextView customTextView, Spannable spannable) {
        Layout layout = customTextView.getLayout();
        int totalPaddingTop = customTextView.getTotalPaddingTop() + customTextView.getTotalPaddingBottom();
        int scrollY = customTextView.getScrollY();
        int height = (customTextView.getHeight() + scrollY) - totalPaddingTop;
        int lineForVertical = layout.getLineForVertical(scrollY);
        int lineForVertical2 = layout.getLineForVertical(height);
        int lineStart = layout.getLineStart(lineForVertical);
        int lineEnd = layout.getLineEnd(lineForVertical2);
        ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(lineStart, lineEnd, ClickableSpan.class);
        int selectionStart = Selection.getSelectionStart(spannable);
        int selectionEnd = Selection.getSelectionEnd(spannable);
        int iMin = Math.min(selectionStart, selectionEnd);
        int iMax = Math.max(selectionStart, selectionEnd);
        if (iMin < 0 && spannable.getSpanStart(FROM_BELOW) >= 0) {
            iMin = spannable.length();
            iMax = iMin;
        }
        if (iMin > lineEnd) {
            iMax = Integer.MAX_VALUE;
            iMin = Integer.MAX_VALUE;
        }
        int spanStart = -1;
        if (iMax < lineStart) {
            iMax = -1;
            iMin = -1;
        }
        if (i16 == 1) {
            if (iMin == iMax) {
                return false;
            }
            ClickableSpan[] clickableSpanArr2 = (ClickableSpan[]) spannable.getSpans(iMin, iMax, ClickableSpan.class);
            if (clickableSpanArr2.length != 1) {
                return false;
            }
            ClickableSpan clickableSpan = clickableSpanArr2[0];
            if (Build.VERSION.SDK_INT >= 28) {
                if (clickableSpan instanceof TextLinks.TextLinkSpan) {
                    clickableSpan.onClick(customTextView);
                } else {
                    clickableSpan.onClick(customTextView);
                }
            }
        } else if (i16 == 2) {
            int i17 = -1;
            for (int i18 = 0; i18 < clickableSpanArr.length; i18++) {
                int spanEnd = spannable.getSpanEnd(clickableSpanArr[i18]);
                if ((spanEnd < iMax || iMin == iMax) && spanEnd > i17) {
                    spanStart = spannable.getSpanStart(clickableSpanArr[i18]);
                    i17 = spanEnd;
                }
            }
            if (spanStart >= 0) {
                Selection.setSelection(spannable, i17, spanStart);
                return true;
            }
        } else if (i16 == 3) {
            int spanEnd2 = Integer.MAX_VALUE;
            int i19 = Integer.MAX_VALUE;
            for (int i26 = 0; i26 < clickableSpanArr.length; i26++) {
                int spanStart2 = spannable.getSpanStart(clickableSpanArr[i26]);
                if ((spanStart2 > iMin || iMin == iMax) && spanStart2 < i19) {
                    spanEnd2 = spannable.getSpanEnd(clickableSpanArr[i26]);
                    i19 = spanStart2;
                }
            }
            if (spanEnd2 < Integer.MAX_VALUE) {
                Selection.setSelection(spannable, i19, spanEnd2);
                return true;
            }
        }
        return false;
    }

    public static a getInstance() {
        if (sInstance == null) {
            sInstance = new LinkMovementMethod();
        }
        return sInstance;
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod, g55.a
    public boolean canSelectArbitrarily() {
        return true;
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod
    public boolean down(CustomTextView customTextView, Spannable spannable) {
        if (action(3, customTextView, spannable)) {
            return true;
        }
        return super.down(customTextView, spannable);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod
    public boolean handleMovementKey(CustomTextView customTextView, Spannable spannable, int i16, int i17, KeyEvent keyEvent) {
        if ((i16 == 23 || i16 == 66) && KeyEvent.metaStateHasNoModifiers(i17) && keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0 && action(1, customTextView, spannable)) {
            return true;
        }
        return super.handleMovementKey(customTextView, spannable, i16, i17, keyEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod, g55.a
    public void initialize(CustomTextView customTextView, Spannable spannable) {
        Selection.removeSelection(spannable);
        spannable.removeSpan(FROM_BELOW);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod
    public boolean left(CustomTextView customTextView, Spannable spannable) {
        if (action(2, customTextView, spannable)) {
            return true;
        }
        return super.left(customTextView, spannable);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod, g55.a
    public void onTakeFocus(CustomTextView customTextView, Spannable spannable, int i16) {
        Selection.removeSelection(spannable);
        if ((i16 & 1) != 0) {
            spannable.setSpan(FROM_BELOW, 0, 0, 34);
        } else {
            spannable.removeSpan(FROM_BELOW);
        }
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod, g55.a
    public boolean onTouchEvent(CustomTextView customTextView, Spannable spannable, MotionEvent motionEvent) {
        e0 e0Var;
        int action = motionEvent.getAction();
        if (action == 1 || action == 0) {
            int x16 = (int) motionEvent.getX();
            int y16 = (int) motionEvent.getY();
            int totalPaddingLeft = x16 - customTextView.getTotalPaddingLeft();
            int totalPaddingTop = y16 - customTextView.getTotalPaddingTop();
            int scrollX = totalPaddingLeft + customTextView.getScrollX();
            int scrollY = totalPaddingTop + customTextView.getScrollY();
            Layout layout = customTextView.getLayout();
            int offsetForHorizontal = layout.getOffsetForHorizontal(layout.getLineForVertical(scrollY), scrollX);
            ClickableSpan[] clickableSpanArr = (ClickableSpan[]) spannable.getSpans(offsetForHorizontal, offsetForHorizontal, ClickableSpan.class);
            if (clickableSpanArr.length != 0) {
                ClickableSpan clickableSpan = clickableSpanArr[0];
                if (action == 1) {
                    if (Build.VERSION.SDK_INT >= 28) {
                        clickableSpan.onClick(customTextView);
                    }
                } else if (action == 0) {
                    if (customTextView.getContext().getApplicationInfo().targetSdkVersion >= 28 && (e0Var = customTextView.Z1) != null) {
                        e0Var.U.removeCallbacks(e0Var.V);
                        g gVar = e0Var.Z;
                        if (gVar != null) {
                            try {
                                gVar.f226049i.getEditor().n().b(gVar.f226055o);
                                gVar.f226041a.dismiss();
                            } catch (Throwable unused) {
                            }
                        }
                        ActionMode actionMode = e0Var.f218743c;
                        if (actionMode != null) {
                            actionMode.hide(200);
                        }
                    }
                    Selection.setSelection(spannable, spannable.getSpanStart(clickableSpan), spannable.getSpanEnd(clickableSpan));
                }
                return true;
            }
            Selection.removeSelection(spannable);
        }
        return super.onTouchEvent(customTextView, spannable, motionEvent);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod
    public boolean right(CustomTextView customTextView, Spannable spannable) {
        if (action(3, customTextView, spannable)) {
            return true;
        }
        return super.right(customTextView, spannable);
    }

    @Override // com.tencent.mm.ui.widget.cedit.move.ScrollingMovementMethod, com.tencent.mm.ui.widget.cedit.move.BaseMovementMethod
    public boolean up(CustomTextView customTextView, Spannable spannable) {
        if (action(2, customTextView, spannable)) {
            return true;
        }
        return super.up(customTextView, spannable);
    }
}
