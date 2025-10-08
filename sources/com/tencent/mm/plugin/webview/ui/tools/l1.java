package com.tencent.mm.plugin.webview.ui.tools;

import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;

/* loaded from: classes8.dex */
public class l1 extends androidx.recyclerview.widget.h3 {

    /* renamed from: d, reason: collision with root package name */
    public final View f175567d;

    /* renamed from: e, reason: collision with root package name */
    public final TextView f175568e;

    /* renamed from: f, reason: collision with root package name */
    public final TextView f175569f;

    /* renamed from: g, reason: collision with root package name */
    public final TextView f175570g;

    public l1(SDKOAuthAppDataUI sDKOAuthAppDataUI, View view) {
        super(view);
        this.f175567d = view;
        this.f175568e = (TextView) view.findViewById(R.id.maj);
        this.f175569f = (TextView) view.findViewById(R.id.mak);
        this.f175570g = (TextView) view.findViewById(R.id.mai);
    }
}
