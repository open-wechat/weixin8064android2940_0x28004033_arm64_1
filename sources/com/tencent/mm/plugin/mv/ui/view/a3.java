package com.tencent.mm.plugin.mv.ui.view;

/* loaded from: classes10.dex */
public final class a3 {

    /* renamed from: a, reason: collision with root package name */
    public String f142965a;

    /* renamed from: b, reason: collision with root package name */
    public String f142966b;

    /* renamed from: c, reason: collision with root package name */
    public String f142967c;

    public a3(String songName, String singer, String albumUrl, int i16, kotlin.jvm.internal.i iVar) {
        songName = (i16 & 1) != 0 ? "" : songName;
        singer = (i16 & 2) != 0 ? "" : singer;
        albumUrl = (i16 & 4) != 0 ? "" : albumUrl;
        kotlin.jvm.internal.o.g(songName, "songName");
        kotlin.jvm.internal.o.g(singer, "singer");
        kotlin.jvm.internal.o.g(albumUrl, "albumUrl");
        this.f142965a = songName;
        this.f142966b = singer;
        this.f142967c = albumUrl;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a3)) {
            return false;
        }
        a3 a3Var = (a3) obj;
        return kotlin.jvm.internal.o.b(this.f142965a, a3Var.f142965a) && kotlin.jvm.internal.o.b(this.f142966b, a3Var.f142966b) && kotlin.jvm.internal.o.b(this.f142967c, a3Var.f142967c);
    }

    public int hashCode() {
        return (((this.f142965a.hashCode() * 31) + this.f142966b.hashCode()) * 31) + this.f142967c.hashCode();
    }

    public String toString() {
        return "SongInfo(songName=" + this.f142965a + ", singer=" + this.f142966b + ", albumUrl=" + this.f142967c + ')';
    }
}
