package com.tencent.pigeon.biz_base;

import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.thumbplayer.tplayer.plugins.report.TPReportKeys;
import gl.d4;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\u001b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 *2\u00020\u0001:\u0001*Be\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\fJ\u000b\u0010\u0018\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0019\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJ\u000b\u0010\u001c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010\u001f\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000eJn\u0010 \u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00072\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010!J\u0013\u0010\"\u001a\u00020#2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\u000e\u0010'\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010(J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u000b\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0011R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0011R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0015\u0010\u000eR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0011R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011\u00a8\u0006+"}, d2 = {"Lcom/tencent/pigeon/biz_base/MiniProgramLaunchBundle;", "", "appid", "", d4.COL_USERNAME, ConstantsKinda.INTENT_LITEAPP_PATH, TPReportKeys.PlayerStep.PLAYER_BUFFERING_SCENE, "", "scene_note", ConstantsKinda.INTENT_LITEAPP_EXTRA_DATA, "referrer_info_extra_data", "app_version", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)V", "getApp_version", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getAppid", "()Ljava/lang/String;", "getExtra_data", "getPath", "getReferrer_info_extra_data", "getScene", "getScene_note", "getUsername", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;)Lcom/tencent/pigeon/biz_base/MiniProgramLaunchBundle;", "equals", "", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class MiniProgramLaunchBundle {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final Long app_version;
    private final String appid;
    private final String extra_data;
    private final String path;
    private final String referrer_info_extra_data;
    private final Long scene;
    private final String scene_note;
    private final String username;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/MiniProgramLaunchBundle$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/MiniProgramLaunchBundle;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final MiniProgramLaunchBundle fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            String str3 = (String) list.get(2);
            Object obj = list.get(3);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str4 = (String) list.get(4);
            String str5 = (String) list.get(5);
            String str6 = (String) list.get(6);
            Object obj2 = list.get(7);
            return new MiniProgramLaunchBundle(str, str2, str3, lValueOf, str4, str5, str6, obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2);
        }
    }

    public MiniProgramLaunchBundle() {
        this(null, null, null, null, null, null, null, null, 255, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getAppid() {
        return this.appid;
    }

    /* renamed from: component2, reason: from getter */
    public final String getUsername() {
        return this.username;
    }

    /* renamed from: component3, reason: from getter */
    public final String getPath() {
        return this.path;
    }

    /* renamed from: component4, reason: from getter */
    public final Long getScene() {
        return this.scene;
    }

    /* renamed from: component5, reason: from getter */
    public final String getScene_note() {
        return this.scene_note;
    }

    /* renamed from: component6, reason: from getter */
    public final String getExtra_data() {
        return this.extra_data;
    }

    /* renamed from: component7, reason: from getter */
    public final String getReferrer_info_extra_data() {
        return this.referrer_info_extra_data;
    }

    /* renamed from: component8, reason: from getter */
    public final Long getApp_version() {
        return this.app_version;
    }

    public final MiniProgramLaunchBundle copy(String appid, String username, String path, Long scene, String scene_note, String extra_data, String referrer_info_extra_data, Long app_version) {
        return new MiniProgramLaunchBundle(appid, username, path, scene, scene_note, extra_data, referrer_info_extra_data, app_version);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MiniProgramLaunchBundle)) {
            return false;
        }
        MiniProgramLaunchBundle miniProgramLaunchBundle = (MiniProgramLaunchBundle) other;
        return o.b(this.appid, miniProgramLaunchBundle.appid) && o.b(this.username, miniProgramLaunchBundle.username) && o.b(this.path, miniProgramLaunchBundle.path) && o.b(this.scene, miniProgramLaunchBundle.scene) && o.b(this.scene_note, miniProgramLaunchBundle.scene_note) && o.b(this.extra_data, miniProgramLaunchBundle.extra_data) && o.b(this.referrer_info_extra_data, miniProgramLaunchBundle.referrer_info_extra_data) && o.b(this.app_version, miniProgramLaunchBundle.app_version);
    }

    public final Long getApp_version() {
        return this.app_version;
    }

    public final String getAppid() {
        return this.appid;
    }

    public final String getExtra_data() {
        return this.extra_data;
    }

    public final String getPath() {
        return this.path;
    }

    public final String getReferrer_info_extra_data() {
        return this.referrer_info_extra_data;
    }

    public final Long getScene() {
        return this.scene;
    }

    public final String getScene_note() {
        return this.scene_note;
    }

    public final String getUsername() {
        return this.username;
    }

    public int hashCode() {
        String str = this.appid;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.username;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        String str3 = this.path;
        int iHashCode3 = (iHashCode2 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l16 = this.scene;
        int iHashCode4 = (iHashCode3 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str4 = this.scene_note;
        int iHashCode5 = (iHashCode4 + (str4 == null ? 0 : str4.hashCode())) * 31;
        String str5 = this.extra_data;
        int iHashCode6 = (iHashCode5 + (str5 == null ? 0 : str5.hashCode())) * 31;
        String str6 = this.referrer_info_extra_data;
        int iHashCode7 = (iHashCode6 + (str6 == null ? 0 : str6.hashCode())) * 31;
        Long l17 = this.app_version;
        return iHashCode7 + (l17 != null ? l17.hashCode() : 0);
    }

    public final List<Object> toList() {
        return c0.i(this.appid, this.username, this.path, this.scene, this.scene_note, this.extra_data, this.referrer_info_extra_data, this.app_version);
    }

    public String toString() {
        return "MiniProgramLaunchBundle(appid=" + this.appid + ", username=" + this.username + ", path=" + this.path + ", scene=" + this.scene + ", scene_note=" + this.scene_note + ", extra_data=" + this.extra_data + ", referrer_info_extra_data=" + this.referrer_info_extra_data + ", app_version=" + this.app_version + ')';
    }

    public MiniProgramLaunchBundle(String str, String str2, String str3, Long l16, String str4, String str5, String str6, Long l17) {
        this.appid = str;
        this.username = str2;
        this.path = str3;
        this.scene = l16;
        this.scene_note = str4;
        this.extra_data = str5;
        this.referrer_info_extra_data = str6;
        this.app_version = l17;
    }

    public /* synthetic */ MiniProgramLaunchBundle(String str, String str2, String str3, Long l16, String str4, String str5, String str6, Long l17, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : str3, (i16 & 8) != 0 ? null : l16, (i16 & 16) != 0 ? null : str4, (i16 & 32) != 0 ? null : str5, (i16 & 64) != 0 ? null : str6, (i16 & 128) == 0 ? l17 : null);
    }
}
