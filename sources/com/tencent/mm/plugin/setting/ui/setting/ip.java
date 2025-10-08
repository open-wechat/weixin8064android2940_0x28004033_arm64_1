package com.tencent.mm.plugin.setting.ui.setting;

import android.widget.LinearLayout;

/* loaded from: classes8.dex */
public class ip {

    /* renamed from: a, reason: collision with root package name */
    public LinearLayout f151680a;

    /* renamed from: b, reason: collision with root package name */
    public LinearLayout f151681b;

    /* renamed from: c, reason: collision with root package name */
    public LinearLayout f151682c;

    /* renamed from: d, reason: collision with root package name */
    public LinearLayout f151683d;

    /* renamed from: e, reason: collision with root package name */
    public LinearLayout f151684e;

    public void a(String str) {
        if (str.equals("downloading")) {
            this.f151680a.setVisibility(0);
            this.f151681b.setVisibility(8);
            this.f151682c.setVisibility(8);
            this.f151683d.setVisibility(8);
            this.f151684e.setVisibility(8);
            return;
        }
        if (str.equals("downloaded")) {
            this.f151680a.setVisibility(8);
            this.f151681b.setVisibility(0);
            this.f151682c.setVisibility(8);
            this.f151683d.setVisibility(8);
            this.f151684e.setVisibility(8);
            return;
        }
        if (str.equals("undownloaded")) {
            this.f151680a.setVisibility(8);
            this.f151681b.setVisibility(8);
            this.f151682c.setVisibility(0);
            this.f151683d.setVisibility(8);
            this.f151684e.setVisibility(8);
            return;
        }
        if (str.equals("using")) {
            this.f151680a.setVisibility(8);
            this.f151681b.setVisibility(8);
            this.f151682c.setVisibility(8);
            this.f151683d.setVisibility(0);
            this.f151684e.setVisibility(8);
            return;
        }
        if (str.equals("canceling")) {
            this.f151680a.setVisibility(8);
            this.f151681b.setVisibility(8);
            this.f151682c.setVisibility(8);
            this.f151683d.setVisibility(8);
            this.f151684e.setVisibility(0);
        }
    }
}
