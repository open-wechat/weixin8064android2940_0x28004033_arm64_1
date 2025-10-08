package com.tencent.mm.plugin.sns.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.MotionEvent;
import com.tencent.mm.ui.widget.MMEditText;

/* loaded from: classes7.dex */
public class SnsEditText extends MMEditText {
    public final Context G;
    public int H;
    public boolean I;

    /* renamed from: J, reason: collision with root package name */
    public int f157394J;
    public boolean K;
    public float L;
    public final int M;

    public SnsEditText(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.H = 0;
        this.I = false;
        this.f157394J = 0;
        this.K = false;
        this.M = 10;
        this.G = context;
        addTextChangedListener(new mg(this));
    }

    @Override // com.tencent.mm.ui.widget.edittext.PasterEditText, d55.g
    public int getPasterLen() {
        return this.H;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public d55.g getRealEditText() {
        return this;
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, com.tencent.mm.ui.widget.edittext.PasterEditText, android.widget.EditText, android.widget.TextView
    public boolean onTextContextMenuItem(int i16) {
        if (i16 == 16908322) {
            this.I = true;
        }
        return super.onTextContextMenuItem(i16);
    }

    @Override // android.widget.TextView, android.view.View
    public boolean onTouchEvent(MotionEvent motionEvent) {
        if (motionEvent.getAction() == 2) {
            if (Math.abs(this.L - motionEvent.getY()) > this.M) {
                this.K = true;
            }
        } else if (motionEvent.getAction() != 1) {
            this.K = false;
        } else if (this.K) {
            this.K = false;
            return true;
        }
        this.L = motionEvent.getY();
        return super.onTouchEvent(motionEvent);
    }

    @Override // com.tencent.mm.ui.widget.MMEditText, d55.g
    public void setPasterLen(int i16) {
        this.H = i16;
    }
}
