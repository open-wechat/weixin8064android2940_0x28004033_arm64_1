package com.tencent.mm.ui.chatting.component;

/* loaded from: classes3.dex */
public final class gd implements c75.c {

    /* renamed from: d, reason: collision with root package name */
    public final int f187432d;

    /* renamed from: e, reason: collision with root package name */
    public final int f187433e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f187434f;

    public gd(int i16, int i17, boolean z16, int i18, kotlin.jvm.internal.i iVar) {
        z16 = (i18 & 4) != 0 ? false : z16;
        this.f187432d = i16;
        this.f187433e = i17;
        this.f187434f = z16;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof gd)) {
            return false;
        }
        gd gdVar = (gd) obj;
        return this.f187432d == gdVar.f187432d && this.f187433e == gdVar.f187433e && this.f187434f == gdVar.f187434f;
    }

    @Override // c75.c
    public long getItemId() {
        return this.f187432d;
    }

    @Override // c75.c
    public int h() {
        return 0;
    }

    public int hashCode() {
        return (((Integer.hashCode(this.f187432d) * 31) + Integer.hashCode(this.f187433e)) * 31) + Boolean.hashCode(this.f187434f);
    }

    public String toString() {
        return "LangItemData(lanId=" + this.f187432d + ", lanStringRes=" + this.f187433e + ", isSelect=" + this.f187434f + ')';
    }
}
