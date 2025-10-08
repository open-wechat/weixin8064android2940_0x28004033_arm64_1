package dt;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.mvvm.MvvmView;
import com.tencent.mm.plugin.mvvmlist.MvvmList;
import com.tencent.mm.repairer.config.chatting.RepairerConfigMediaGalleryUIRecord;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes7.dex */
public final class l1 extends m {
    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(rs.f uiParams, MvvmList<rs.b> mvvmList) {
        super(uiParams, mvvmList);
        kotlin.jvm.internal.o.g(uiParams, "uiParams");
        kotlin.jvm.internal.o.g(mvvmList, "mvvmList");
    }

    @Override // dt.m
    public void n(FrameLayout containerView, rs.b item, int i16, int i17) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        kotlin.jvm.internal.o.g(item, "item");
        MvvmView mvvmView = (MvvmView) containerView.findViewById(R.id.tr_);
        if (mvvmView == null) {
            return;
        }
        ju0.v vVar = new ju0.v();
        vVar.f284275e = new j1(item, this);
        vVar.f284280m = item.f348870e.t();
        vVar.f284290w = new k1(this, item);
        mvvmView.setViewModel(vVar);
    }

    @Override // dt.m
    public void o(View view, rs.b item) {
        boolean z16;
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(item, "item");
        Context context = view.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        rs.f fVar = this.f215885e;
        kotlin.jvm.internal.o.g(fVar, "<this>");
        long jP = fVar.p();
        String strT = fVar.t();
        Long lS = fVar.s();
        xn4.h hVar = item.f348870e;
        xn4.g gVarO = hVar.o();
        int i16 = hVar.f329097d;
        if (gVarO == null) {
            z16 = false;
        } else {
            m2.j("MicroMsg.RecordDetailVideoItemConvert", "handleMpVideoItem %s/%s", gVarO.getBizUsername(), gVarO.o());
            rn0.g1 g1Var = new rn0.g1();
            g1Var.f399823p = gVarO.getBizUsername();
            g1Var.f399824q = gVarO.getBizNickname();
            g1Var.f399814d = gVarO.m();
            g1Var.f399815e = gVarO.p();
            g1Var.f399816f = gVarO.o();
            g1Var.f399817g = hVar.getString(i16 + 0);
            g1Var.f399818h = gVarO.getThumbUrl();
            g1Var.f399820m = gVarO.getThumbWidth();
            g1Var.f399821n = gVarO.getThumbHeight();
            g1Var.f399819i = gVarO.k();
            g1Var.f399822o = hVar.Z();
            m2.j("MicroMsg.RecordDetailVideoItemConvert", "[ImageGalleryUI] showImgGallery", null);
            Intent intent = new Intent();
            intent.putExtra("show_search_chat_content_result", false);
            intent.putExtra("img_gallery_msg_id", 0);
            intent.putExtra("img_gallery_talker", gVarO.getBizUsername());
            intent.putExtra("img_gallery_chatroom_name", false);
            intent.putExtra("img_gallery_is_mp_video_without_msg", true);
            intent.putExtra("img_gallery_mp_video_click_from", 0);
            intent.putExtra("img_gallery_path", hVar.getString(i16 + 3));
            intent.putExtra("show_enter_grid", false);
            intent.putExtra("KOpenArticleSceneFromScene", 24);
            intent.putExtra("img_preview_only", false);
            try {
                intent.putExtra("img_gallery_mp_share_video_info", g1Var.toByteArray());
            } catch (IOException e16) {
                m2.e("MicroMsg.RecordDetailVideoItemConvert", "handleMpVideoItem toByteArray ex %s", e16.getMessage());
            }
            oq4.l.u(context, "com.tencent.mm.ui.chatting.gallery.ImageGalleryUI", intent, null);
            ((Activity) context).overridePendingTransition(0, 0);
            z16 = true;
        }
        if (z16) {
            return;
        }
        if (!x8.K0(hVar.getString(i16 + 8)) || !x8.K0(hVar.e0())) {
            Intent intent2 = new Intent();
            intent2.putExtra("message_id", jP);
            intent2.putExtra("message_talker", strT == null ? "" : strT);
            intent2.putExtra("record_data_id", hVar.getString(i16 + 3));
            intent2.putExtra("key_detail_fav_video_scene_from", 1);
            q(intent2, view);
            if (w6.k(ct.a.b(item, strT == null ? "" : strT, jP, lS))) {
                String strB = ct.a.b(item, strT == null ? "" : strT, jP, lS);
                if (strT == null) {
                    strT = "";
                }
                r(intent2, item, context, strB, ct.a.d(item, strT, jP, lS), true);
                return;
            }
            m2.j("MicroMsg.RecordDetailVideoItemConvert", "RecordData.RECORD_TYPE: data not exist, go and download ", null);
            String strB2 = ct.a.b(item, strT == null ? "" : strT, jP, lS);
            if (strT == null) {
                strT = "";
            }
            r(intent2, item, context, strB2, ct.a.d(item, strT, jP, lS), false);
            return;
        }
        m2.s("MicroMsg.RecordDetailVideoItemConvert", "full md5[%s], fullsize[%d], start use url", hVar.getString(i16 + 10), Long.valueOf(hVar.getLong(i16 + 11)));
        String strZ = hVar.Z();
        if (x8.K0(strZ)) {
            strZ = hVar.Y();
        }
        if (!x8.K0(strZ)) {
            Intent intent3 = new Intent();
            intent3.putExtra("rawUrl", strZ);
            intent3.putExtra("key_enable_teen_mode_check", true);
            intent3.putExtra("key_enable_fts_quick", true);
            oq4.l.n(context, "webview", ".ui.tools.WebViewUI", intent3, 1);
            return;
        }
        m2.s("MicroMsg.RecordDetailVideoItemConvert", "go to video[webpage] error, url null, dataid[%s]", hVar.getString(i16 + 3));
        Intent intent4 = new Intent();
        q(intent4, view);
        String strD = ct.a.d(item, strT == null ? "" : strT, jP, lS);
        if (x8.K0(strD) || !w6.k(strD)) {
            tw4.e1.S(context, context.getString(R.string.o3x));
            return;
        }
        if (strT == null) {
            strT = "";
        }
        String strB3 = ct.a.b(item, strT, jP, lS);
        if (x8.K0(strB3) || !w6.k(strB3)) {
            intent4.putExtra("key_detail_data_valid", false);
        }
        r(intent4, item, context, strB3, strD, true);
    }

    @Override // dt.m
    public void p(FrameLayout containerView, int i16) {
        kotlin.jvm.internal.o.g(containerView, "containerView");
        zw0.n nVarAa = ((yw0.t) ((yw0.r) bv4.n0.c(yw0.r.class))).aa();
        Context context = containerView.getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        MvvmView mvvmViewN = ((xz4.a) nVarAa).n(context);
        mvvmViewN.setId(R.id.tr_);
        containerView.addView(mvvmViewN, -2, -2);
    }

    public final void q(Intent intent, View view) {
        int height;
        int width;
        int[] iArr = new int[2];
        if (view != null) {
            view.getLocationOnScreen(iArr);
            width = view.getWidth();
            height = view.getHeight();
        } else {
            height = 0;
            width = 0;
        }
        intent.putExtra("img_gallery_left", iArr[0]);
        intent.putExtra("img_gallery_top", iArr[1]);
        intent.putExtra("img_gallery_width", width);
        intent.putExtra("img_gallery_height", height);
    }

    public final void r(Intent intent, rs.b bVar, Context context, String str, String str2, boolean z16) {
        if (str == null) {
            str = "";
        }
        intent.putExtra("key_detail_fav_path", str);
        if (str2 == null) {
            str2 = "";
        }
        intent.putExtra("key_detail_fav_thumb_path", str2);
        intent.putExtra("key_detail_fav_video_duration", bVar.f348870e.t());
        xn4.h hVar = bVar.f348870e;
        intent.putExtra("key_detail_statExtStr", hVar.W());
        intent.putExtra("key_detail_is_data_exist", z16);
        intent.putExtra("key_detail_msg_uuid", hVar.J());
        intent.putExtra("params", this.f215885e.toJson().toString());
        intent.setClassName(context, "com.tencent.mm.plugin.fav.ui.detail.FavoriteVideoPlayUI");
        if (((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Ta(new RepairerConfigMediaGalleryUIRecord()) == 1) {
            intent.setClassName(context, "com.tencent.mm.ui.media.MediaGalleryContainerUI");
            d05.j0.a(intent, h25.h.class);
        }
        Activity activity = context instanceof Activity ? (Activity) context : null;
        if (activity != null) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(1);
            arrayList.add(intent);
            Collections.reverse(arrayList);
            ie0.a.k(activity, arrayList.toArray(), "com/tencent/mm/feature/appmsg/ui/item/RecordDetailVideoItemConvert", "gotoVideoPlay", "(Landroid/content/Intent;Lcom/tencent/mm/feature/appmsg/record/detail/RecordDetailItem;Landroid/content/Context;Ljava/lang/String;Ljava/lang/String;Z)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
    }
}
