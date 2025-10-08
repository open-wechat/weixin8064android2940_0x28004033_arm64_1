package com.tencent.pigeon.ting;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0016\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 #2\u00020\u0001:\u0001#BA\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u0018\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JJ\u0010\u001a\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u001bJ\u0013\u0010\u001c\u001a\u00020\b2\b\u0010\u001d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001e\u001a\u00020\u001fH\u00d6\u0001J\u000e\u0010 \u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010!J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0010\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0014\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006$"}, d2 = {"Lcom/tencent/pigeon/ting/TingItemExt;", "", "extInfo", "", "playIndex", "", "fromScene", "withFloatBall", "", "singerCategoryId", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)V", "getExtInfo", "()Ljava/lang/String;", "getFromScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPlayIndex", "getSingerCategoryId", "getWithFloatBall", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;)Lcom/tencent/pigeon/ting/TingItemExt;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class TingItemExt {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String extInfo;
    private final Long fromScene;
    private final Long playIndex;
    private final String singerCategoryId;
    private final Boolean withFloatBall;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/TingItemExt$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/TingItemExt;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final TingItemExt fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Object obj2 = list.get(2);
            return new TingItemExt(str, lValueOf, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (Boolean) list.get(3), (String) list.get(4));
        }
    }

    public TingItemExt() {
        this(null, null, null, null, null, 31, null);
    }

    public static /* synthetic */ TingItemExt copy$default(TingItemExt tingItemExt, String str, Long l16, Long l17, Boolean bool, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = tingItemExt.extInfo;
        }
        if ((i16 & 2) != 0) {
            l16 = tingItemExt.playIndex;
        }
        Long l18 = l16;
        if ((i16 & 4) != 0) {
            l17 = tingItemExt.fromScene;
        }
        Long l19 = l17;
        if ((i16 & 8) != 0) {
            bool = tingItemExt.withFloatBall;
        }
        Boolean bool2 = bool;
        if ((i16 & 16) != 0) {
            str2 = tingItemExt.singerCategoryId;
        }
        return tingItemExt.copy(str, l18, l19, bool2, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getExtInfo() {
        return this.extInfo;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getPlayIndex() {
        return this.playIndex;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getFromScene() {
        return this.fromScene;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getWithFloatBall() {
        return this.withFloatBall;
    }

    /* renamed from: component5, reason: from getter */
    public final String getSingerCategoryId() {
        return this.singerCategoryId;
    }

    public final TingItemExt copy(String extInfo, Long playIndex, Long fromScene, Boolean withFloatBall, String singerCategoryId) {
        return new TingItemExt(extInfo, playIndex, fromScene, withFloatBall, singerCategoryId);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TingItemExt)) {
            return false;
        }
        TingItemExt tingItemExt = (TingItemExt) other;
        return o.b(this.extInfo, tingItemExt.extInfo) && o.b(this.playIndex, tingItemExt.playIndex) && o.b(this.fromScene, tingItemExt.fromScene) && o.b(this.withFloatBall, tingItemExt.withFloatBall) && o.b(this.singerCategoryId, tingItemExt.singerCategoryId);
    }

    public final String getExtInfo() {
        return this.extInfo;
    }

    public final Long getFromScene() {
        return this.fromScene;
    }

    public final Long getPlayIndex() {
        return this.playIndex;
    }

    public final String getSingerCategoryId() {
        return this.singerCategoryId;
    }

    public final Boolean getWithFloatBall() {
        return this.withFloatBall;
    }

    public int hashCode() {
        String str = this.extInfo;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.playIndex;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        Long l17 = this.fromScene;
        int iHashCode3 = (iHashCode2 + (l17 == null ? 0 : l17.hashCode())) * 31;
        Boolean bool = this.withFloatBall;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str2 = this.singerCategoryId;
        return iHashCode4 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.extInfo, this.playIndex, this.fromScene, this.withFloatBall, this.singerCategoryId);
    }

    public String toString() {
        return "TingItemExt(extInfo=" + this.extInfo + ", playIndex=" + this.playIndex + ", fromScene=" + this.fromScene + ", withFloatBall=" + this.withFloatBall + ", singerCategoryId=" + this.singerCategoryId + ')';
    }

    public TingItemExt(String str, Long l16, Long l17, Boolean bool, String str2) {
        this.extInfo = str;
        this.playIndex = l16;
        this.fromScene = l17;
        this.withFloatBall = bool;
        this.singerCategoryId = str2;
    }

    public /* synthetic */ TingItemExt(String str, Long l16, Long l17, Boolean bool, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : l17, (i16 & 8) != 0 ? null : bool, (i16 & 16) != 0 ? null : str2);
    }
}
