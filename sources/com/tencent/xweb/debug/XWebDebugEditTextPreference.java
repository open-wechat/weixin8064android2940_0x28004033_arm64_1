package com.tencent.xweb.debug;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.preference.EditTextPreference;
import com.tencent.xwebsdk.R;
import gg5.e1;
import oa.b;
import wf5.a;
import wf5.l;
import wf5.m;

/* loaded from: classes6.dex */
public class XWebDebugEditTextPreference extends EditTextPreference implements m {
    public final String Y;

    public XWebDebugEditTextPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.XWebDebugPreference);
        this.Y = typedArrayObtainStyledAttributes.getString(R.styleable.XWebDebugPreference_debug_key);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // wf5.m
    public a a(l lVar) {
        return null;
    }

    @Override // wf5.m
    public a b(l lVar, Object obj) {
        Bundle bundle = new Bundle();
        bundle.putInt(b.SOURCE, 3);
        bundle.putString("command", "http://debugxweb.qq.com/?" + this.Y + "=" + obj);
        return e1.b(bundle, lVar);
    }

    @Override // wf5.m
    public String h() {
        return this.Y;
    }
}
