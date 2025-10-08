package com.tencent.luggage.game.widget.input;

import android.content.Context;
import android.text.InputFilter;
import android.text.Spannable;
import android.util.AttributeSet;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.widget.EditText;
import be1.b;
import be1.h;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.appbrand.widget.input.i4;
import com.tencent.mm.pointers.PInt;
import de1.c;
import pd.e;
import pd.f;
import pd.g;

/* loaded from: classes12.dex */
public class WAGamePanelInputEditText extends EditText {

    /* renamed from: d, reason: collision with root package name */
    public final i4 f28792d;

    /* renamed from: e, reason: collision with root package name */
    public final InputFilter f28793e;

    /* renamed from: f, reason: collision with root package name */
    public int f28794f;

    /* renamed from: g, reason: collision with root package name */
    public final Spannable.Factory f28795g;

    public WAGamePanelInputEditText(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35079ee);
    }

    public static Spannable a(WAGamePanelInputEditText wAGamePanelInputEditText, Spannable spannable) {
        wAGamePanelInputEditText.getClass();
        PInt pInt = new PInt();
        pInt.value = wAGamePanelInputEditText.f28794f;
        h hVar = (h) n0.c(h.class);
        if (hVar == null) {
            hVar = b.f14694a;
        }
        return hVar.lg(wAGamePanelInputEditText.getContext(), spannable, Math.round(wAGamePanelInputEditText.getTextSize()), pInt, wAGamePanelInputEditText.f28795g);
    }

    public int getMaxLength() {
        return this.f28794f;
    }

    @Override // android.widget.TextView, android.view.View
    public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
        InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
        editorInfo.imeOptions |= 268435456;
        return inputConnectionOnCreateInputConnection;
    }

    public void setComposingDismissedListener(c cVar) {
        this.f28792d.f86235f = cVar;
    }

    @Override // android.widget.TextView
    public void setFilters(InputFilter[] inputFilterArr) {
        InputFilter inputFilter = this.f28793e;
        if (inputFilter != null) {
            int i16 = 0;
            if (inputFilterArr == null) {
                inputFilterArr = new InputFilter[0];
            }
            InputFilter[] inputFilterArr2 = new InputFilter[inputFilterArr.length + 1];
            while (i16 < inputFilterArr.length) {
                inputFilterArr2[i16] = inputFilterArr[i16];
                i16++;
            }
            inputFilterArr2[i16] = inputFilter;
            inputFilterArr = inputFilterArr2;
        }
        super.setFilters(inputFilterArr);
    }

    public void setMaxLength(int i16) {
        this.f28794f = i16;
    }

    @Override // android.widget.TextView
    public void setSingleLine(boolean z16) {
        int maxHeight = getMaxHeight();
        super.setSingleLine(z16);
        if (maxHeight > 0) {
            setMaxHeight(maxHeight);
        }
    }

    public WAGamePanelInputEditText(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        f fVar = new f(this);
        this.f28793e = fVar;
        this.f28794f = Integer.MAX_VALUE;
        this.f28795g = new g(this);
        this.f28792d = new i4(this);
        super.setEditableFactory(new e(this));
        super.setFilters(new InputFilter[]{fVar});
    }
}
