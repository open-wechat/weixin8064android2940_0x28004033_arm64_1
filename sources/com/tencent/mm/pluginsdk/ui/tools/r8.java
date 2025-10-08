package com.tencent.mm.pluginsdk.ui.tools;

/* loaded from: classes6.dex */
public class r8 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ u8 f181410d;

    public r8(u8 u8Var) {
        this.f181410d = u8Var;
    }

    @Override // java.lang.Runnable
    public void run() {
        this.f181410d.evaluateJavascript("javascript:var edw_iframe = document.getElementById('_edw_iframe_');if (edw_iframe === null) {edw_iframe = document.createElement('iframe');edw_iframe.id = '_edw_iframe_';edw_iframe.style.display = 'none';document.documentElement.appendChild(edw_iframe);}", null);
    }
}
