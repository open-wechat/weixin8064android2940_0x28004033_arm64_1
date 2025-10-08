package com.tencent.mm.ui.chatting.gallery;

/* loaded from: classes3.dex */
public final class f8 {

    /* renamed from: a, reason: collision with root package name */
    public final int f188912a;

    /* renamed from: b, reason: collision with root package name */
    public final com.tencent.mm.storage.i8 f188913b;

    /* renamed from: c, reason: collision with root package name */
    public final t64.u f188914c;

    public f8(int i16, com.tencent.mm.storage.i8 msg, t64.u uVar, int i17, kotlin.jvm.internal.i iVar) {
        uVar = (i17 & 4) != 0 ? null : uVar;
        kotlin.jvm.internal.o.g(msg, "msg");
        this.f188912a = i16;
        this.f188913b = msg;
        this.f188914c = uVar;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return this.f188912a == f8Var.f188912a && kotlin.jvm.internal.o.b(this.f188913b, f8Var.f188913b) && kotlin.jvm.internal.o.b(this.f188914c, f8Var.f188914c);
    }

    public int hashCode() {
        int iHashCode = ((Integer.hashCode(this.f188912a) * 31) + this.f188913b.hashCode()) * 31;
        t64.u uVar = this.f188914c;
        return iHashCode + (uVar == null ? 0 : uVar.hashCode());
    }

    public String toString() {
        return "VideoItem(position=" + this.f188912a + ", msg=" + this.f188913b + ", downloader=" + this.f188914c + ')';
    }
}
