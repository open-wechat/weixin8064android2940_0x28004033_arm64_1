package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.component.api.jumper.UICustomParam;
import com.tencent.mm.plugin.gallery.model.GalleryItem$MediaItem;
import com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI;
import com.tencent.mm.plugin.gallery.ui.ImagePreviewUI;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderLiveAudioBgAlbumUI;", "Lcom/tencent/mm/plugin/gallery/ui/AlbumPreviewUI;", "<init>", "()V", "plugin-gallery_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class FinderLiveAudioBgAlbumUI extends AlbumPreviewUI {

    /* renamed from: c2, reason: collision with root package name */
    public final int f103536c2 = 10;

    /* renamed from: d2, reason: collision with root package name */
    public final int f103537d2 = 1;

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        qt2.a aVar;
        if (i16 == 4385) {
            if (i17 == -1) {
                setResult(i17, intent);
                finish();
                return;
            }
            return;
        }
        if (i17 == 34) {
            ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("preview_image_list") : null;
            if (stringArrayListExtra != null && (aVar = this.f130129m) != null) {
                ArrayList arrayListK = ft2.p0.k();
                if (arrayListK == null) {
                    arrayListK = this.f130129m.f339700f;
                }
                aVar.K(stringArrayListExtra, arrayListK);
                this.f130129m.notifyDataSetChanged();
                E7(stringArrayListExtra.size());
            }
            q7();
        }
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public void p7(int i16, View itemView, int i17) throws ClassNotFoundException {
        kotlin.jvm.internal.o.g(itemView, "itemView");
        ft2.p0.o(this.f130129m.f339700f);
        int iX = i16 - this.f130129m.x();
        Intent intent = new Intent(this, (Class<?>) ImagePreviewUI.class);
        intent.putStringArrayListExtra("preview_image_list", this.f130129m.G());
        intent.putParcelableArrayListExtra("preview_media_item_list", this.f130129m.f339701g);
        intent.putExtra("preview_all", true);
        intent.putExtra("preview_position", iX);
        k7(iX, true);
        intent.putExtra("send_raw_img", this.D);
        intent.putExtra("key_force_hide_edit_image_button", true);
        intent.putExtra("max_select_count", 1);
        intent.putExtra("GalleryUI_FromUser", this.S);
        intent.putExtra("GalleryUI_ToUser", this.T);
        intent.putExtra("album_business_tag", this.Y);
        intent.putExtra("album_video_max_duration", this.f103536c2 * 1000);
        intent.putExtra("album_video_min_duration", this.f130133p0);
        intent.putExtra("media_type", 2);
        intent.putExtra("key_support_max_ratio", 3.0f);
        startActivityForResult(intent, 0);
    }

    @Override // com.tencent.mm.plugin.gallery.ui.AlbumPreviewUI
    public boolean q7() {
        RecordConfigProvider recordConfigProviderC;
        GalleryItem$MediaItem galleryItem$MediaItem = (GalleryItem$MediaItem) ph5.n0.V(new ArrayList(this.f130129m.f339701g));
        if (galleryItem$MediaItem.getType() == 1) {
            recordConfigProviderC = RecordConfigProvider.b(galleryItem$MediaItem.f130043d, "");
            Bundle bundle = new Bundle();
            bundle.putFloat("crop_fix_ratio", 0.75f);
            recordConfigProviderC.M = bundle;
        } else {
            recordConfigProviderC = RecordConfigProvider.c(galleryItem$MediaItem.f130043d, "", "");
            recordConfigProviderC.f146471w = this.f103536c2 * 1000;
            recordConfigProviderC.f146472x = this.f103537d2 * 1000;
            recordConfigProviderC.F = 17;
            Bundle bundle2 = new Bundle();
            bundle2.putInt("KEY_TEC_REPORTRemuxHevcEncode_SCENE", 17);
            bundle2.putBoolean("key_mute_video", true);
            recordConfigProviderC.M = bundle2;
            recordConfigProviderC.a(2, "com.tencent.mm.plugin.vlog.ui.video.FinderLiveVideoCompositionPluginLayout");
            ((gb0.z0) ((hb0.m0) bv4.n0.c(hb0.m0.class))).getClass();
            recordConfigProviderC.f146462n = mu0.r.Ka().Ma();
        }
        RecordConfigProvider recordConfigProvider = recordConfigProviderC;
        VideoCaptureReportInfo videoCaptureReportInfo = new VideoCaptureReportInfo();
        videoCaptureReportInfo.f146476d = 17;
        recordConfigProvider.I = videoCaptureReportInfo;
        UICustomParam uICustomParam = new UICustomParam((go.a) null);
        Map map = uICustomParam.f61692h;
        Boolean bool = Boolean.TRUE;
        HashMap map2 = (HashMap) map;
        map2.put("plugin_filter", bool);
        map2.put("plugin_poi", bool);
        map2.put("plugin_tip", bool);
        map2.put("plugin_menu", bool);
        map2.put("plugin_music", bool);
        recordConfigProvider.f146463o = uICustomParam;
        gi3.i.f247264a.f(getContext(), 4385, -1, -1, recordConfigProvider, galleryItem$MediaItem.getType() == 1 ? 1 : 2, 0);
        return true;
    }
}
