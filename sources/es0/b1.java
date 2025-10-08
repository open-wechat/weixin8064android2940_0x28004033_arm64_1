package es0;

import j1.d5;
import java.util.LinkedHashMap;
import java.util.Map;

/* loaded from: classes6.dex */
public final class b1 {

    /* renamed from: a, reason: collision with root package name */
    public final d5 f223350a;

    /* renamed from: b, reason: collision with root package name */
    public final d5 f223351b;

    /* renamed from: c, reason: collision with root package name */
    public final di5.l f223352c;

    /* renamed from: d, reason: collision with root package name */
    public final d5 f223353d;

    /* renamed from: e, reason: collision with root package name */
    public final d5 f223354e;

    /* renamed from: f, reason: collision with root package name */
    public final di5.a f223355f;

    /* renamed from: g, reason: collision with root package name */
    public final di5.p f223356g;

    /* renamed from: h, reason: collision with root package name */
    public final di5.p f223357h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f223358i;

    /* renamed from: j, reason: collision with root package name */
    public final c f223359j;

    /* renamed from: k, reason: collision with root package name */
    public final Map f223360k;

    /* renamed from: l, reason: collision with root package name */
    public di5.l f223361l;

    public b1(d5 musicInfoListState, d5 musicInfoState, di5.l selectMusic, d5 musicMutedState, d5 originMutedState, di5.a currentLyricInfoGetter, di5.p setMovieOption, di5.p switchMovieOption, boolean z16, c cVar, int i16, kotlin.jvm.internal.i iVar) {
        z16 = (i16 & 256) != 0 ? true : z16;
        cVar = (i16 & 512) != 0 ? null : cVar;
        kotlin.jvm.internal.o.g(musicInfoListState, "musicInfoListState");
        kotlin.jvm.internal.o.g(musicInfoState, "musicInfoState");
        kotlin.jvm.internal.o.g(selectMusic, "selectMusic");
        kotlin.jvm.internal.o.g(musicMutedState, "musicMutedState");
        kotlin.jvm.internal.o.g(originMutedState, "originMutedState");
        kotlin.jvm.internal.o.g(currentLyricInfoGetter, "currentLyricInfoGetter");
        kotlin.jvm.internal.o.g(setMovieOption, "setMovieOption");
        kotlin.jvm.internal.o.g(switchMovieOption, "switchMovieOption");
        this.f223350a = musicInfoListState;
        this.f223351b = musicInfoState;
        this.f223352c = selectMusic;
        this.f223353d = musicMutedState;
        this.f223354e = originMutedState;
        this.f223355f = currentLyricInfoGetter;
        this.f223356g = setMovieOption;
        this.f223357h = switchMovieOption;
        this.f223358i = z16;
        this.f223359j = cVar;
        this.f223360k = new LinkedHashMap();
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        return kotlin.jvm.internal.o.b(this.f223350a, b1Var.f223350a) && kotlin.jvm.internal.o.b(this.f223351b, b1Var.f223351b) && kotlin.jvm.internal.o.b(this.f223352c, b1Var.f223352c) && kotlin.jvm.internal.o.b(this.f223353d, b1Var.f223353d) && kotlin.jvm.internal.o.b(this.f223354e, b1Var.f223354e) && kotlin.jvm.internal.o.b(this.f223355f, b1Var.f223355f) && kotlin.jvm.internal.o.b(this.f223356g, b1Var.f223356g) && kotlin.jvm.internal.o.b(this.f223357h, b1Var.f223357h) && this.f223358i == b1Var.f223358i && kotlin.jvm.internal.o.b(this.f223359j, b1Var.f223359j);
    }

    public int hashCode() {
        int iHashCode = ((((((((((((((((this.f223350a.hashCode() * 31) + this.f223351b.hashCode()) * 31) + this.f223352c.hashCode()) * 31) + this.f223353d.hashCode()) * 31) + this.f223354e.hashCode()) * 31) + this.f223355f.hashCode()) * 31) + this.f223356g.hashCode()) * 31) + this.f223357h.hashCode()) * 31) + Boolean.hashCode(this.f223358i)) * 31;
        c cVar = this.f223359j;
        return iHashCode + (cVar == null ? 0 : cVar.hashCode());
    }

    public String toString() {
        return "MusicState(musicInfoListState=" + this.f223350a + ", musicInfoState=" + this.f223351b + ", selectMusic=" + this.f223352c + ", musicMutedState=" + this.f223353d + ", originMutedState=" + this.f223354e + ", currentLyricInfoGetter=" + this.f223355f + ", setMovieOption=" + this.f223356g + ", switchMovieOption=" + this.f223357h + ", showOrigin=" + this.f223358i + ", reporter=" + this.f223359j + ')';
    }
}
