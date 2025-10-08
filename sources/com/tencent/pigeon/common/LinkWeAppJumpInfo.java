package com.tencent.pigeon.common;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u001b\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 (2\u00020\u0001:\u0001(BY\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\bH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0012J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001d\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0010J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jb\u0010\u001f\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010 J\u0013\u0010!\u001a\u00020\b2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\u000e\u0010%\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010&J\t\u0010'\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u000f\u0010\u0010R\u0015\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\n\n\u0002\u0010\u0013\u001a\u0004\b\u0007\u0010\u0012R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000eR\u0015\u0010\n\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0011\u001a\u0004\b\u0015\u0010\u0010R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u000eR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000e\u00a8\u0006)"}, d2 = {"Lcom/tencent/pigeon/common/LinkWeAppJumpInfo;", "", "appId", "", "pagePath", "appState", "", "isForbidSSignal", "", "shareKey", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "sceneNote", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getAppState", "()Ljava/lang/Long;", "Ljava/lang/Long;", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getPagePath", "getScene", "getSceneNote", "getShareKey", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/Boolean;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/common/LinkWeAppJumpInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class LinkWeAppJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final Long appState;
    private final Boolean isForbidSSignal;
    private final String pagePath;
    private final Long scene;
    private final String sceneNote;
    private final String shareKey;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/common/LinkWeAppJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/common/LinkWeAppJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final LinkWeAppJumpInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            Boolean bool = (Boolean) list.get(3);
            String str3 = (String) list.get(4);
            Object obj2 = list.get(5);
            return new LinkWeAppJumpInfo(str, str2, lValueOf, bool, str3, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(6));
        }
    }

    public LinkWeAppJumpInfo() {
        this(null, null, null, null, null, null, null, 127, null);
    }

    public static /* synthetic */ LinkWeAppJumpInfo copy$default(LinkWeAppJumpInfo linkWeAppJumpInfo, String str, String str2, Long l16, Boolean bool, String str3, Long l17, String str4, int i16, Object obj) {
        if ((i16 & 1) != 0) {
            str = linkWeAppJumpInfo.appId;
        }
        if ((i16 & 2) != 0) {
            str2 = linkWeAppJumpInfo.pagePath;
        }
        String str5 = str2;
        if ((i16 & 4) != 0) {
            l16 = linkWeAppJumpInfo.appState;
        }
        Long l18 = l16;
        if ((i16 & 8) != 0) {
            bool = linkWeAppJumpInfo.isForbidSSignal;
        }
        Boolean bool2 = bool;
        if ((i16 & 16) != 0) {
            str3 = linkWeAppJumpInfo.shareKey;
        }
        String str6 = str3;
        if ((i16 & 32) != 0) {
            l17 = linkWeAppJumpInfo.scene;
        }
        Long l19 = l17;
        if ((i16 & 64) != 0) {
            str4 = linkWeAppJumpInfo.sceneNote;
        }
        return linkWeAppJumpInfo.copy(str, str5, l18, bool2, str6, l19, str4);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getPagePath() {
        return this.pagePath;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getAppState() {
        return this.appState;
    }

    /* renamed from: component4, reason: from getter */
    public final Boolean getIsForbidSSignal() {
        return this.isForbidSSignal;
    }

    /* renamed from: component5, reason: from getter */
    public final String getShareKey() {
        return this.shareKey;
    }

    /* renamed from: component6, reason: from getter */
    public final Long getScene() {
        return this.scene;
    }

    /* renamed from: component7, reason: from getter */
    public final String getSceneNote() {
        return this.sceneNote;
    }

    public final LinkWeAppJumpInfo copy(String appId, String pagePath, Long appState, Boolean isForbidSSignal, String shareKey, Long l16, String sceneNote) {
        return new LinkWeAppJumpInfo(appId, pagePath, appState, isForbidSSignal, shareKey, l16, sceneNote);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof LinkWeAppJumpInfo)) {
            return false;
        }
        LinkWeAppJumpInfo linkWeAppJumpInfo = (LinkWeAppJumpInfo) other;
        return o.b(this.appId, linkWeAppJumpInfo.appId) && o.b(this.pagePath, linkWeAppJumpInfo.pagePath) && o.b(this.appState, linkWeAppJumpInfo.appState) && o.b(this.isForbidSSignal, linkWeAppJumpInfo.isForbidSSignal) && o.b(this.shareKey, linkWeAppJumpInfo.shareKey) && o.b(this.scene, linkWeAppJumpInfo.scene) && o.b(this.sceneNote, linkWeAppJumpInfo.sceneNote);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final Long getAppState() {
        return this.appState;
    }

    public final String getPagePath() {
        return this.pagePath;
    }

    public final Long getScene() {
        return this.scene;
    }

    public final String getSceneNote() {
        return this.sceneNote;
    }

    public final String getShareKey() {
        return this.shareKey;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.pagePath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.appState;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        Boolean bool = this.isForbidSSignal;
        int iHashCode4 = (iHashCode3 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str3 = this.shareKey;
        int iHashCode5 = (iHashCode4 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l17 = this.scene;
        int iHashCode6 = (iHashCode5 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str4 = this.sceneNote;
        return iHashCode6 + (str4 != null ? str4.hashCode() : 0);
    }

    public final Boolean isForbidSSignal() {
        return this.isForbidSSignal;
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.pagePath, this.appState, this.isForbidSSignal, this.shareKey, this.scene, this.sceneNote);
    }

    public String toString() {
        return "LinkWeAppJumpInfo(appId=" + this.appId + ", pagePath=" + this.pagePath + ", appState=" + this.appState + ", isForbidSSignal=" + this.isForbidSSignal + ", shareKey=" + this.shareKey + ", scene=" + this.scene + ", sceneNote=" + this.sceneNote + ')';
    }

    public LinkWeAppJumpInfo(String str, String str2, Long l16, Boolean bool, String str3, Long l17, String str4) {
        this.appId = str;
        this.pagePath = str2;
        this.appState = l16;
        this.isForbidSSignal = bool;
        this.shareKey = str3;
        this.scene = l17;
        this.sceneNote = str4;
    }

    public /* synthetic */ LinkWeAppJumpInfo(String str, String str2, Long l16, Boolean bool, String str3, Long l17, String str4, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : bool, (i16 & 16) != 0 ? null : str3, (i16 & 32) != 0 ? null : l17, (i16 & 64) != 0 ? null : str4);
    }
}
