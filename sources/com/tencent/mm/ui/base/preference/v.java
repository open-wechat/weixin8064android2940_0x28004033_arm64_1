package com.tencent.mm.ui.base.preference;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes.dex */
public class v implements TextView.OnEditorActionListener {

    /* renamed from: d */
    public final /* synthetic */ InputPreference f186264d;

    public v(InputPreference inputPreference) {
        this.f186264d = inputPreference;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (3 != i16) {
            return false;
        }
        this.f186264d.getClass();
        return false;
    }
}
