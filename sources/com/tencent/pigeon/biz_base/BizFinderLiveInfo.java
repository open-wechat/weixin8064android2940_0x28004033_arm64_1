package com.tencent.pigeon.biz_base;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import java.util.Arrays;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import ph5.c0;

@Metadata(d1 = {"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0012\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b0\n\u0002\u0010\b\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\b\u0018\u0000 G2\u00020\u0001:\u0001GB\u00b9\u0001\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u0012\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u0012\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0017J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0012H\u00c6\u0003J\u0010\u00102\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010#J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00107\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010#J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00109\u001a\u0004\u0018\u00010\u0006H\u00c6\u0003\u00a2\u0006\u0002\u0010#J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010;\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010+J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003J\u00c2\u0001\u0010>\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000e2\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00102\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00122\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00062\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010?J\u0013\u0010@\u001a\u00020\u000b2\b\u0010A\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010B\u001a\u00020CH\u00d6\u0001J\u000e\u0010D\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010EJ\t\u0010F\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0019R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u0019R\u0013\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001cR\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0019R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u0019R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u0019R\u0015\u0010\b\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b\"\u0010#R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b%\u0010#R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u0019R\u0015\u0010\u0005\u001a\u0004\u0018\u00010\u0006\u00a2\u0006\n\n\u0002\u0010$\u001a\u0004\b'\u0010#R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u0019R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u0019R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010,\u001a\u0004\b*\u0010+R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.\u00a8\u0006H"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;", "", "bizusername", "", "finder_feed_export_id", "refresh_interval", "", FFmpegMetadataRetriever.METADATA_KEY_TITLE, "live_scene", "cover", "use_weapp", "", "finder_session_buffer", "data_buffer", "", "weapp_data", "Lcom/tencent/pigeon/biz_base/WeApp_Data;", "finder_data", "Lcom/tencent/pigeon/biz_base/Finder_Data;", "live_status", "from_session_id_info", "nonce_id", "report_info", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;[BLcom/tencent/pigeon/biz_base/WeApp_Data;Lcom/tencent/pigeon/biz_base/Finder_Data;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBizusername", "()Ljava/lang/String;", "getCover", "getData_buffer", "()[B", "getFinder_data", "()Lcom/tencent/pigeon/biz_base/Finder_Data;", "getFinder_feed_export_id", "getFinder_session_buffer", "getFrom_session_id_info", "getLive_scene", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getLive_status", "getNonce_id", "getRefresh_interval", "getReport_info", "getTitle", "getUse_weapp", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getWeapp_data", "()Lcom/tencent/pigeon/biz_base/WeApp_Data;", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/Boolean;Ljava/lang/String;[BLcom/tencent/pigeon/biz_base/WeApp_Data;Lcom/tencent/pigeon/biz_base/Finder_Data;Ljava/lang/Long;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;", "equals", "other", "hashCode", "", "toList", "", "toString", "Companion", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
/* loaded from: classes12.dex */
public final /* data */ class BizFinderLiveInfo {

    /* renamed from: Companion, reason: from kotlin metadata */
    public static final Companion INSTANCE = new Companion(null);
    private final String bizusername;
    private final String cover;
    private final byte[] data_buffer;
    private final Finder_Data finder_data;
    private final String finder_feed_export_id;
    private final String finder_session_buffer;
    private final String from_session_id_info;
    private final Long live_scene;
    private final Long live_status;
    private final String nonce_id;
    private final Long refresh_interval;
    private final String report_info;
    private final String title;
    private final Boolean use_weapp;
    private final WeApp_Data weapp_data;

    @Metadata(d1 = {"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0003\u001a\u00020\u00042\u000e\u0010\u0005\u001a\n\u0012\u0006\u0012\u0004\u0018\u00010\u00010\u0006\u00a8\u0006\u0007"}, d2 = {"Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo$Companion;", "", "()V", "fromList", "Lcom/tencent/pigeon/biz_base/BizFinderLiveInfo;", "list", "", "mm_auto_gen_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }

        public final BizFinderLiveInfo fromList(List<? extends Object> list) {
            o.g(list, "list");
            String str = (String) list.get(0);
            String str2 = (String) list.get(1);
            Object obj = list.get(2);
            Long lValueOf = obj instanceof Integer ? Long.valueOf(((Number) obj).intValue()) : (Long) obj;
            String str3 = (String) list.get(3);
            Object obj2 = list.get(4);
            Long lValueOf2 = obj2 instanceof Integer ? Long.valueOf(((Number) obj2).intValue()) : (Long) obj2;
            String str4 = (String) list.get(5);
            Boolean bool = (Boolean) list.get(6);
            String str5 = (String) list.get(7);
            byte[] bArr = (byte[]) list.get(8);
            List<? extends Object> list2 = (List) list.get(9);
            WeApp_Data weApp_DataFromList = list2 != null ? WeApp_Data.INSTANCE.fromList(list2) : null;
            List<? extends Object> list3 = (List) list.get(10);
            Finder_Data finder_DataFromList = list3 != null ? Finder_Data.INSTANCE.fromList(list3) : null;
            Object obj3 = list.get(11);
            return new BizFinderLiveInfo(str, str2, lValueOf, str3, lValueOf2, str4, bool, str5, bArr, weApp_DataFromList, finder_DataFromList, obj3 instanceof Integer ? Long.valueOf(((Number) obj3).intValue()) : (Long) obj3, (String) list.get(12), (String) list.get(13), (String) list.get(14));
        }
    }

    public BizFinderLiveInfo() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 32767, null);
    }

    /* renamed from: component1, reason: from getter */
    public final String getBizusername() {
        return this.bizusername;
    }

    /* renamed from: component10, reason: from getter */
    public final WeApp_Data getWeapp_data() {
        return this.weapp_data;
    }

    /* renamed from: component11, reason: from getter */
    public final Finder_Data getFinder_data() {
        return this.finder_data;
    }

    /* renamed from: component12, reason: from getter */
    public final Long getLive_status() {
        return this.live_status;
    }

    /* renamed from: component13, reason: from getter */
    public final String getFrom_session_id_info() {
        return this.from_session_id_info;
    }

    /* renamed from: component14, reason: from getter */
    public final String getNonce_id() {
        return this.nonce_id;
    }

    /* renamed from: component15, reason: from getter */
    public final String getReport_info() {
        return this.report_info;
    }

    /* renamed from: component2, reason: from getter */
    public final String getFinder_feed_export_id() {
        return this.finder_feed_export_id;
    }

    /* renamed from: component3, reason: from getter */
    public final Long getRefresh_interval() {
        return this.refresh_interval;
    }

    /* renamed from: component4, reason: from getter */
    public final String getTitle() {
        return this.title;
    }

    /* renamed from: component5, reason: from getter */
    public final Long getLive_scene() {
        return this.live_scene;
    }

    /* renamed from: component6, reason: from getter */
    public final String getCover() {
        return this.cover;
    }

    /* renamed from: component7, reason: from getter */
    public final Boolean getUse_weapp() {
        return this.use_weapp;
    }

    /* renamed from: component8, reason: from getter */
    public final String getFinder_session_buffer() {
        return this.finder_session_buffer;
    }

    /* renamed from: component9, reason: from getter */
    public final byte[] getData_buffer() {
        return this.data_buffer;
    }

    public final BizFinderLiveInfo copy(String bizusername, String finder_feed_export_id, Long refresh_interval, String title, Long live_scene, String cover, Boolean use_weapp, String finder_session_buffer, byte[] data_buffer, WeApp_Data weapp_data, Finder_Data finder_data, Long live_status, String from_session_id_info, String nonce_id, String report_info) {
        return new BizFinderLiveInfo(bizusername, finder_feed_export_id, refresh_interval, title, live_scene, cover, use_weapp, finder_session_buffer, data_buffer, weapp_data, finder_data, live_status, from_session_id_info, nonce_id, report_info);
    }

    public boolean equals(Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BizFinderLiveInfo)) {
            return false;
        }
        BizFinderLiveInfo bizFinderLiveInfo = (BizFinderLiveInfo) other;
        return o.b(this.bizusername, bizFinderLiveInfo.bizusername) && o.b(this.finder_feed_export_id, bizFinderLiveInfo.finder_feed_export_id) && o.b(this.refresh_interval, bizFinderLiveInfo.refresh_interval) && o.b(this.title, bizFinderLiveInfo.title) && o.b(this.live_scene, bizFinderLiveInfo.live_scene) && o.b(this.cover, bizFinderLiveInfo.cover) && o.b(this.use_weapp, bizFinderLiveInfo.use_weapp) && o.b(this.finder_session_buffer, bizFinderLiveInfo.finder_session_buffer) && o.b(this.data_buffer, bizFinderLiveInfo.data_buffer) && o.b(this.weapp_data, bizFinderLiveInfo.weapp_data) && o.b(this.finder_data, bizFinderLiveInfo.finder_data) && o.b(this.live_status, bizFinderLiveInfo.live_status) && o.b(this.from_session_id_info, bizFinderLiveInfo.from_session_id_info) && o.b(this.nonce_id, bizFinderLiveInfo.nonce_id) && o.b(this.report_info, bizFinderLiveInfo.report_info);
    }

    public final String getBizusername() {
        return this.bizusername;
    }

    public final String getCover() {
        return this.cover;
    }

    public final byte[] getData_buffer() {
        return this.data_buffer;
    }

    public final Finder_Data getFinder_data() {
        return this.finder_data;
    }

    public final String getFinder_feed_export_id() {
        return this.finder_feed_export_id;
    }

    public final String getFinder_session_buffer() {
        return this.finder_session_buffer;
    }

    public final String getFrom_session_id_info() {
        return this.from_session_id_info;
    }

    public final Long getLive_scene() {
        return this.live_scene;
    }

    public final Long getLive_status() {
        return this.live_status;
    }

    public final String getNonce_id() {
        return this.nonce_id;
    }

    public final Long getRefresh_interval() {
        return this.refresh_interval;
    }

    public final String getReport_info() {
        return this.report_info;
    }

    public final String getTitle() {
        return this.title;
    }

    public final Boolean getUse_weapp() {
        return this.use_weapp;
    }

    public final WeApp_Data getWeapp_data() {
        return this.weapp_data;
    }

    public int hashCode() {
        String str = this.bizusername;
        int iHashCode = (str == null ? 0 : str.hashCode()) * 31;
        String str2 = this.finder_feed_export_id;
        int iHashCode2 = (iHashCode + (str2 == null ? 0 : str2.hashCode())) * 31;
        Long l16 = this.refresh_interval;
        int iHashCode3 = (iHashCode2 + (l16 == null ? 0 : l16.hashCode())) * 31;
        String str3 = this.title;
        int iHashCode4 = (iHashCode3 + (str3 == null ? 0 : str3.hashCode())) * 31;
        Long l17 = this.live_scene;
        int iHashCode5 = (iHashCode4 + (l17 == null ? 0 : l17.hashCode())) * 31;
        String str4 = this.cover;
        int iHashCode6 = (iHashCode5 + (str4 == null ? 0 : str4.hashCode())) * 31;
        Boolean bool = this.use_weapp;
        int iHashCode7 = (iHashCode6 + (bool == null ? 0 : bool.hashCode())) * 31;
        String str5 = this.finder_session_buffer;
        int iHashCode8 = (iHashCode7 + (str5 == null ? 0 : str5.hashCode())) * 31;
        byte[] bArr = this.data_buffer;
        int iHashCode9 = (iHashCode8 + (bArr == null ? 0 : Arrays.hashCode(bArr))) * 31;
        WeApp_Data weApp_Data = this.weapp_data;
        int iHashCode10 = (iHashCode9 + (weApp_Data == null ? 0 : weApp_Data.hashCode())) * 31;
        Finder_Data finder_Data = this.finder_data;
        int iHashCode11 = (iHashCode10 + (finder_Data == null ? 0 : finder_Data.hashCode())) * 31;
        Long l18 = this.live_status;
        int iHashCode12 = (iHashCode11 + (l18 == null ? 0 : l18.hashCode())) * 31;
        String str6 = this.from_session_id_info;
        int iHashCode13 = (iHashCode12 + (str6 == null ? 0 : str6.hashCode())) * 31;
        String str7 = this.nonce_id;
        int iHashCode14 = (iHashCode13 + (str7 == null ? 0 : str7.hashCode())) * 31;
        String str8 = this.report_info;
        return iHashCode14 + (str8 != null ? str8.hashCode() : 0);
    }

    public final List<Object> toList() {
        Object[] objArr = new Object[15];
        objArr[0] = this.bizusername;
        objArr[1] = this.finder_feed_export_id;
        objArr[2] = this.refresh_interval;
        objArr[3] = this.title;
        objArr[4] = this.live_scene;
        objArr[5] = this.cover;
        objArr[6] = this.use_weapp;
        objArr[7] = this.finder_session_buffer;
        objArr[8] = this.data_buffer;
        WeApp_Data weApp_Data = this.weapp_data;
        objArr[9] = weApp_Data != null ? weApp_Data.toList() : null;
        Finder_Data finder_Data = this.finder_data;
        objArr[10] = finder_Data != null ? finder_Data.toList() : null;
        objArr[11] = this.live_status;
        objArr[12] = this.from_session_id_info;
        objArr[13] = this.nonce_id;
        objArr[14] = this.report_info;
        return c0.i(objArr);
    }

    public String toString() {
        return "BizFinderLiveInfo(bizusername=" + this.bizusername + ", finder_feed_export_id=" + this.finder_feed_export_id + ", refresh_interval=" + this.refresh_interval + ", title=" + this.title + ", live_scene=" + this.live_scene + ", cover=" + this.cover + ", use_weapp=" + this.use_weapp + ", finder_session_buffer=" + this.finder_session_buffer + ", data_buffer=" + Arrays.toString(this.data_buffer) + ", weapp_data=" + this.weapp_data + ", finder_data=" + this.finder_data + ", live_status=" + this.live_status + ", from_session_id_info=" + this.from_session_id_info + ", nonce_id=" + this.nonce_id + ", report_info=" + this.report_info + ')';
    }

    public BizFinderLiveInfo(String str, String str2, Long l16, String str3, Long l17, String str4, Boolean bool, String str5, byte[] bArr, WeApp_Data weApp_Data, Finder_Data finder_Data, Long l18, String str6, String str7, String str8) {
        this.bizusername = str;
        this.finder_feed_export_id = str2;
        this.refresh_interval = l16;
        this.title = str3;
        this.live_scene = l17;
        this.cover = str4;
        this.use_weapp = bool;
        this.finder_session_buffer = str5;
        this.data_buffer = bArr;
        this.weapp_data = weApp_Data;
        this.finder_data = finder_Data;
        this.live_status = l18;
        this.from_session_id_info = str6;
        this.nonce_id = str7;
        this.report_info = str8;
    }

    public /* synthetic */ BizFinderLiveInfo(String str, String str2, Long l16, String str3, Long l17, String str4, Boolean bool, String str5, byte[] bArr, WeApp_Data weApp_Data, Finder_Data finder_Data, Long l18, String str6, String str7, String str8, int i16, i iVar) {
        this((i16 & 1) != 0 ? null : str, (i16 & 2) != 0 ? null : str2, (i16 & 4) != 0 ? null : l16, (i16 & 8) != 0 ? null : str3, (i16 & 16) != 0 ? null : l17, (i16 & 32) != 0 ? null : str4, (i16 & 64) != 0 ? null : bool, (i16 & 128) != 0 ? null : str5, (i16 & 256) != 0 ? null : bArr, (i16 & 512) != 0 ? null : weApp_Data, (i16 & 1024) != 0 ? null : finder_Data, (i16 & 2048) != 0 ? null : l18, (i16 & 4096) != 0 ? null : str6, (i16 & 8192) != 0 ? null : str7, (i16 & 16384) == 0 ? str8 : null);
    }
}
