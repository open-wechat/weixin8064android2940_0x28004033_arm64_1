package com.tencent.pigeon.mm_foundation;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.pigeon.mm_foundation.ImageLoadPerformanceInfo;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00162\u00020\u0001:\u0001\u0016B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\u000e\u0010\u0013\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0014J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0017"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/AvatarInfo;", "", ConstantsKinda.INTENT_LITEAPP_PATH, "", "loadInfo", "Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;", "(Ljava/lang/String;Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;)V", "getLoadInfo", "()Lcom/tencent/pigeon/mm_foundation/ImageLoadPerformanceInfo;", "getPath", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class AvatarInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final ImageLoadPerformanceInfo loadInfo;
    private final String path;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/mm_foundation/AvatarInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/mm_foundation/AvatarInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final AvatarInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            ImageLoadPerformanceInfo.Companion companion = ImageLoadPerformanceInfo.INSTANCE;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.collections.List<kotlin.Any?>");
            return new AvatarInfo((String) obj, companion.fromList((List) obj2));
        }
    }

    public AvatarInfo(String path, ImageLoadPerformanceInfo loadInfo) {
        o.g(path, "path");
        o.g(loadInfo, "loadInfo");
        this.path = path;
        this.loadInfo = loadInfo;
    }

    public static /* synthetic */ AvatarInfo copy$default(AvatarInfo avatarInfo, String str, ImageLoadPerformanceInfo imageLoadPerformanceInfo, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = avatarInfo.path;
        }
        if ((i16 & 2) != 0) {
            imageLoadPerformanceInfo = avatarInfo.loadInfo;
        }
        return avatarInfo.copy(str, imageLoadPerformanceInfo);
    }

    /* renamed from: component1, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component2, reason: from getter */
    public final ImageLoadPerformanceInfo getLoadInfo() {
        return this.loadInfo;
    }

    public final AvatarInfo copy(String str, ImageLoadPerformanceInfo loadInfo) {
        o.g(str, "path");
        o.g(loadInfo, "loadInfo");
        return new AvatarInfo(str, loadInfo);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AvatarInfo)) {
            return false;
        }
        AvatarInfo avatarInfo = (AvatarInfo) other;
        return o.b(this.path, avatarInfo.path) && o.b(this.loadInfo, avatarInfo.loadInfo);
    }

    public final ImageLoadPerformanceInfo getLoadInfo() {
        return this.loadInfo;
    }

    public final String getPath() {
        return this.path;
    }

    public int hashCode() {
        return (this.path.hashCode() * 31) + this.loadInfo.hashCode();
    }

    public final List<Object> toList() {
        return c0.i(this.path, this.loadInfo.toList());
    }

    public String toString() {
        return "AvatarInfo(path=" + this.path + ", loadInfo=" + this.loadInfo + ')';
    }
}
