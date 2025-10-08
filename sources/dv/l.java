package dv;

import android.content.Context;
import android.content.Intent;
import androidx.activity.ComponentActivity;
import bv4.n0;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.nk;
import iw1.d0;
import iw1.e0;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.jvm.internal.f0;
import kotlinx.coroutines.internal.b0;
import kotlinx.coroutines.p1;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import vj.u7;

/* loaded from: classes.dex */
public final class l {

    /* renamed from: a */
    public static final l f216220a = new l();

    /* renamed from: b */
    public static final x0 f216221b = y0.a(p1.f293216c.plus(r3.a(null, 1, null)));

    public final void a(Context context, int i16, int i17, boolean z16, di5.l asyncResult, boolean z17) {
        kotlin.jvm.internal.o.g(asyncResult, "asyncResult");
        m2.j("MicroMsg.BizFlutterSelectPhotoHandler", "jumpMediaTabPicker: " + i17 + ", " + context, null);
        if (context instanceof ComponentActivity) {
            boolean z18 = i17 <= 1;
            ((br.q) ((u7) n0.c(u7.class))).getClass();
            boolean z19 = z16 && oo.b.f321165e;
            Intent intent = new Intent();
            intent.putExtra("max_select_count", i17);
            intent.putExtra("query_media_type", 1);
            intent.putExtra("query_source_type", i16);
            intent.putExtra("show_header_view", false);
            intent.putExtra("key_can_select_video_and_pic", false);
            intent.putExtra("key_force_hide_smart_gallery_entry", true);
            intent.putExtra("key_send_raw_image", ((oy1.e) ((e0) n0.c(e0.class))).sa(d0.clicfg_biz_publish_select_origin_image, 0) == 1);
            ((br.q) ((u7) n0.c(u7.class))).getClass();
            boolean z26 = oo.b.f321165e;
            if (z19 && z26) {
                intent.putExtra("Gallery_LivePhoto_Need_Query", true);
            }
            intent.addFlags(67108864);
            intent.setClassName(a3.f181961b, "com.tencent.mm.plugin.gallery.ui.GalleryEntryUI");
            ArrayList arrayList = new ArrayList();
            arrayList.add(new oh5.l(1, intent));
            if (!z18) {
                Intent intent2 = new Intent();
                intent2.putExtra("album_select_count_limit", i17);
                arrayList.add(new oh5.l(3, intent2));
            }
            RecordConfigProvider recordConfigProvider = new RecordConfigProvider();
            recordConfigProvider.f146467s = Boolean.TRUE;
            Boolean bool = Boolean.FALSE;
            recordConfigProvider.f146468t = bool;
            recordConfigProvider.f146470v = bool;
            recordConfigProvider.a(0, "com.tencent.mm.plugin.recordvideo.plugin.parent.MediaTabCameraKitPluginLayout");
            recordConfigProvider.M.putBoolean("key_forbit_edit_inset_layout", true);
            Intent intent3 = new Intent();
            intent3.putExtra("KEY_PARAMS_CONFIG", recordConfigProvider);
            intent3.putExtra("KEY_PARAMS_TO_WHERE", 0);
            intent3.putExtra("key_params_pageid", "MediaTabCaptureUI");
            arrayList.add(new oh5.l(2, intent3));
            f0 f0Var = new f0();
            if (z17 && !z18) {
                Iterator it = arrayList.iterator();
                int i18 = 0;
                while (true) {
                    if (!it.hasNext()) {
                        i18 = -1;
                        break;
                    } else {
                        if (((Number) ((oh5.l) it.next()).f319907d).intValue() == 3) {
                            break;
                        } else {
                            i18++;
                        }
                    }
                }
                if (i18 != -1) {
                    f0Var.f292775d = i18;
                }
            }
            int i19 = i16 == 45 ? 5 : 1;
            ((ComponentActivity) context).getIntent().putExtra("intent_bottom_navigationbar_height", nk.c(context));
            kotlinx.coroutines.l.d(f216221b, b0.f293133a, null, new j(context, i19, arrayList, f0Var, z16, asyncResult, null), 2, null);
        }
    }
}
