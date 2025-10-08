package vi2;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.post.PostMainUIC;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.view.FinderPostOriginView;
import com.tencent.mm.protocal.protobuf.FinderFeedReportObject;
import com.tencent.mm.protocal.protobuf.FinderMedia;
import com.tencent.mm.protocal.protobuf.FinderMediaExtra;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.protocal.protobuf.FinderObjectDesc;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import wq4.es0;
import wq4.q04;

/* loaded from: classes2.dex */
public final class i4 implements tw4.t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ PostMainUIC f382281d;

    public i4(PostMainUIC postMainUIC) {
        this.f382281d = postMainUIC;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        FinderObject finderObject;
        FinderObject feedObject;
        FinderObject feedObject2;
        FinderObjectDesc objectDesc;
        es0 client_draft_ext_info;
        LinkedList list;
        FinderObject feedObject3;
        FinderObjectDesc objectDesc2;
        FinderMediaExtra mediaExtra;
        LinkedList<String> cover_url_word;
        FinderObject feedObject4;
        FinderObjectDesc objectDesc3;
        LinkedList<FinderMedia> media;
        LinkedList<q04> mediaExtList;
        FinderObject feedObject5;
        oh5.l lVarG;
        if (menuItem.getItemId() == 10000) {
            PostMainUIC postMainUIC = this.f382281d;
            PostMainUIC.B3(postMainUIC, 1);
            hp2.e eVar = postMainUIC.f115616p;
            if (eVar != null && (lVarG = eVar.g()) != null) {
                postMainUIC.L3().getLayoutParams().width = ((Number) lVarG.f319907d).intValue();
                postMainUIC.L3().getLayoutParams().height = ((Number) lVarG.f319908e).intValue();
            }
            hp2.e eVar2 = postMainUIC.f115616p;
            if (eVar2 != null) {
                eVar2.d();
            }
            postMainUIC.f115616p = null;
            postMainUIC.N3().f264204e = -1;
            postMainUIC.N3().f264215p = false;
            hp2.o oVarN3 = postMainUIC.N3();
            com.tencent.mm.sdk.platformtools.m2.j(oVarN3.f264201b, "delMedia: ", null);
            Bundle bundle = oVarN3.f264202c;
            bundle.remove("KEY_POST_VIDEO_TEMPLATE");
            bundle.remove("KEY_POST_MJ_PUBLISHER_INFO");
            Intent intent = oVarN3.f264200a;
            intent.removeExtra("postType");
            intent.removeExtra("postMediaList");
            intent.removeExtra("key_post_media_quality_list");
            intent.removeExtra("video_composition");
            intent.removeExtra("postTypeList");
            intent.removeExtra("postRefMediaList");
            intent.removeExtra("postRefFeedInfo");
            intent.removeExtra("KEY_POST_FROM_CAMERA");
            intent.removeExtra("postVideoCropList");
            intent.removeExtra("postThumbList");
            intent.removeExtra("KEY_POST_VLOG_CROP_RECT");
            intent.removeExtra("MEDIA_EXTRA_MUSIC");
            intent.removeExtra("ORIGIN_MUSIC_ID");
            intent.removeExtra("ORIGIN_MUSIC_INFO");
            intent.removeExtra("ORIGIN_MUSIC_PATH");
            intent.removeExtra("ORIGIN_BGM_URL");
            intent.removeExtra("MEDIA_IS_MUTE");
            intent.removeExtra("MUSIC_IS_MUTE");
            intent.removeExtra("SOUND_TRACK_TYPE");
            intent.removeExtra("MUSIC_FEED_ID");
            intent.removeExtra("isLongVideoPost");
            intent.removeExtra("KEY_POST_HALF_IMAGE_LIST");
            intent.removeExtra("KEY_POST_HALF_RECT_LIST");
            intent.removeExtra("VIDEO_COVER_URL");
            intent.removeExtra("VIDEO_FULL_COVER_URL");
            intent.removeExtra("VIDEO_COVER_QUALITY");
            intent.removeExtra("VIDEO_COVER_STYLE");
            intent.removeExtra("KEY_POST_MIAOJIAN_TONGKUAN_META");
            intent.removeExtra("KEY_POST_VIDEO_TEMPLATE");
            intent.removeExtra("KEY_POST_MJ_PUBLISHER_INFO");
            intent.removeExtra("key_cover_select_source");
            intent.removeExtra("VIDEO_SHARE_FULL_COVER_URL");
            intent.removeExtra("VIDEO_SHARE_COVER_URL");
            intent.removeExtra("VIDEO_SHARE_COVER_INFO_WRAP");
            intent.removeExtra("VIDEO_SHARE_COVER_STYLE");
            intent.removeExtra("VIDEO_SHARE_COVER_SOURCE");
            oVarN3.Y = null;
            FinderItem finderItem = oVarN3.F;
            FinderObjectDesc objectDesc4 = (finderItem == null || (feedObject5 = finderItem.getFeedObject()) == null) ? null : feedObject5.getObjectDesc();
            if (objectDesc4 != null) {
                objectDesc4.setVideo_tmpl_info(null);
            }
            FinderItem finderItem2 = oVarN3.F;
            if (finderItem2 != null && (mediaExtList = finderItem2.getMediaExtList()) != null) {
                mediaExtList.clear();
            }
            FinderItem finderItem3 = oVarN3.F;
            if (finderItem3 != null) {
                finderItem3.setMediaType(-1);
            }
            FinderItem finderItem4 = oVarN3.F;
            if (finderItem4 != null && (feedObject4 = finderItem4.getFeedObject()) != null && (objectDesc3 = feedObject4.getObjectDesc()) != null && (media = objectDesc3.getMedia()) != null) {
                media.clear();
            }
            FinderItem finderItem5 = oVarN3.F;
            if (finderItem5 != null && (feedObject3 = finderItem5.getFeedObject()) != null && (objectDesc2 = feedObject3.getObjectDesc()) != null && (mediaExtra = objectDesc2.getMediaExtra()) != null && (cover_url_word = mediaExtra.getCover_url_word()) != null) {
                cover_url_word.clear();
            }
            FinderItem finderItem6 = oVarN3.F;
            if (finderItem6 != null && (feedObject2 = finderItem6.getFeedObject()) != null && (objectDesc = feedObject2.getObjectDesc()) != null && (client_draft_ext_info = objectDesc.getClient_draft_ext_info()) != null && (list = client_draft_ext_info.getList(4)) != null) {
                list.clear();
            }
            FinderItem finderItem7 = oVarN3.F;
            intent.putExtra("KEY_POST_DRAFT_FINDER_ITEM", finderItem7 != null ? FinderItem.Companion.h(finderItem7).toByteArray() : null);
            km2.b bVar = km2.b.f291479a;
            FinderItem finderItem8 = oVarN3.F;
            bVar.b((finderItem8 == null || (feedObject = finderItem8.getFeedObject()) == null) ? null : feedObject.getObjectDesc());
            FinderItem finderItem9 = oVarN3.F;
            bVar.b((finderItem9 == null || (finderObject = finderItem9.field_finderObject) == null) ? null : finderObject.getObjectDesc());
            Activity context = postMainUIC.getContext();
            kotlin.jvm.internal.o.g(context, "context");
            d05.z zVar = d05.z.f207384a;
            if (!(context instanceof AppCompatActivity)) {
                throw new IllegalStateException("Check failed.".toString());
            }
            ((a5) zVar.a((AppCompatActivity) context).a(a5.class)).f382193p.clear();
            ViewGroup viewGroup = postMainUIC.f115609f;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("mediaViewContainer");
                throw null;
            }
            viewGroup.removeAllViews();
            View viewL3 = postMainUIC.L3();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(viewL3, arrayList.toArray(), "com/tencent/mm/plugin/finder/post/PostMainUIC", "delMediaInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewL3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewL3, "com/tencent/mm/plugin/finder/post/PostMainUIC", "delMediaInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View view = (View) ((oh5.n) postMainUIC.f115623w).getValue();
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(view, arrayList2.toArray(), "com/tencent/mm/plugin/finder/post/PostMainUIC", "delMediaInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/finder/post/PostMainUIC", "delMediaInternal", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            wm2.m0 m0Var = postMainUIC.f115620t;
            if (m0Var == null) {
                kotlin.jvm.internal.o.o("postOriginWidget");
                throw null;
            }
            boolean z16 = postMainUIC.f115616p != null;
            long jS3 = postMainUIC.S3();
            FinderPostOriginView finderPostOriginView = m0Var.f393623e;
            finderPostOriginView.f123575w = jS3;
            finderPostOriginView.f123576x = z16;
            finderPostOriginView.d();
            postMainUIC.F3();
            FinderFeedReportObject finderFeedReportObject = fk2.k2.f230403b;
            if (finderFeedReportObject == null) {
                return;
            }
            finderFeedReportObject.setVideoSource(0);
        }
    }
}
