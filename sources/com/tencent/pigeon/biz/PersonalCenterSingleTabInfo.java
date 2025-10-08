package com.tencent.pigeon.biz;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0013\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fB5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\tJ\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000fJ\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J>\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0017J\u0013\u0010\u0018\u001a\u00020\u00052\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\u000e\u0010\u001c\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u001dJ\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\n\n\u0002\u0010\u0010\u001a\u0004\b\u0004\u0010\u000fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000e\u00a8\u0006 "}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterSingleTabInfo;", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "", "isSetting", "", "cellName", "", "h5Url", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;)V", "getCellName", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getH5Url", "()Ljava/lang/String;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getTitle", "component1", "component2", "component3", "component4", "copy", "(Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz/PersonalCenterSingleTabInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class PersonalCenterSingleTabInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long cellName;
    private final String h5Url;
    private final Boolean isSetting;
    private final String title;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterSingleTabInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/PersonalCenterSingleTabInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PersonalCenterSingleTabInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            Boolean bool = (Boolean) list.get(1);
            Object obj = list.get(2);
            return new PersonalCenterSingleTabInfo(str, bool, obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj, (String) list.get(3));
        }
    }

    public PersonalCenterSingleTabInfo() {
        this(null, null, null, null, 15, null);
    }

    public static /* synthetic */ PersonalCenterSingleTabInfo copy$default(PersonalCenterSingleTabInfo personalCenterSingleTabInfo, String str, Boolean bool, Long l16, String str2, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = personalCenterSingleTabInfo.title;
        }
        if ((i16 & 2) != 0) {
            bool = personalCenterSingleTabInfo.isSetting;
        }
        if ((i16 & 4) != 0) {
            l16 = personalCenterSingleTabInfo.cellName;
        }
        if ((i16 & 8) != 0) {
            str2 = personalCenterSingleTabInfo.h5Url;
        }
        return personalCenterSingleTabInfo.copy(str, bool, l16, str2);
    }

    /* renamed from: component1, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component2, reason: from getter */
    public final Boolean getIsSetting() {
        return this.isSetting;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getCellName() {
        return this.cellName;
    }

    /* renamed from: component4, reason: from getter */
    public final String getH5Url() {
        return this.h5Url;
    }

    public final PersonalCenterSingleTabInfo copy(String title, Boolean isSetting, Long cellName, String h5Url) {
        return new PersonalCenterSingleTabInfo(title, isSetting, cellName, h5Url);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalCenterSingleTabInfo)) {
            return false;
        }
        PersonalCenterSingleTabInfo personalCenterSingleTabInfo = (PersonalCenterSingleTabInfo) other;
        return o.b(this.title, personalCenterSingleTabInfo.title) && o.b(this.isSetting, personalCenterSingleTabInfo.isSetting) && o.b(this.cellName, personalCenterSingleTabInfo.cellName) && o.b(this.h5Url, personalCenterSingleTabInfo.h5Url);
    }

    public final Long getCellName() {
        return this.cellName;
    }

    public final String getH5Url() {
        return this.h5Url;
    }

    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        String str = this.title;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        Boolean bool = this.isSetting;
        int iHashCode2 = (iHashCode + (bool == null ? 0 : bool.hashCode())) * 31;
        Long l16 = this.cellName;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str2 = this.h5Url;
        return iHashCode3 + (str2 != null ? str2.hashCode() : 0);
    }

    public final Boolean isSetting() {
        return this.isSetting;
    }

    public final List<Object> toList() {
        return c0.i(this.title, this.isSetting, this.cellName, this.h5Url);
    }

    public String toString() {
        return "PersonalCenterSingleTabInfo(title=" + this.title + ", isSetting=" + this.isSetting + ", cellName=" + this.cellName + ", h5Url=" + this.h5Url + ')';
    }

    public PersonalCenterSingleTabInfo(String str, Boolean bool, Long l16, String str2) {
        this.title = str;
        this.isSetting = bool;
        this.cellName = l16;
        this.h5Url = str2;
    }

    public /* synthetic */ PersonalCenterSingleTabInfo(String str, Boolean bool, Long l16, String str2, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : bool, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : str2);
    }
}
