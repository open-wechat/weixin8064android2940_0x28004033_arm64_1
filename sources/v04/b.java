package v04;

import com.tencent.mm.plugin.gallery.model.GalleryItem$ImageMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$LivePhotoMediaItem;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishBaseMultiPicItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishImageItem;
import com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublishLivePhotoItem;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import kotlin.jvm.internal.o;
import ph5.n0;

/* loaded from: classes4.dex */
public final class b {

    /* renamed from: a */
    public List f377730a = new ArrayList();

    /* renamed from: b */
    public final List f377731b = new ArrayList();

    /* renamed from: c */
    public final HashMap f377732c = new HashMap();

    /* renamed from: d */
    public final HashMap f377733d = new HashMap();

    /* renamed from: e */
    public final HashMap f377734e = new HashMap();

    /* renamed from: f */
    public final HashMap f377735f = new HashMap();

    public final void a(List list) {
        SnsMethodCalculate.markStartTimeMs("addMediaList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        StringBuilder sb6 = new StringBuilder("addMediaList >> publish item size : ");
        sb6.append(list != null ? Integer.valueOf(list.size()) : null);
        m2.j("SnsPublish.MultiPicItem", sb6.toString(), null);
        this.f377730a = list != null ? n0.T0(list) : new ArrayList();
        List list2 = this.f377731b;
        ((ArrayList) list2).clear();
        HashMap map = this.f377732c;
        map.clear();
        for (SnsPublishBaseMultiPicItem snsPublishBaseMultiPicItem : this.f377730a) {
            String strB = snsPublishBaseMultiPicItem.b();
            o.d(strB);
            ((ArrayList) list2).add(strB);
            String strB2 = snsPublishBaseMultiPicItem.b();
            o.d(strB2);
            map.put(strB2, Boolean.FALSE);
        }
        SnsMethodCalculate.markEndTimeMs("addMediaList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
    }

    public final SnsPublishBaseMultiPicItem b(GalleryItem$MediaItem mediaItem, int i16) {
        SnsPublishBaseMultiPicItem snsPublishImageItem;
        SnsMethodCalculate.markStartTimeMs("createPicItemFromGalleryMediaItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        o.g(mediaItem, "mediaItem");
        m2.j("SnsPublish.MultiPicItem", "createPicItemFromGalleryMediaItem >> " + mediaItem.f130047h + ' ' + mediaItem.getType(), null);
        int type = mediaItem.getType();
        if (type == 1) {
            snsPublishImageItem = new SnsPublishImageItem(mediaItem.f130043d, 2, i16, ((GalleryItem$ImageMediaItem) mediaItem).f130037u == 1 ? 1 : 0);
        } else {
            if (type != 6) {
                IllegalArgumentException illegalArgumentException = new IllegalArgumentException("item type is invalid");
                SnsMethodCalculate.markEndTimeMs("createPicItemFromGalleryMediaItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
                throw illegalArgumentException;
            }
            GalleryItem$LivePhotoMediaItem galleryItem$LivePhotoMediaItem = (GalleryItem$LivePhotoMediaItem) mediaItem;
            m2.j("SnsPublish.MultiPicItem", "is live item >> isParsed: " + galleryItem$LivePhotoMediaItem.C, null);
            String strN = galleryItem$LivePhotoMediaItem.n();
            long j16 = mediaItem.f130047h;
            long j17 = galleryItem$LivePhotoMediaItem.B;
            long j18 = galleryItem$LivePhotoMediaItem.f130040x;
            int i17 = galleryItem$LivePhotoMediaItem.C;
            int i18 = i17 == 1 ? 1 : 0;
            String str = i17 == 1 ? galleryItem$LivePhotoMediaItem.f130043d : "";
            StringBuilder sb6 = new StringBuilder();
            sb6.append(j16);
            sb6.append('_');
            sb6.append(SnsPublishLivePhotoItem.CREATOR.hashCode());
            sb6.append('_');
            sb6.append(System.currentTimeMillis());
            snsPublishImageItem = new SnsPublishLivePhotoItem(strN, 2, i16, j16, j17, j18, str, "", "", i18, 0, 0, "", sb6.toString());
        }
        SnsMethodCalculate.markEndTimeMs("createPicItemFromGalleryMediaItem", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        return snsPublishImageItem;
    }

    public final SnsPublishBaseMultiPicItem c(String path, int i16, boolean z16) {
        SnsMethodCalculate.markStartTimeMs("createPicItemFromPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        o.g(path, "path");
        SnsPublishImageItem snsPublishImageItem = new SnsPublishImageItem(path, z16 ? 1 : 2, i16, 0, 8, null);
        SnsMethodCalculate.markEndTimeMs("createPicItemFromPath", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        return snsPublishImageItem;
    }

    public final List d() {
        SnsMethodCalculate.markStartTimeMs("getImagePathList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        List list = this.f377731b;
        SnsMethodCalculate.markEndTimeMs("getImagePathList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        return list;
    }

    public final List e() {
        SnsMethodCalculate.markStartTimeMs("getItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        List list = this.f377730a;
        SnsMethodCalculate.markEndTimeMs("getItemList", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        return list;
    }

    public final int f() {
        SnsMethodCalculate.markStartTimeMs("getMediaSize", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        int size = this.f377730a.size();
        SnsMethodCalculate.markEndTimeMs("getMediaSize", "com.tencent.mm.plugin.sns.ui.widget.multi_image.data.SnsPublicMultiPicWrapperItem");
        return size;
    }
}
