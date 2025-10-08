package com.tencent.xweb.debug;

import android.content.Context;
import android.content.res.TypedArray;
import android.os.Bundle;
import android.util.AttributeSet;
import androidx.preference.SwitchPreferenceCompat;
import com.tencent.xwebsdk.R;
import gg5.e1;
import oa.b;
import wf5.a;
import wf5.l;
import wf5.m;

/* loaded from: classes6.dex */
public class XWebDebugSwitchPreference extends SwitchPreferenceCompat implements m {
    public final String Z;

    public XWebDebugSwitchPreference(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.XWebDebugPreference);
        this.Z = typedArrayObtainStyledAttributes.getString(R.styleable.XWebDebugPreference_debug_key);
        typedArrayObtainStyledAttributes.recycle();
    }

    @Override // wf5.m
    public a a(l lVar) {
        Bundle bundle = new Bundle();
        bundle.putInt(b.SOURCE, 3);
        bundle.putString("command", "http://debugxweb.qq.com/?" + this.Z + "=" + this.T);
        return e1.b(bundle, lVar);
    }

    @Override // wf5.m
    public a b(l lVar, Object obj) {
        return null;
    }

    @Override // wf5.m
    public String h() {
        return this.Z;
    }
}
