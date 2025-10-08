package com.google.protobuf;

import java.io.IOException;

/* loaded from: classes14.dex */
public final class ha {

    /* renamed from: a, reason: collision with root package name */
    public final Appendable f26785a;

    /* renamed from: b, reason: collision with root package name */
    public final StringBuilder f26786b = new StringBuilder();

    /* renamed from: c, reason: collision with root package name */
    public boolean f26787c = false;

    public ha(Appendable appendable, boolean z16, da daVar) {
        this.f26785a = appendable;
    }

    public void a() throws IOException {
        this.f26785a.append("\n");
        this.f26787c = true;
    }

    public void b() {
        StringBuilder sb6 = this.f26786b;
        int length = sb6.length();
        if (length == 0) {
            throw new IllegalArgumentException(" Outdent() without matching Indent().");
        }
        sb6.setLength(length - 2);
    }

    public void c(CharSequence charSequence) throws IOException {
        boolean z16 = this.f26787c;
        Appendable appendable = this.f26785a;
        if (z16) {
            this.f26787c = false;
            appendable.append(this.f26786b);
        }
        appendable.append(charSequence);
    }
}
