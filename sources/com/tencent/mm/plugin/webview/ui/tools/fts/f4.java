package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class f4 implements q35.w {

    /* renamed from: d, reason: collision with root package name */
    public String f174392d;

    /* renamed from: e, reason: collision with root package name */
    public int f174393e;

    /* renamed from: f, reason: collision with root package name */
    public String f174394f;

    public f4(FTSWeAppBaseWebViewUI fTSWeAppBaseWebViewUI) {
    }

    @Override // q35.w
    public String Y0() {
        return this.f174392d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null || !(obj instanceof f4)) {
            return -1;
        }
        return this.f174392d.compareTo(((f4) obj).f174392d);
    }
}
