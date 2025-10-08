package com.tencent.mm.plugin.finder.view;

/* loaded from: classes9.dex */
public final class mh implements oj0.a {

    /* renamed from: a */
    public final /* synthetic */ String f124639a;

    /* renamed from: b */
    public final /* synthetic */ FinderRedDotTextView f124640b;

    /* renamed from: c */
    public final /* synthetic */ int f124641c;

    public mh(String str, FinderRedDotTextView finderRedDotTextView, int i16) {
        this.f124639a = str;
        this.f124640b = finderRedDotTextView;
        this.f124641c = i16;
    }

    @Override // oj0.a
    public final void a(boolean z16, Object[] objArr) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.RedDotTextView", "setImageDownloadListener iconUrl:" + this.f124639a + " success\uff1a" + z16, null);
        ah0.v.V(new lh(z16, this.f124640b, this.f124641c));
    }
}
