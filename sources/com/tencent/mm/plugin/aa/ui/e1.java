package com.tencent.mm.plugin.aa.ui;

import android.view.KeyEvent;
import android.view.View;
import android.widget.TextView;

/* loaded from: classes7.dex */
public class e1 implements TextView.OnEditorActionListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ View.OnClickListener f68428d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ AARemittanceUI f68429e;

    public e1(AARemittanceUI aARemittanceUI, View.OnClickListener onClickListener) {
        this.f68429e = aARemittanceUI;
        this.f68428d = onClickListener;
    }

    @Override // android.widget.TextView.OnEditorActionListener
    public boolean onEditorAction(TextView textView, int i16, KeyEvent keyEvent) {
        if (keyEvent != null && keyEvent.getAction() == 1 && keyEvent.getKeyCode() == 66 && this.f68429e.f68276m.isShown()) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.AARemittanceUI", "click pay", null);
            this.f68428d.onClick(null);
        }
        return true;
    }
}
