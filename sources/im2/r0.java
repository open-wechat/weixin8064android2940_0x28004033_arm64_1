package im2;

import com.tencent.mm.plugin.finder.storage.c70;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.sdk.platformtools.m2;
import wq4.q04;
import wq4.q51;

/* loaded from: classes2.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public static final r0 f271021a = new r0();

    /* renamed from: b, reason: collision with root package name */
    public static final oe2.p0 f271022b = new q0();

    public final void a(FinderMedia media, q04 fullMedia) {
        kotlin.jvm.internal.o.g(media, "media");
        kotlin.jvm.internal.o.g(fullMedia, "fullMedia");
        m2.j("Finder.HalfMediaLogic", "fillBack " + fullMedia.getString(36), null);
        media.setUrl(fullMedia.getString(11));
        media.setThumbUrl(fullMedia.getString(12));
        media.setMd5sum(fullMedia.getString(6));
        media.setWidth(fullMedia.getFloat(4));
        media.setHeight(fullMedia.getFloat(5));
        media.setFileSize(fullMedia.getInteger(7));
        media.setBitrate(fullMedia.getInteger(8));
        oh5.g gVar = c70.f119444a;
        if (((Number) ((o32.g) ((oh5.n) c70.f119467x).getValue()).p()).intValue() == 0) {
            media.setFull_thumb_url(fullMedia.getString(27));
            media.setFull_url(fullMedia.getString(11));
            media.setFull_md5sum(fullMedia.getString(6));
            media.setFull_width(fullMedia.getFloat(4));
            media.setFull_height(fullMedia.getFloat(5));
            media.setFull_file_size(fullMedia.getInteger(7));
            media.setFull_bitrate(fullMedia.getInteger(8));
        }
        m2.j("Finder.HalfMediaLogic", "no half", null);
        m2.j("Finder.HalfMediaLogic", "media.url:" + media.getUrl(), null);
        m2.j("Finder.HalfMediaLogic", "media.thumbUrl:" + media.getThumbUrl(), null);
        m2.j("Finder.HalfMediaLogic", "media.full_url:" + media.getFull_url(), null);
        m2.j("Finder.HalfMediaLogic", "media.full_thumb_url:" + media.getFull_thumb_url(), null);
        media.setCoverUrl(fullMedia.getString(23));
        media.setFull_cover_url(fullMedia.getString(40));
        media.setShare_cover_url(fullMedia.getString(65));
        m2.j("Finder.HalfMediaLogic", "media.coverUrl:" + media.getCoverUrl(), null);
        m2.j("Finder.HalfMediaLogic", "media.fullCover:" + media.getFull_cover_url(), null);
        m2.j("Finder.HalfMediaLogic", "media.shareCover:" + media.getShare_cover_url(), null);
        media.setHalf_rect((q51) fullMedia.getCustom(34));
    }
}
