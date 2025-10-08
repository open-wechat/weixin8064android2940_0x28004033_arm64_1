package com.tencent.mm.pluginsdk.ui;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.imageview.WeImageView;

/* loaded from: classes6.dex */
public final class x2 {

    /* renamed from: a, reason: collision with root package name */
    public final Context f181628a;

    /* renamed from: b, reason: collision with root package name */
    public final String f181629b;

    /* renamed from: c, reason: collision with root package name */
    public final String f181630c;

    /* renamed from: d, reason: collision with root package name */
    public final String f181631d;

    /* renamed from: e, reason: collision with root package name */
    public final String f181632e;

    /* renamed from: f, reason: collision with root package name */
    public final String f181633f;

    /* renamed from: g, reason: collision with root package name */
    public final com.tencent.mm.pluginsdk.ui.tools.n3 f181634g;

    /* renamed from: h, reason: collision with root package name */
    public final com.tencent.mm.ui.widget.dialog.o3 f181635h;

    public x2(Context context, String filePath, String fileName, String fileExt, String contextId, String fileMd5, com.tencent.mm.pluginsdk.ui.tools.n3 creater) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(filePath, "filePath");
        kotlin.jvm.internal.o.g(fileName, "fileName");
        kotlin.jvm.internal.o.g(fileExt, "fileExt");
        kotlin.jvm.internal.o.g(contextId, "contextId");
        kotlin.jvm.internal.o.g(fileMd5, "fileMd5");
        kotlin.jvm.internal.o.g(creater, "creater");
        this.f181628a = context;
        this.f181629b = filePath;
        this.f181630c = fileName;
        this.f181631d = fileExt;
        this.f181632e = contextId;
        this.f181633f = fileMd5;
        this.f181634g = creater;
        com.tencent.mm.ui.widget.dialog.o3 o3Var = new com.tencent.mm.ui.widget.dialog.o3(context, 2, 3, false);
        this.f181635h = o3Var;
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.cbb, (ViewGroup) null);
        oj.p0(((TextView) viewInflate.findViewById(R.id.om7)).getPaint());
        o3Var.j(viewInflate);
        String string = com.tencent.mm.pluginsdk.model.g3.p(com.tencent.mm.sdk.platformtools.a3.f181960a) ? context.getResources().getString(R.string.hoi) : context.getResources().getString(R.string.hog);
        kotlin.jvm.internal.o.d(string);
        o3Var.w(string);
        o3Var.v(0);
        View viewInflate2 = LayoutInflater.from(context).inflate(R.layout.biz, (ViewGroup) null);
        ((WeImageView) viewInflate2.findViewById(R.id.hlr)).setOnClickListener(new v2(this));
        o3Var.r(viewInflate2);
        o3Var.F = new w2(this);
    }
}
