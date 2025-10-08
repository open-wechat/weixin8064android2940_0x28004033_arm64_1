package com.tencent.mm.ui.chatting.viewitems;

import android.widget.TextView;

/* loaded from: classes7.dex */
public class nn implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ TextView f191902d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f191903e;

    public nn(TextView textView, String str) {
        this.f191902d = textView;
        this.f191903e = str;
    }

    @Override // java.lang.Runnable
    public void run() {
        TextView textView = this.f191902d;
        if (textView.getPaint().measureText(this.f191903e) > (textView.getMeasuredWidth() - textView.getPaddingLeft()) - textView.getPaddingRight()) {
            textView.setMinLines(2);
        } else {
            textView.setMinLines(0);
        }
    }
}
