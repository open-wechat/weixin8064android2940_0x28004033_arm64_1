package com.tencent.mm.protocal.protobuf;

import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.protobuf.e;
import com.tencent.mm.protobuf.g;
import com.tencent.mm.protobuf.j;
import java.util.LinkedList;
import wq4.cf2;
import wq4.cq0;
import wq4.hp1;
import wq4.hs1;
import wq4.hw1;
import wq4.q51;
import wq4.r51;
import wq4.su0;
import wq4.t72;
import wq4.u72;
import wq4.v72;
import wq4.z51;

/* loaded from: classes2.dex */
public class FinderMedia extends e {
    /* JADX WARN: Illegal instructions before constructor call */
    public FinderMedia() {
        Float fValueOf = Float.valueOf(0.0f);
        super(new j[]{j.c(1, "url", 1, false, null), j.c(2, "thumbUrl", 1, false, null), j.c(3, "mediaType", 2, false, 0), j.c(4, "videoDuration", 2, false, 0), j.c(5, "width", 5, false, fValueOf), j.c(6, "height", 5, false, fValueOf), j.c(7, "md5sum", 1, false, null), j.c(8, "fileSize", 2, false, 0), j.c(9, FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, 2, false, 0), j.b(10, "spec", 8, true, v72.class, null), j.c(11, "coverUrl", 1, false, null), j.c(12, "decodeKey", 1, false, null), j.c(13, "url_token", 1, false, null), j.c(14, "thumb_url_token", 1, false, null), j.c(15, "cover_url_token", 1, false, null), j.b(16, "codec_info", 8, false, u72.class, null), j.b(17, "live_spec", 8, false, hs1.class, null), j.b(18, "hls_spec", 8, false, z51.class, null), j.c(19, "hot_flag", 2, false, 0), j.b(20, "half_rect", 8, false, q51.class, null), j.c(21, "full_thumb_url", 1, false, null), j.c(22, "full_thumb_url_token", 1, false, null), j.c(23, "full_url", 1, false, null), j.c(24, "full_width", 5, false, fValueOf), j.c(25, "full_height", 5, false, fValueOf), j.c(26, "full_md5sum", 1, false, null), j.c(27, "full_file_size", 2, false, 0), j.c(28, "full_bitrate", 2, false, 0), j.c(29, "full_url_token", 1, false, null), j.c(30, "full_cover_url", 1, false, null), j.c(31, "full_cover_url_token", 1, false, null), j.b(32, "hdr_spec", 8, false, r51.class, null), j.b(33, "live_cover_imgs", 8, true, hp1.class, null), j.b(34, "scaling_info", 8, false, cf2.class, null), j.c(35, "card_show_style", 2, false, 0), j.c(36, "dynamic_range_type", 2, false, 0), j.c(37, "video_type", 2, false, 0), j.c(38, "duplicate_file_size", 3, false, new Long(0L)), j.b(39, "audio_spec", 8, true, cq0.class, null), j.b(40, "media_cdn_info", 8, false, t72.class, null), j.b(43, "cover_scaling_info", 8, false, su0.class, null), j.c(46, "livephoto_url", 1, false, null), j.c(47, "url_original_check_sum", 1, false, null), j.c(48, "url_calculate_check_sum", 1, false, null), j.b(49, "livephoto", 8, false, hw1.class, null), j.c(50, "video_title", 1, false, null), j.c(52, "share_cover_url", 1, false, null), j.c(53, "share_cover_url_token", 1, false, null), j.c(54, "share_cover_show_style", 2, false, 0), j.c(55, "cdn_file_size", 3, false, new Long(0L)), j.c(56, "media_cdn_info_bytes", 6, false, null)});
        this.__printBytes = true;
    }

    public static FinderMedia create() {
        return new FinderMedia();
    }

    public FinderMedia addElementAudio_spec(cq0 cq0Var) {
        addElement(38, cq0Var);
        return this;
    }

    public FinderMedia addElementLive_cover_imgs(hp1 hp1Var) {
        addElement(32, hp1Var);
        return this;
    }

    public FinderMedia addElementSpec(v72 v72Var) {
        addElement(9, v72Var);
        return this;
    }

    public final LinkedList<cq0> getAudio_spec() {
        return getList(38);
    }

    public final int getBitrate() {
        return getInteger(8);
    }

    public final int getCard_show_style() {
        return getInteger(34);
    }

    public final long getCdn_file_size() {
        return getLong(49);
    }

    public final u72 getCodec_info() {
        return (u72) getCustom(15);
    }

    public final String getCoverUrl() {
        return getString(10);
    }

    public final su0 getCover_scaling_info() {
        return (su0) getCustom(40);
    }

    public final String getCover_url_token() {
        return getString(14);
    }

    public final String getDecodeKey() {
        return getString(11);
    }

    public final long getDuplicate_file_size() {
        return getLong(37);
    }

    public final int getDynamic_range_type() {
        return getInteger(35);
    }

    public final int getFileSize() {
        return getInteger(7);
    }

    public final int getFull_bitrate() {
        return getInteger(27);
    }

    public final String getFull_cover_url() {
        return getString(29);
    }

    public final String getFull_cover_url_token() {
        return getString(30);
    }

    public final int getFull_file_size() {
        return getInteger(26);
    }

    public final float getFull_height() {
        return getFloat(24);
    }

    public final String getFull_md5sum() {
        return getString(25);
    }

    public final String getFull_thumb_url() {
        return getString(20);
    }

    public final String getFull_thumb_url_token() {
        return getString(21);
    }

    public final String getFull_url() {
        return getString(22);
    }

    public final String getFull_url_token() {
        return getString(28);
    }

    public final float getFull_width() {
        return getFloat(23);
    }

    public final q51 getHalf_rect() {
        return (q51) getCustom(19);
    }

    public final r51 getHdr_spec() {
        return (r51) getCustom(31);
    }

    public final float getHeight() {
        return getFloat(5);
    }

    public final z51 getHls_spec() {
        return (z51) getCustom(17);
    }

    public final int getHot_flag() {
        return getInteger(18);
    }

    public final LinkedList<hp1> getLive_cover_imgs() {
        return getList(32);
    }

    public final hs1 getLive_spec() {
        return (hs1) getCustom(16);
    }

    public final hw1 getLivephoto() {
        return (hw1) getCustom(44);
    }

    public final String getLivephoto_url() {
        return getString(41);
    }

    public final String getMd5sum() {
        return getString(6);
    }

    public final int getMediaType() {
        return getInteger(2);
    }

    public final t72 getMedia_cdn_info() {
        return (t72) getCustom(39);
    }

    public final g getMedia_cdn_info_bytes() {
        return getByteString(50);
    }

    public final cf2 getScaling_info() {
        return (cf2) getCustom(33);
    }

    public final int getShare_cover_show_style() {
        return getInteger(48);
    }

    public final String getShare_cover_url() {
        return getString(46);
    }

    public final String getShare_cover_url_token() {
        return getString(47);
    }

    public final LinkedList<v72> getSpec() {
        return getList(9);
    }

    public final String getThumbUrl() {
        return getString(1);
    }

    public final String getThumb_url_token() {
        return getString(13);
    }

    public final String getUrl() {
        return getString(0);
    }

    public final String getUrl_calculate_check_sum() {
        return getString(43);
    }

    public final String getUrl_original_check_sum() {
        return getString(42);
    }

    public final String getUrl_token() {
        return getString(12);
    }

    public final int getVideoDuration() {
        return getInteger(3);
    }

    public final String getVideo_title() {
        return getString(45);
    }

    public final int getVideo_type() {
        return getInteger(36);
    }

    public final float getWidth() {
        return getFloat(4);
    }

    public final FinderMedia setAudio_spec(LinkedList<cq0> linkedList) {
        set(38, linkedList);
        return this;
    }

    public final FinderMedia setBitrate(int i16) {
        set(8, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setCard_show_style(int i16) {
        set(34, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setCdn_file_size(long j16) {
        set(49, Long.valueOf(j16));
        return this;
    }

    public final FinderMedia setCodec_info(u72 u72Var) {
        set(15, u72Var);
        return this;
    }

    public final FinderMedia setCoverUrl(String str) {
        set(10, str);
        return this;
    }

    public final FinderMedia setCover_scaling_info(su0 su0Var) {
        set(40, su0Var);
        return this;
    }

    public final FinderMedia setCover_url_token(String str) {
        set(14, str);
        return this;
    }

    public final FinderMedia setDecodeKey(String str) {
        set(11, str);
        return this;
    }

    public final FinderMedia setDuplicate_file_size(long j16) {
        set(37, Long.valueOf(j16));
        return this;
    }

    public final FinderMedia setDynamic_range_type(int i16) {
        set(35, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setFileSize(int i16) {
        set(7, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setFull_bitrate(int i16) {
        set(27, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setFull_cover_url(String str) {
        set(29, str);
        return this;
    }

    public final FinderMedia setFull_cover_url_token(String str) {
        set(30, str);
        return this;
    }

    public final FinderMedia setFull_file_size(int i16) {
        set(26, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setFull_height(float f16) {
        set(24, Float.valueOf(f16));
        return this;
    }

    public final FinderMedia setFull_md5sum(String str) {
        set(25, str);
        return this;
    }

    public final FinderMedia setFull_thumb_url(String str) {
        set(20, str);
        return this;
    }

    public final FinderMedia setFull_thumb_url_token(String str) {
        set(21, str);
        return this;
    }

    public final FinderMedia setFull_url(String str) {
        set(22, str);
        return this;
    }

    public final FinderMedia setFull_url_token(String str) {
        set(28, str);
        return this;
    }

    public final FinderMedia setFull_width(float f16) {
        set(23, Float.valueOf(f16));
        return this;
    }

    public final FinderMedia setHalf_rect(q51 q51Var) {
        set(19, q51Var);
        return this;
    }

    public final FinderMedia setHdr_spec(r51 r51Var) {
        set(31, r51Var);
        return this;
    }

    public final FinderMedia setHeight(float f16) {
        set(5, Float.valueOf(f16));
        return this;
    }

    public final FinderMedia setHls_spec(z51 z51Var) {
        set(17, z51Var);
        return this;
    }

    public final FinderMedia setHot_flag(int i16) {
        set(18, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setLive_cover_imgs(LinkedList<hp1> linkedList) {
        set(32, linkedList);
        return this;
    }

    public final FinderMedia setLive_spec(hs1 hs1Var) {
        set(16, hs1Var);
        return this;
    }

    public final FinderMedia setLivephoto(hw1 hw1Var) {
        set(44, hw1Var);
        return this;
    }

    public final FinderMedia setLivephoto_url(String str) {
        set(41, str);
        return this;
    }

    public final FinderMedia setMd5sum(String str) {
        set(6, str);
        return this;
    }

    public final FinderMedia setMediaType(int i16) {
        set(2, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setMedia_cdn_info(t72 t72Var) {
        set(39, t72Var);
        return this;
    }

    public final FinderMedia setMedia_cdn_info_bytes(g gVar) {
        set(50, gVar);
        return this;
    }

    public final FinderMedia setScaling_info(cf2 cf2Var) {
        set(33, cf2Var);
        return this;
    }

    public final FinderMedia setShare_cover_show_style(int i16) {
        set(48, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setShare_cover_url(String str) {
        set(46, str);
        return this;
    }

    public final FinderMedia setShare_cover_url_token(String str) {
        set(47, str);
        return this;
    }

    public final FinderMedia setSpec(LinkedList<v72> linkedList) {
        set(9, linkedList);
        return this;
    }

    public final FinderMedia setThumbUrl(String str) {
        set(1, str);
        return this;
    }

    public final FinderMedia setThumb_url_token(String str) {
        set(13, str);
        return this;
    }

    public final FinderMedia setUrl(String str) {
        set(0, str);
        return this;
    }

    public final FinderMedia setUrl_calculate_check_sum(String str) {
        set(43, str);
        return this;
    }

    public final FinderMedia setUrl_original_check_sum(String str) {
        set(42, str);
        return this;
    }

    public final FinderMedia setUrl_token(String str) {
        set(12, str);
        return this;
    }

    public final FinderMedia setVideoDuration(int i16) {
        set(3, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setVideo_title(String str) {
        set(45, str);
        return this;
    }

    public final FinderMedia setVideo_type(int i16) {
        set(36, Integer.valueOf(i16));
        return this;
    }

    public final FinderMedia setWidth(float f16) {
        set(4, Float.valueOf(f16));
        return this;
    }
}
