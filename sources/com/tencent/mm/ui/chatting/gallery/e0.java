package com.tencent.mm.ui.chatting.gallery;

import android.widget.TextView;

/* loaded from: classes.dex */
public final class e0 implements f0 {

    /* renamed from: a, reason: collision with root package name */
    public final TextView f188868a;

    /* renamed from: b, reason: collision with root package name */
    public final CharSequence f188869b;

    /* renamed from: c, reason: collision with root package name */
    public final CharSequence f188870c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f188871d;

    /* renamed from: e, reason: collision with root package name */
    public final int f188872e;

    /* renamed from: f, reason: collision with root package name */
    public final int f188873f;

    public e0(TextView tv5, CharSequence longText, CharSequence shortText, boolean z16, int i16, int i17) {
        kotlin.jvm.internal.o.g(tv5, "tv");
        kotlin.jvm.internal.o.g(longText, "longText");
        kotlin.jvm.internal.o.g(shortText, "shortText");
        this.f188868a = tv5;
        this.f188869b = longText;
        this.f188870c = shortText;
        this.f188871d = z16;
        this.f188872e = i16;
        this.f188873f = i17;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int a() {
        this.f188868a.setText(this.f188870c);
        return getMinWidth();
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getMinWidth() {
        if (this.f188871d) {
            return ((int) this.f188868a.getPaint().measureText(this.f188870c.toString())) + this.f188872e;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getPriority() {
        return this.f188873f;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int getWidth() {
        if (this.f188871d) {
            return ((int) this.f188868a.getPaint().measureText(this.f188869b.toString())) + this.f188872e;
        }
        return 0;
    }

    @Override // com.tencent.mm.ui.chatting.gallery.f0
    public int reset() {
        this.f188868a.setText(this.f188869b);
        return getWidth();
    }
}
