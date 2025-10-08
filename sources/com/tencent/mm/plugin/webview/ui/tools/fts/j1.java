package com.tencent.mm.plugin.webview.ui.tools.fts;

/* loaded from: classes13.dex */
public class j1 implements q35.w {

    /* renamed from: d, reason: collision with root package name */
    public String f174441d;

    /* renamed from: e, reason: collision with root package name */
    public int f174442e;

    /* renamed from: f, reason: collision with root package name */
    public String f174443f;

    public j1(FTSBaseWebViewUI fTSBaseWebViewUI) {
    }

    @Override // q35.w
    public String Y0() {
        return this.f174441d;
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        if (obj == null || !(obj instanceof j1)) {
            return -1;
        }
        return this.f174441d.compareTo(((j1) obj).f174441d);
    }
}
