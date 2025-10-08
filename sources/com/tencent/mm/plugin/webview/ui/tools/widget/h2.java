package com.tencent.mm.plugin.webview.ui.tools.widget;

import android.content.DialogInterface;

/* loaded from: classes6.dex */
public class h2 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ com.tencent.xweb.z f177080d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ o2 f177081e;

    public h2(o2 o2Var, com.tencent.xweb.z zVar) {
        this.f177081e = o2Var;
        this.f177080d = zVar;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f177080d.a();
        if (dialogInterface != null) {
            dialogInterface.dismiss();
        }
        this.f177081e.s();
    }
}
