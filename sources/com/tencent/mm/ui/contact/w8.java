package com.tencent.mm.ui.contact;

import android.view.KeyEvent;
import android.widget.TextView;

/* loaded from: classes13.dex */
public class w8 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ SayHiEditUI f194288d;

    public w8(SayHiEditUI sayHiEditUI) {
        this.f194288d = sayHiEditUI;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (4 != i16 && 66 != keyEvent.getAction()) {
            return false;
        }
        SayHiEditUI.K6(this.f194288d);
        return true;
    }
}
