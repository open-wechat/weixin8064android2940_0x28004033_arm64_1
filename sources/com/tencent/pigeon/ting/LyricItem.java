package com.tencent.pigeon.ting;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/ting/LyricItem;", "", "lyric", "", "startTime", "", "(Ljava/lang/String;D)V", "getLyric", "()Ljava/lang/String;", "getStartTime", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class LyricItem {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String lyric;
    private final double startTime;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/LyricItem$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/LyricItem;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LyricItem fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.Double");
            return new LyricItem((String) obj, ((Double) obj2).doubleValue());
        }
    }

    public LyricItem(String lyric, double d16) {
        o.g(lyric, "lyric");
        this.lyric = lyric;
        this.startTime = d16;
    }

    public static /* synthetic */ LyricItem copy$default(LyricItem lyricItem, String str, double d16, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = lyricItem.lyric;
        }
        if ((i16 & 2) != 0) {
            d16 = lyricItem.startTime;
        }
        return lyricItem.copy(str, d16);
    }

    /* renamed from: component1, reason: from getter */
    public final String getLyric() {
        return this.lyric;
    }

    /* renamed from: component2, reason: from getter */
    public final double getStartTime() {
        return this.startTime;
    }

    public final LyricItem copy(String lyric, double startTime) {
        o.g(lyric, "lyric");
        return new LyricItem(lyric, startTime);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LyricItem)) {
            return false;
        }
        LyricItem lyricItem = (LyricItem) other;
        return o.b(this.lyric, lyricItem.lyric) && Double.compare(this.startTime, lyricItem.startTime) == 0;
    }

    public final String getLyric() {
        return this.lyric;
    }

    public final double getStartTime() {
        return this.startTime;
    }

    public int hashCode() {
        return (this.lyric.hashCode() * 31) + Double.hashCode(this.startTime);
    }

    public final List<Object> toList() {
        return c0.i(this.lyric, Double.valueOf(this.startTime));
    }

    public String toString() {
        return "LyricItem(lyric=" + this.lyric + ", startTime=" + this.startTime + ')';
    }
}
