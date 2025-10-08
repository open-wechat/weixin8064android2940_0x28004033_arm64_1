package ki3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.ui.gk;
import java.util.ArrayList;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class a3 implements View.OnClickListener, r2 {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f289938d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f289939e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f289940f;

    /* renamed from: g, reason: collision with root package name */
    public int f289941g;

    public a3(ImageView view, ui3.z status) {
        kotlin.jvm.internal.o.g(view, "view");
        kotlin.jvm.internal.o.g(status, "status");
        this.f289938d = view;
        this.f289939e = status;
        view.setOnClickListener(this);
        view.setImageDrawable(gk.e(view.getContext(), R.raw.icons_filled_album, -1));
        this.f289940f = true;
    }

    @Override // ki3.r2
    public void onActivityResult(int i16, int i17, Intent intent) {
        String str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordAlbumPlugin", "onActivityResult requestCode:" + i16 + " resultCode:" + i17 + " data:" + intent, null);
        if (i16 == 1000) {
            if (i17 == -1) {
                Bundle bundle = new Bundle();
                ArrayList<String> stringArrayListExtra = intent != null ? intent.getStringArrayListExtra("key_select_video_list") : null;
                ArrayList<String> stringArrayListExtra2 = intent != null ? intent.getStringArrayListExtra("key_select_image_list") : null;
                bundle.putInt("PARAM_ROUTER_INT", vh3.h.f381799l.a(-1, stringArrayListExtra2, stringArrayListExtra));
                bundle.putStringArrayList("PARAM_VIDEO_LIST", stringArrayListExtra);
                bundle.putStringArrayList("PARAM_PHOTO_LIST", stringArrayListExtra2);
                this.f289939e.l(ui3.y.f373244t, bundle);
                return;
            }
            return;
        }
        if (i16 == 1001 && i17 == -1) {
            ArrayList<String> stringArrayListExtra3 = intent != null ? intent.getStringArrayListExtra("CropImage_OutputPath_List") : null;
            Integer numValueOf = stringArrayListExtra3 != null ? Integer.valueOf(stringArrayListExtra3.size()) : null;
            kotlin.jvm.internal.o.d(numValueOf);
            if (numValueOf.intValue() > 0) {
                String str2 = stringArrayListExtra3.get(0);
                kotlin.jvm.internal.o.f(str2, "get(...)");
                str = str2;
            } else {
                str = "";
            }
            String str3 = str;
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordAlbumPlugin", "onActivityResult outputPhotoPath:".concat(str3), null);
            gi3.e eVar = gi3.e.f247261c;
            Context context = this.f289938d.getContext();
            Boolean bool = Boolean.TRUE;
            eVar.a(context, new CaptureDataManager$CaptureVideoNormalModel(bool, "", str3, -1L, bool, null));
        }
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) throws JSONException {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/recordvideo/plugin/RecordAlbumPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RecordAlbumPlugin", "click RecordAlbumPlugin", null);
        Intent intent = new Intent();
        int i16 = this.f289941g;
        fi3.b bVar = fi3.b.f229606b;
        ImageView imageView = this.f289938d;
        if (i16 == 3) {
            intent.putExtra("key_edit_video_max_time_length", ((fi3.a) bVar.a()).f229605i);
            intent.putExtra("key_edit_text_color", "#0E9CE6");
            intent.putExtra("key_can_select_video_and_pic", !(rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || ((oy1.e) ((iw1.e0) bv4.n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_story_enable_vlog, false)));
            if (((fi3.a) bVar.a()).f229603g) {
                Context context = imageView.getContext();
                kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
                g7.c((Activity) context, 1000, 9, 22, 3, false, intent);
            } else {
                Context context2 = imageView.getContext();
                kotlin.jvm.internal.o.e(context2, "null cannot be cast to non-null type android.app.Activity");
                g7.c((Activity) context2, 1000, 1, 22, 2, false, intent);
            }
            yi3.h.f437079d.f57955k = 0L;
        } else if (i16 == 11) {
            intent.putExtra("album_business_tag", "album_business_media");
            Context context3 = imageView.getContext();
            kotlin.jvm.internal.o.e(context3, "null cannot be cast to non-null type android.app.Activity");
            g7.c((Activity) context3, 1000, 9, 25, 3, false, intent);
        } else if (i16 == 15) {
            intent.putExtra("key_edit_video_max_time_length", ((fi3.a) bVar.a()).f229605i);
            intent.putExtra("key_edit_text_color", "#0E9CE6");
            Context context4 = imageView.getContext();
            kotlin.jvm.internal.o.e(context4, "null cannot be cast to non-null type android.app.Activity");
            g7.c((Activity) context4, 1000, 1, 22, 3, false, intent);
            yi3.h.f437079d.f57955k = 0L;
        } else if (i16 != 16) {
            intent.putExtra("album_business_tag", "album_business_media");
            Context context5 = imageView.getContext();
            kotlin.jvm.internal.o.e(context5, "null cannot be cast to non-null type android.app.Activity");
            g7.c((Activity) context5, 1000, 1, 23, 3, false, intent);
        } else {
            intent.putExtra("album_business_tag", "album_business_media");
            Context context6 = imageView.getContext();
            kotlin.jvm.internal.o.e(context6, "null cannot be cast to non-null type android.app.Activity");
            g7.c((Activity) context6, 1001, 1, 29, 1, false, intent);
        }
        yi3.h.f437076a.d(4);
        yi3.h.f437082g.f58029j = 1L;
        ie0.a.h(this, "com/tencent/mm/plugin/recordvideo/plugin/RecordAlbumPlugin", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }

    @Override // ki3.r2
    public void setVisibility(int i16) {
        if (this.f289940f) {
            this.f289938d.setVisibility(i16);
        }
    }
}
