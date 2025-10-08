package com.tencent.mm.plugin.qqmail.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.LinearLayout;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes6.dex */
public class MailAttachListLinearLayout extends LinearLayout {

    /* renamed from: d, reason: collision with root package name */
    public final Context f145677d;

    /* renamed from: e, reason: collision with root package name */
    public final List f145678e;

    /* renamed from: f, reason: collision with root package name */
    public String f145679f;

    public MailAttachListLinearLayout(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        this.f145678e = new ArrayList();
        this.f145677d = context;
    }

    public void setMailId(String str) {
        this.f145679f = str;
    }
}
