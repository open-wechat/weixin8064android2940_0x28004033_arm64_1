package com.tencent.mm.ui.widget;

import android.content.Context;
import android.graphics.Canvas;
import android.os.Bundle;
import android.util.AttributeSet;
import android.view.DragEvent;
import com.tencent.mm.ui.tools.l;
import d55.g;
import y45.e;

/* loaded from: classes12.dex */
public class AutoMatchKeywordEditText extends MMEditText {
    public e G;
    public int H;
    public int I;

    public AutoMatchKeywordEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.H = getSelectionStart();
        this.I = getSelectionEnd();
    }

    @Override // android.widget.EditText
    public void extendSelection(int i16) {
        super.extendSelection(i16);
        this.H = getSelectionStart();
        this.I = getSelectionEnd();
    }

    public e getOnSelectionChangeListener() {
        return this.G;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public g getRealEditText() {
        return this;
    }

    @Override // android.widget.TextView
    public boolean moveCursorToVisibleOffset() {
        return super.moveCursorToVisibleOffset();
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onDragEvent(DragEvent dragEvent) {
        return super.onDragEvent(dragEvent);
    }

    @Override // android.widget.TextView, android.view.View
    public void onDraw(Canvas canvas) {
        super.onDraw(canvas);
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        if (this.H == selectionStart && this.I == selectionEnd) {
            return;
        }
        this.H = selectionStart;
        this.I = selectionEnd;
        e eVar = this.G;
        if (eVar != null) {
            ((l) eVar).a(this, getSelectionStart(), getSelectionEnd());
        }
    }

    @Override // android.view.View
    public boolean performAccessibilityAction(int i16, Bundle bundle) {
        return super.performAccessibilityAction(i16, bundle);
    }

    public void setOnSelectionChangeListener(e eVar) {
        this.G = eVar;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.EditText, d55.g
    public void setSelection(int i16) {
        e eVar;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setSelection(i16);
        this.H = getSelectionStart();
        this.I = getSelectionEnd();
        if ((selectionStart == getSelectionStart() && selectionEnd == getSelectionEnd()) || (eVar = this.G) == null) {
            return;
        }
        ((l) eVar).a(this, getSelectionStart(), getSelectionEnd());
    }

    public AutoMatchKeywordEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = getSelectionStart();
        this.I = getSelectionEnd();
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, android.widget.EditText
    public void setSelection(int i16, int i17) {
        e eVar;
        int selectionStart = getSelectionStart();
        int selectionEnd = getSelectionEnd();
        super.setSelection(i16, i17);
        this.H = getSelectionStart();
        this.I = getSelectionEnd();
        if ((selectionStart == getSelectionStart() && selectionEnd == getSelectionEnd()) || (eVar = this.G) == null) {
            return;
        }
        ((l) eVar).a(this, getSelectionStart(), getSelectionEnd());
    }
}
