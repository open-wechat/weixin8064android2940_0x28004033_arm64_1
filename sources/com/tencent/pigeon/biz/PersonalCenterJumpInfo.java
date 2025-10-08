package com.tencent.pigeon.biz;

import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u001e\n\u0002\u0010\b\n\u0002\b\u0004\b\u0086\b\u0018\u0000 .2\u00020\u0001:\u0001.Bm\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t\u0012\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u000fJ\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\"\u001a\u0004\u0018\u00010\tH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010#\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000bH\u00c6\u0003J\u0010\u0010$\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0016J\u000b\u0010%\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003Jv\u0010&\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\t2\u0012\b\u0002\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010'J\u0013\u0010(\u001a\u00020\t2\b\u0010)\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010*\u001a\u00020+H\u00d6\u0001J\u000e\u0010,\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u000bJ\t\u0010-\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u001b\u0010\n\u001a\f\u0012\u0006\u0012\u0004\u0018\u00010\f\u0018\u00010\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0015\u0010\r\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u0015\u0010\u0016R\u0015\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\n\n\u0002\u0010\u001a\u001a\u0004\b\u0018\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010\u0017\u001a\u0004\b\u001b\u0010\u0016R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u0011R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0011\u00a8\u0006/"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterJumpInfo;", "", "appId", "", "enterPath", TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "sceneNote", "requestAcct", "", "imgInfoList", "", "Lcom/tencent/pigeon/biz/PersonalCenterJumpPhotoInfo;", "picFromScene", "wxaData", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)V", "getAppId", "()Ljava/lang/String;", "getEnterPath", "getImgInfoList", "()Ljava/util/List;", "getPicFromScene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getRequestAcct", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getScene", "getSceneNote", "getWxaData", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/util/List;Ljava/lang/Long;Ljava/lang/String;)Lcom/tencent/pigeon/biz/PersonalCenterJumpInfo;", "equals", "other", "hashCode", "", "toList", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes8.dex */
public final /* data */ class PersonalCenterJumpInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String appId;
    private final String enterPath;
    private final List<PersonalCenterJumpPhotoInfo> imgInfoList;
    private final Long picFromScene;
    private final Boolean requestAcct;
    private final Long scene;
    private final String sceneNote;
    private final String wxaData;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz/PersonalCenterJumpInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz/PersonalCenterJumpInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final PersonalCenterJumpInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str3 = (String) list.get(3);
            Boolean bool = (Boolean) list.get(4);
            List list2 = (List) list.get(5);
            Object obj2 = list.get(6);
            return new PersonalCenterJumpInfo(str, str2, lValueOf, str3, bool, list2, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2, (String) list.get(7));
        }
    }

    public PersonalCenterJumpInfo() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppId() {
        return this.appId;
    }

    /* renamed from: component2, reason: from getter */
    public final String getEnterPath() {
        return this.enterPath;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getScene() {
        return this.scene;
    }

    /* renamed from: component4, reason: from getter */
    public final String getSceneNote() {
        return this.sceneNote;
    }

    /* renamed from: component5, reason: from getter */
    public final Boolean getRequestAcct() {
        return this.requestAcct;
    }

    public final List<PersonalCenterJumpPhotoInfo> component6() {
        return this.imgInfoList;
    }

    /* renamed from: component7, reason: from getter */
    public final Long getPicFromScene() {
        return this.picFromScene;
    }

    /* renamed from: component8, reason: from getter */
    public final String getWxaData() {
        return this.wxaData;
    }

    public final PersonalCenterJumpInfo copy(String appId, String enterPath, Long scene, String sceneNote, Boolean requestAcct, List<PersonalCenterJumpPhotoInfo> imgInfoList, Long picFromScene, String wxaData) {
        return new PersonalCenterJumpInfo(appId, enterPath, scene, sceneNote, requestAcct, imgInfoList, picFromScene, wxaData);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PersonalCenterJumpInfo)) {
            return false;
        }
        PersonalCenterJumpInfo personalCenterJumpInfo = (PersonalCenterJumpInfo) other;
        return o.b(this.appId, personalCenterJumpInfo.appId) && o.b(this.enterPath, personalCenterJumpInfo.enterPath) && o.b(this.scene, personalCenterJumpInfo.scene) && o.b(this.sceneNote, personalCenterJumpInfo.sceneNote) && o.b(this.requestAcct, personalCenterJumpInfo.requestAcct) && o.b(this.imgInfoList, personalCenterJumpInfo.imgInfoList) && o.b(this.picFromScene, personalCenterJumpInfo.picFromScene) && o.b(this.wxaData, personalCenterJumpInfo.wxaData);
    }

    public final String getAppId() {
        return this.appId;
    }

    public final String getEnterPath() {
        return this.enterPath;
    }

    public final List<PersonalCenterJumpPhotoInfo> getImgInfoList() {
        return this.imgInfoList;
    }

    public final Long getPicFromScene() {
        return this.picFromScene;
    }

    public final Boolean getRequestAcct() {
        return this.requestAcct;
    }

    public final Long getScene() {
        return this.scene;
    }

    public final String getSceneNote() {
        return this.sceneNote;
    }

    public final String getWxaData() {
        return this.wxaData;
    }

    public int hashCode() {
        String str = this.appId;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.enterPath;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.scene;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str3 = this.sceneNote;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Boolean bool = this.requestAcct;
        int iHashCode5 = (iHashCode4 + (bool == null ? 0 : bool.hashCode())) * 31;
        List<PersonalCenterJumpPhotoInfo> list = this.imgInfoList;
        int iHashCode6 = (iHashCode5 + (list == null ? 0 : list.hashCode())) * 31;
        Long l17 = this.picFromScene;
        int iHashCode7 = (iHashCode6 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str4 = this.wxaData;
        return iHashCode7 + (str4 != null ? str4.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.appId, this.enterPath, this.scene, this.sceneNote, this.requestAcct, this.imgInfoList, this.picFromScene, this.wxaData);
    }

    public String toString() {
        return "PersonalCenterJumpInfo(appId=" + this.appId + ", enterPath=" + this.enterPath + ", scene=" + this.scene + ", sceneNote=" + this.sceneNote + ", requestAcct=" + this.requestAcct + ", imgInfoList=" + this.imgInfoList + ", picFromScene=" + this.picFromScene + ", wxaData=" + this.wxaData + ')';
    }

    public PersonalCenterJumpInfo(String str, String str2, Long l16, String str3, Boolean bool, List<PersonalCenterJumpPhotoInfo> list, Long l17, String str4) {
        this.appId = str;
        this.enterPath = str2;
        this.scene = l16;
        this.sceneNote = str3;
        this.requestAcct = bool;
        this.imgInfoList = list;
        this.picFromScene = l17;
        this.wxaData = str4;
    }

    public /* synthetic */ PersonalCenterJumpInfo(String str, String str2, Long l16, String str3, Boolean bool, List list, Long l17, String str4, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : bool, (i16 & 32) != 0 ? null : list, (i16 & 64) != 0 ? null : l17, (i16 & 128) == 0 ? str4 : null);
    }
}
