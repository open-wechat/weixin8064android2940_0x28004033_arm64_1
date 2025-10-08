package com.tencent.pigeon.ting;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u00192\u00020\u0001:\u0001\u0019B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\u000e\u0010\u0016\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0017J\t\u0010\u0018\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u001a"}, d2 = {"Lcom/tencent/pigeon/ting/SelectLocalPhotoResult;", "", "ret", "", "msg", "", ConstantsKinda.INTENT_LITEAPP_PATH, "(JLjava/lang/String;Ljava/lang/String;)V", "getMsg", "()Ljava/lang/String;", "getPath", "getRet", "()J", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class SelectLocalPhotoResult {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String msg;
    private final String path;
    private final long ret;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/SelectLocalPhotoResult$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/SelectLocalPhotoResult;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final SelectLocalPhotoResult fromList(List<? extends Object> list) {
            long jLongValue;
            o.g(list, "list");
            Object obj = list.get(0);
            if (obj instanceof Integer) {
                jLongValue = ((Number) obj).intValue();
            } else {
                o.e(obj, "null cannot be cast to non-null type kotlin.Long");
                jLongValue = ((Long) obj).longValue();
            }
            return new SelectLocalPhotoResult(jLongValue, (String) list.get(1), (String) list.get(2));
        }
    }

    public SelectLocalPhotoResult(long j16, String str, String str2) {
        this.ret = j16;
        this.msg = str;
        this.path = str2;
    }

    public static /* synthetic */ SelectLocalPhotoResult copy$default(SelectLocalPhotoResult selectLocalPhotoResult, long j16, String str, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            j16 = selectLocalPhotoResult.ret;
        }
        if ((i16 & 2) != 0) {
            str = selectLocalPhotoResult.msg;
        }
        if ((i16 & 4) != 0) {
            str2 = selectLocalPhotoResult.path;
        }
        return selectLocalPhotoResult.copy(j16, str, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final long getRet() {
        return this.ret;
    }

    /* renamed from: component2, reason: from getter */
    public final String getMsg() {
        return this.msg;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final SelectLocalPhotoResult copy(long ret, String msg, String path) {
        return new SelectLocalPhotoResult(ret, msg, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SelectLocalPhotoResult)) {
            return false;
        }
        SelectLocalPhotoResult selectLocalPhotoResult = (SelectLocalPhotoResult) other;
        return this.ret == selectLocalPhotoResult.ret && o.b(this.msg, selectLocalPhotoResult.msg) && o.b(this.path, selectLocalPhotoResult.path);
    }

    public final String getMsg() {
        return this.msg;
    }

    public final String getPath() {
        return this.path;
    }

    public final long getRet() {
        return this.ret;
    }

    public int hashCode() {
        int iHashCode = Long.hashCode(this.ret) * 31;
        String str = this.msg;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        String str2 = this.path;
        return iHashCode2 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(Long.valueOf(this.ret), this.msg, this.path);
    }

    public String toString() {
        return "SelectLocalPhotoResult(ret=" + this.ret + ", msg=" + this.msg + ", path=" + this.path + ')';
    }

    public /* synthetic */ SelectLocalPhotoResult(long j16, String str, String str2, int i16, i iVar) {
        this(j16, (i16 & 2) != 0 ? null : str, (i16 & 4) != 0 ? null : str2);
    }
}
