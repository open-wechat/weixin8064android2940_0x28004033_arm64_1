package com.tencent.pigeon.ting;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0012\n\u0002\b\u0010\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003JA\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000b\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/ting/ThirdAppInfo;", "", "appId", "", TPReportKeys.PlayerStep.PLAYER_TRACK_NAME, "iconUrl", "iconData", "", "grayIconData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;[B[B)V", "getAppId", "()Ljava/lang/String;", "getGrayIconData", "()[B", "getIconData", "getIconUrl", "getName", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes9.dex */
public final /* data */ class ThirdAppInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final byte[] grayIconData;
    private final byte[] iconData;
    private final String iconUrl;
    private final String name;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/ting/ThirdAppInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/ting/ThirdAppInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final ThirdAppInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            Object obj = list.get(0);
            o.e(obj, "null cannot be cast to non-null type kotlin.String");
            String str = (String) obj;
            Object obj2 = list.get(1);
            o.e(obj2, "null cannot be cast to non-null type kotlin.String");
            return new ThirdAppInfo(str, (String) obj2, (String) list.get(2), (byte[]) list.get(3), (byte[]) list.get(4));
        }
    }

    public ThirdAppInfo(String appId, String name, String str, byte[] bArr, byte[] bArr2) {
        o.g(appId, "appId");
        o.g(name, "name");
        this.appId = appId;
        this.name = name;
        this.iconUrl = str;
        this.iconData = bArr;
        this.grayIconData = bArr2;
    }

    public static /* synthetic */ ThirdAppInfo copy$default(ThirdAppInfo thirdAppInfo, String str, String str2, String str3, byte[] bArr, byte[] bArr2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = thirdAppInfo.appId;
        }
        if ((i16 & 2) != 0) {
            str2 = thirdAppInfo.name;
        }
        String str4 = str2;
        if ((i16 & 4) != 0) {
            str3 = thirdAppInfo.iconUrl;
        }
        String str5 = str3;
        if ((i16 & 8) != 0) {
            bArr = thirdAppInfo.iconData;
        }
        byte[] bArr3 = bArr;
        if ((i16 & 16) != 0) {
            bArr2 = thirdAppInfo.grayIconData;
        }
        return thirdAppInfo.copy(str, str4, str5, bArr3, bArr2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getName() {
        return this.name;
    }

    /* renamed from: component3, reason: from getter */
    public final String getIconUrl() {
        return this.iconUrl;
    }

    /* renamed from: component4, reason: from getter */
    public final byte[] getIconData() {
        return this.iconData;
    }

    /* renamed from: component5, reason: from getter */
    public final byte[] getGrayIconData() {
        return this.grayIconData;
    }

    public final ThirdAppInfo copy(String appId, String name, String iconUrl, byte[] iconData, byte[] grayIconData) {
        o.g(appId, "appId");
        o.g(name, "name");
        return new ThirdAppInfo(appId, name, iconUrl, iconData, grayIconData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ThirdAppInfo)) {
            return false;
        }
        ThirdAppInfo thirdAppInfo = (ThirdAppInfo) other;
        return o.b(this.appId, thirdAppInfo.appId) && o.b(this.name, thirdAppInfo.name) && o.b(this.iconUrl, thirdAppInfo.iconUrl) && o.b(this.iconData, thirdAppInfo.iconData) && o.b(this.grayIconData, thirdAppInfo.grayIconData);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final byte[] getGrayIconData() {
        return this.grayIconData;
    }

    public final byte[] getIconData() {
        return this.iconData;
    }

    public final String getIconUrl() {
        return this.iconUrl;
    }

    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        int iHashCode = ((this.appId.hashCode() * 31) + this.name.hashCode()) * 31;
        String str = this.iconUrl;
        int iHashCode2 = (iHashCode + (str == null ? 0 : str.hashCode())) * 31;
        byte[] bArr = this.iconData;
        int iHashCode3 = (iHashCode2 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        byte[] bArr2 = this.grayIconData;
        return iHashCode3 + (bArr2 != null ? Arrays.hashCode(bArr2) : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.name, this.iconUrl, this.iconData, this.grayIconData);
    }

    public String toString() {
        return "ThirdAppInfo(appId=" + this.appId + ", name=" + this.name + ", iconUrl=" + this.iconUrl + ", iconData=" + Arrays.toString(this.iconData) + ", grayIconData=" + Arrays.toString(this.grayIconData) + ')';
    }

    public /* synthetic */ ThirdAppInfo(String str, String str2, String str3, byte[] bArr, byte[] bArr2, int i16, i iVar) {
        this(str, str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : bArr, (i16 & 16) != 0 ? null : bArr2);
    }
}
