package com.tencent.pigeon.biz_base;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0011\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000  2\u00020\u0001:\u0001 B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00192\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\u000e\u0010\u001d\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001eJ\t\u0010\u001f\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000bR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006!"}, d2 = {"Lcom/tencent/pigeon/biz_base/WeApp_Data;", "", "appid", "", "version_type", "", "data_buffer", "", ConstantsKinda.INTENT_LITEAPP_PATH, "(Ljava/lang/String;Ljava/lang/Long;[BLjava/lang/String;)V", "getAppid", "()Ljava/lang/String;", "getData_buffer", "()[B", "getPath", "getVersion_type", "()Ljava/lang/Long;", "Ljava/lang/Long;", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Long;[BLjava/lang/String;)Lcom/tencent/pigeon/biz_base/WeApp_Data;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class WeApp_Data {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appid;
    private final byte[] data_buffer;
    private final String path;
    private final Long version_type;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/WeApp_Data$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/WeApp_Data;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final WeApp_Data fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Object obj = list.get(1);
            return new WeApp_Data(str, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (byte[]) list.get(2), (String) list.get(3));
        }
    }

    public WeApp_Data() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ WeApp_Data copy$default(WeApp_Data weApp_Data, String str, Long l16, byte[] bArr, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = weApp_Data.appid;
        }
        if ((i16 & 2) != 0) {
            l16 = weApp_Data.version_type;
        }
        if ((i16 & 4) != 0) {
            bArr = weApp_Data.data_buffer;
        }
        if ((i16 & 8) != 0) {
            str2 = weApp_Data.path;
        }
        return weApp_Data.copy(str, l16, bArr, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppid() {
        return this.appid;
    }

    /* renamed from: component2, reason: from getter */
    public final Long getVersion_type() {
        return this.version_type;
    }

    /* renamed from: component3, reason: from getter */
    public final byte[] getData_buffer() {
        return this.data_buffer;
    }

    /* renamed from: component4, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    public final WeApp_Data copy(String appid, Long version_type, byte[] data_buffer, String path) {
        return new WeApp_Data(appid, version_type, data_buffer, path);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WeApp_Data)) {
            return false;
        }
        WeApp_Data weApp_Data = (WeApp_Data) other;
        return o.b(this.appid, weApp_Data.appid) && o.b(this.version_type, weApp_Data.version_type) && o.b(this.data_buffer, weApp_Data.data_buffer) && o.b(this.path, weApp_Data.path);
    }

    public final String getAppid() {
        return this.appid;
    }

    public final byte[] getData_buffer() {
        return this.data_buffer;
    }

    public final String getPath() {
        return this.path;
    }

    public final Long getVersion_type() {
        return this.version_type;
    }

    public int hashCode() {
        String str = this.appid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Long l16 = this.version_type;
        int iHashCode2 = (iHashCode + (l16 == null ? 0 : l16.hashCode())) * 31;
        byte[] bArr = this.data_buffer;
        int iHashCode3 = (iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        String str2 = this.path;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.appid, this.version_type, this.data_buffer, this.path);
    }

    public String toString() {
        return "WeApp_Data(appid=" + this.appid + ", version_type=" + this.version_type + ", data_buffer=" + Arrays.toString(this.data_buffer) + ", path=" + this.path + ')';
    }

    public WeApp_Data(String str, Long l16, byte[] bArr, String str2) {
        this.appid = str;
        this.version_type = l16;
        this.data_buffer = bArr;
        this.path = str2;
    }

    public /* synthetic */ WeApp_Data(String str, Long l16, byte[] bArr, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : l16, (i16 & 4) != 0 ? null : bArr, (i16 & 8) != 0 ? null : str2);
    }
}
