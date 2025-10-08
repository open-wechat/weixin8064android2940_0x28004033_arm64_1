package com.tencent.mm.ui.base;

import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.View;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.m2;
import r75.a0;
import s55.a;

/* loaded from: classes.dex */
public class MMFormSelectorView extends LinearLayout implements a0 {

    /* renamed from: d, reason: collision with root package name */
    public Context f185768d;

    /* renamed from: e, reason: collision with root package name */
    public TextView f185769e;

    /* renamed from: f, reason: collision with root package name */
    public EditText f185770f;

    /* renamed from: g, reason: collision with root package name */
    public final String f185771g;

    /* renamed from: h, reason: collision with root package name */
    public final String f185772h;

    public MMFormSelectorView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, a.f352107i, i16, 0);
        int resourceId = typedArrayObtainStyledAttributes.getResourceId(3, 0);
        if (resourceId != 0) {
            this.f185771g = context.getString(resourceId);
        }
        int resourceId2 = typedArrayObtainStyledAttributes.getResourceId(1, 0);
        if (resourceId2 != 0) {
            this.f185772h = context.getString(resourceId2);
        }
        int resourceId3 = typedArrayObtainStyledAttributes.getResourceId(2, -1);
        typedArrayObtainStyledAttributes.recycle();
        View.inflate(context, resourceId3, this);
        this.f185768d = context;
    }

    public String getText() {
        EditText editText = this.f185770f;
        if (editText != null) {
            return editText.getText().toString();
        }
        m2.e("MicroMsg.MMFormSelectorView", "contentET is null!", null);
        return null;
    }

    @Override // android.view.View, r75.a0
    public void onFinishInflate() {
        this.f185769e = (TextView) findViewById(R.id.obc);
        EditText editText = (EditText) findViewById(R.id.d98);
        this.f185770f = editText;
        TextView textView = this.f185769e;
        if (textView == null || editText == null) {
            m2.s("MicroMsg.MMFormSelectorView", "titleTV : %s, contentET : %s", textView, editText);
            return;
        }
        String str = this.f185771g;
        if (str != null) {
            textView.setText(str);
        }
        String str2 = this.f185772h;
        if (str2 != null) {
            this.f185770f.setHint(str2);
        }
    }

    public void setHint(String str) {
        EditText editText = this.f185770f;
        if (editText != null) {
            editText.setHint(str);
        } else {
            m2.e("MicroMsg.MMFormSelectorView", "contentET is null!", null);
        }
    }

    public void setText(String str) {
        EditText editText = this.f185770f;
        if (editText != null) {
            editText.setText(str);
        } else {
            m2.e("MicroMsg.MMFormSelectorView", "contentET is null!", null);
        }
    }

    public void setTitle(String str) {
        TextView textView = this.f185769e;
        if (textView != null) {
            textView.setText(str);
        } else {
            m2.e("MicroMsg.MMFormSelectorView", "titleTV is null!", null);
        }
    }

    public void setHint(int i16) {
        EditText editText = this.f185770f;
        if (editText != null) {
            editText.setHint(i16);
        } else {
            m2.e("MicroMsg.MMFormSelectorView", "contentET is null!", null);
        }
    }

    public void setTitle(int i16) {
        TextView textView = this.f185769e;
        if (textView != null) {
            textView.setText(i16);
        } else {
            m2.e("MicroMsg.MMFormSelectorView", "titleTV is null!", null);
        }
    }

    public MMFormSelectorView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, -1);
    }
}
