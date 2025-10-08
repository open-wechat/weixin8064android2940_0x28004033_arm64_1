package com.tencent.mm.ui.chatting.viewitems;

/* loaded from: classes7.dex */
public class km implements Comparable {

    /* renamed from: d, reason: collision with root package name */
    public int f191672d;

    /* renamed from: e, reason: collision with root package name */
    public int f191673e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f191674f;

    /* renamed from: g, reason: collision with root package name */
    public boolean f191675g;

    /* renamed from: h, reason: collision with root package name */
    public int f191676h;

    /* renamed from: i, reason: collision with root package name */
    public String f191677i;

    @Override // java.lang.Comparable
    public int compareTo(Object obj) {
        km kmVar = (km) obj;
        if (kmVar != null) {
            return this.f191672d - kmVar.f191672d;
        }
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.LineNode", "compareTo fail, should not be null", null);
        return 1;
    }
}
