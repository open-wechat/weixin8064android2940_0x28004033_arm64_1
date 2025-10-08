package com.tencent.mm.plugin.textstatus.convert.topic;

import java.util.List;

/* loaded from: classes10.dex */
public final class d extends pb3.a {

    /* renamed from: d, reason: collision with root package name */
    public final c64.c f163360d;

    /* renamed from: e, reason: collision with root package name */
    public final String f163361e;

    /* renamed from: f, reason: collision with root package name */
    public final int f163362f;

    /* renamed from: g, reason: collision with root package name */
    public final b64.f f163363g;

    /* renamed from: h, reason: collision with root package name */
    public final List f163364h;

    public d(c64.c groupItem, String userName, int i16, b64.f fVar, List list, int i17, kotlin.jvm.internal.i iVar) {
        fVar = (i17 & 8) != 0 ? null : fVar;
        list = (i17 & 16) != 0 ? null : list;
        kotlin.jvm.internal.o.g(groupItem, "groupItem");
        kotlin.jvm.internal.o.g(userName, "userName");
        this.f163360d = groupItem;
        this.f163361e = userName;
        this.f163362f = i16;
        this.f163363g = fVar;
        this.f163364h = list;
    }

    @Override // pb3.d
    public boolean N(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        String str = this.f163361e;
        String str2 = other.f163361e;
        return kotlin.jvm.internal.o.b(str, str2) && kotlin.jvm.internal.o.b(str, str2) && this.f163362f == other.f163362f && c64.d.a(this.f163363g, other.f163363g);
    }

    @Override // pb3.a
    public Object clone() {
        return super.clone();
    }

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        d other = (d) obj;
        kotlin.jvm.internal.o.g(other, "other");
        return 0;
    }

    @Override // pb3.a, c75.c
    public int h() {
        return this.f163361e.hashCode();
    }

    @Override // pb3.d
    public String v() {
        return this.f163361e;
    }
}
