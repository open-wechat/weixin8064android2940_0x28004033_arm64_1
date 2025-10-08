package com.tencent.mm.plugin.finder.feed.ui;

/* loaded from: classes2.dex */
public final class k6 implements q35.w {

    /* renamed from: d */
    public final sf2.f5 f104472d;

    public k6(sf2.f5 topic) {
        kotlin.jvm.internal.o.g(topic, "topic");
        this.f104472d = topic;
    }

    @Override // q35.w
    public String Y0() {
        String string = this.f104472d.f355352d.getString(0);
        if (string == null) {
            string = "";
        }
        return "#".concat(string);
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        return 0;
    }
}
