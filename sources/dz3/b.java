package dz3;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.os.Bundle;
import android.os.Looper;
import android.os.Parcelable;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.sns.model.l4;
import com.tencent.mm.plugin.sns.ui.SnsTimeLineUI;
import com.tencent.mm.plugin.sns.ui.SnsUploadUI;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.pluginsdk.ui.tools.g7;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import com.tencent.mm.vfs.w6;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import kk3.u0;
import kotlin.coroutines.Continuation;
import pw3.x0;
import rg0.j1;
import tw4.h4;
import tw4.u7;
import yy0.o1;

/* loaded from: classes4.dex */
public final class b implements c {

    /* renamed from: a, reason: collision with root package name */
    public final Context f217569a;

    public b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f217569a = context;
    }

    @Override // dz3.c
    public h4 a() {
        SnsMethodCalculate.markStartTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        int iType = type();
        Context context = this.f217569a;
        h4 h4Var = new h4(context, iType, 0);
        h4Var.f367656i = is4.a.r(context, R.string.f46386uc);
        SnsMethodCalculate.markEndTimeMs("buildMenuItem", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        return h4Var;
    }

    @Override // dz3.c
    public Object b(di5.l lVar, Continuation continuation) {
        int i16;
        SnsMethodCalculate.markStartTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        boolean zL = j1.u().l();
        oh5.f0 f0Var = oh5.f0.f319900a;
        Context context = this.f217569a;
        if (!zL) {
            u7.k(context, null);
            SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
            return f0Var;
        }
        lVar.invoke(Boolean.TRUE);
        if (wk5.i0.n(context.getSharedPreferences(a3.e(), 0).getString("gallery", "1"), "0", true)) {
            g7.g((Activity) context, 2, null);
        } else {
            int iB = ((com.tencent.mm.plugin.zero.a) ((eo4.e) j1.s(eo4.e.class))).b().b("SnsCanPickVideoFromAlbum", 1);
            m2.j("MicroMsg.AlbumEntrance", "takeVideo %d", new Integer(iB));
            boolean z16 = o1.f440449a;
            int i17 = iB != 0 ? 3 : 1;
            Intent intent = new Intent();
            boolean zNa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).Na(iw1.d0.clicfg_sns_enable_vlog, false);
            ((fs0.g) n0.c(fs0.g.class)).getClass();
            boolean zH = ps0.o.f330478a.h();
            boolean zA = fz3.e.f234392a.a();
            intent.putExtra("Gallery_LivePhoto_Need_Query", zA);
            m2.j("MicroMsg.AlbumEntrance", "enableSnsTemplate: " + zH + " canPostLivePhoto: " + zA, null);
            if (zH) {
                int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_sns_publish_template_media_num, 20);
                m2.j("MicroMsg.SnsTemplateExptConfig", "getPublishTemplateMediaNum: " + iSa, null);
                i16 = iSa;
            } else {
                i16 = 9;
            }
            intent.putExtra("key_can_select_video_and_pic", !(j1.u().d().r(y2.USERINFO_TOP_STORY_VLOG_ENABLE_INT, 0) == 1 || zNa || zH));
            intent.putExtra("key_edit_video_max_time_length", mu0.r.Ka().Ra().f66757h);
            intent.putExtra("key_sns_publish_template", zH);
            intent.putExtra("key_filter_hdr_video", zH);
            intent.putExtra("gallery_report_tag", 4);
            intent.putExtra("key_check_third_party_video", true);
            intent.putExtra("KSnsFrom", 1);
            intent.putExtra("record_video_is_sight_capture", true);
            com.tencent.mm.plugin.sns.statistics.c0.f155083a.c(14);
            Activity activity = (Activity) context;
            Boolean bool = SnsTimeLineUI.f157678r2;
            SnsMethodCalculate.markStartTimeMs("isCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            boolean zI = pg.a.i("clicfg_sns_cancel_camera_sheet", false);
            SnsMethodCalculate.markEndTimeMs("isCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            g7.c(activity, 14, i16, 4, i17, zI, intent);
            SnsMethodCalculate.markStartTimeMs("isCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            boolean zI2 = pg.a.i("clicfg_sns_cancel_camera_sheet", false);
            SnsMethodCalculate.markEndTimeMs("isCancelCameraSheet", "com.tencent.mm.plugin.sns.ui.SnsTimeLineUI");
            if (zI2) {
                activity.overridePendingTransition(R.anim.f34704df, R.anim.f34573p);
            }
        }
        SnsMethodCalculate.markEndTimeMs("handleSelect", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        return f0Var;
    }

    @Override // dz3.c
    public void onActivityResult(int i16, int i17, Intent intent) throws IOException {
        Bitmap frameAtTime;
        Bundle bundleExtra;
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        if (i17 != -1 || intent == null) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
            return;
        }
        if (i16 == 14) {
            com.tencent.mm.plugin.sns.statistics.b0 b0Var = com.tencent.mm.plugin.sns.statistics.c0.f155083a;
            Context context = this.f217569a;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            b0Var.g((Activity) context);
            Intent intent2 = new Intent(context, (Class<?>) SnsUploadUI.class);
            intent2.putExtra("KSnsFrom", 14);
            new q3(Looper.getMainLooper()).post(a.f217567d);
            ArrayList<String> stringArrayListExtra = intent.getStringArrayListExtra("key_select_video_list");
            x0.B0(intent.getStringExtra("KSEGMENTMEDIAEDITID"));
            if ((stringArrayListExtra != null && stringArrayListExtra.size() > 0) || !x8.K0(intent.getStringExtra("K_SEGMENTVIDEOPATH"))) {
                String stringExtra = (stringArrayListExtra == null || stringArrayListExtra.size() <= 0) ? intent.getStringExtra("K_SEGMENTVIDEOPATH") : stringArrayListExtra.get(0);
                String stringExtra2 = intent.getStringExtra("KSEGMENTVIDEOTHUMBPATH");
                if (x8.K0(stringExtra2) || !w6.k(stringExtra2)) {
                    String str = l4.ma() + w6.q(stringExtra);
                    fo.d dVar = new fo.d();
                    try {
                        try {
                            dVar.setDataSource(stringExtra);
                            je0.a aVar = new je0.a();
                            ThreadLocal threadLocal = je0.c.f279565a;
                            aVar.c(0L);
                            ie0.a.d(dVar, aVar.b(), "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/AlbumEntrance", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                            je0.c.f279565a.set(aVar);
                            long jLongValue = ((Long) aVar.a(0)).longValue();
                            je0.c.a();
                            frameAtTime = dVar.getFrameAtTime(jLongValue);
                            ie0.a.e(dVar, frameAtTime, "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/AlbumEntrance", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "getFrameAtTime", "(J)Landroid/graphics/Bitmap;");
                        } catch (Exception e16) {
                            m2.e("MicroMsg.AlbumEntrance", "savebitmap error %s", e16.getMessage());
                        }
                        if (frameAtTime == null) {
                            m2.e("MicroMsg.AlbumEntrance", "get bitmap error", null);
                            try {
                                dVar.release();
                            } catch (Exception unused) {
                            }
                            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
                            return;
                        } else {
                            m2.j("MicroMsg.AlbumEntrance", "getBitmap1 %d %d", Integer.valueOf(frameAtTime.getWidth()), Integer.valueOf(frameAtTime.getHeight()));
                            com.tencent.mm.sdk.platformtools.x.z0(frameAtTime, 80, Bitmap.CompressFormat.JPEG, str, true);
                            BitmapFactory.Options optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(str);
                            m2.j("MicroMsg.AlbumEntrance", "getBitmap2 %d %d", Integer.valueOf(optionsJ0.outWidth), Integer.valueOf(optionsJ0.outHeight));
                            try {
                                dVar.release();
                            } catch (Exception unused2) {
                            }
                            stringExtra2 = str;
                        }
                    } catch (Throwable th6) {
                        try {
                            dVar.release();
                        } catch (Exception unused3) {
                        }
                        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
                        throw th6;
                    }
                }
                m2.j("MicroMsg.AlbumEntrance", "video path %s thumb path %s and %s %s ", stringExtra, stringExtra2, Long.valueOf(w6.l(stringExtra)), Long.valueOf(w6.l(stringExtra2)));
                intent2.putExtra("key_extra_data", intent.getBundleExtra("key_extra_data"));
                intent2.putExtra("KSightPath", stringExtra);
                intent2.putExtra("KSightThumbPath", stringExtra2);
                intent2.putExtra("sight_md5", w6.q(stringExtra));
                intent2.putExtra("KSnsPostManu", true);
                intent2.putExtra("KTouchCameraTime", x8.i1());
                intent2.putExtra("Ksnsupload_type", 14);
                intent2.putExtra("KSnsVideoTempalteInfo", intent.getByteArrayExtra("key_video_template_info"));
                if (intent.hasExtra("key_extra_data") && (bundleExtra = intent.getBundleExtra("key_extra_data")) != null && bundleExtra.containsKey("key_composition_info")) {
                    intent2.putExtra("key_composition_info", bundleExtra.getByteArray("key_composition_info"));
                }
                intent2.putExtra("Kis_take_photo", false);
                u0.f291005a.b(intent2, intent);
                Context context2 = this.f217569a;
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent2);
                Collections.reverse(arrayList);
                ie0.a.d(context2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/AlbumEntrance", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context2.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context2, "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/AlbumEntrance", "onActivityResult", "(IILandroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
                return;
            }
            ArrayList<String> stringArrayListExtra2 = intent.getStringArrayListExtra("CropImage_OutputPath_List");
            ArrayList<? extends Parcelable> parcelableArrayListExtra = intent.getParcelableArrayListExtra("key_select_multi_pic_item");
            StringBuilder sb6 = new StringBuilder("imagePathSize: ");
            sb6.append(stringArrayListExtra2 != null ? Integer.valueOf(stringArrayListExtra2.size()) : null);
            sb6.append(" liveItemList: ");
            sb6.append(parcelableArrayListExtra != null ? Integer.valueOf(parcelableArrayListExtra.size()) : null);
            m2.j("MicroMsg.AlbumEntrance", sb6.toString(), null);
            if (stringArrayListExtra2 == null || stringArrayListExtra2.isEmpty()) {
                if (parcelableArrayListExtra == null || parcelableArrayListExtra.isEmpty()) {
                    m2.j("MicroMsg.AlbumEntrance", "no image selected", null);
                    SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
                    return;
                }
            }
            if (!(stringArrayListExtra2 == null || stringArrayListExtra2.isEmpty())) {
                b0Var.e(stringArrayListExtra2);
            }
            ArrayList<String> arrayList2 = new ArrayList<>();
            intent2.putExtra("KSnsPostManu", true);
            intent2.putExtra("KTouchCameraTime", x8.i1());
            int intExtra = intent.getIntExtra("CropImage_filterId", 0);
            intent2.putExtra("sns_kemdia_path_list", stringArrayListExtra2);
            if (fz3.d.f234378a.t()) {
                intent2.putParcelableArrayListExtra("KMulti_Pic_Item_List", parcelableArrayListExtra);
            }
            intent2.putExtra("KFilterId", intExtra);
            intent2.putStringArrayListExtra("sns_media_latlong_list", arrayList2);
            intent2.getIntExtra("Ksnsupload_type", -1);
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList3.add(6);
            arrayList3.add(intent2);
            Collections.reverse(arrayList3);
            ie0.a.k((Activity) context, arrayList3.toArray(), "com/tencent/mm/plugin/sns/ui/improve/component/toolbar/AlbumEntrance", "onActivityResult", "(IILandroid/content/Intent;)V", "android/app/Activity", "startActivityForResult", "(Landroid/content/Intent;I)V");
        }
        SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
    }

    @Override // dz3.c
    public boolean show() {
        SnsMethodCalculate.markStartTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        SnsMethodCalculate.markEndTimeMs("show", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        return true;
    }

    @Override // dz3.c
    public int type() {
        SnsMethodCalculate.markStartTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        int iH = d.f217573f.h();
        SnsMethodCalculate.markEndTimeMs("type", "com.tencent.mm.plugin.sns.ui.improve.component.toolbar.AlbumEntrance");
        return iH;
    }
}
