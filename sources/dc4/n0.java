package dc4;

import android.graphics.Bitmap;
import android.graphics.Rect;
import android.os.Bundle;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.recordvideo.jumper.VideoCaptureReportInfo;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x3;
import java.io.IOException;
import java.util.Iterator;
import java.util.LinkedList;
import wq4.c40;
import wq4.fd;
import wq4.wa6;

/* loaded from: classes13.dex */
public final class n0 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ di5.l f210040d;

    /* renamed from: e */
    public final /* synthetic */ c40 f210041e;

    /* renamed from: f */
    public final /* synthetic */ q0 f210042f;

    /* renamed from: g */
    public final /* synthetic */ Rect f210043g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n0(di5.l lVar, c40 c40Var, q0 q0Var, Rect rect) {
        super(1);
        this.f210040d = lVar;
        this.f210041e = c40Var;
        this.f210042f = q0Var;
        this.f210043g = rect;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws IOException {
        VideoCaptureReportInfo videoCaptureReportInfo;
        VideoCaptureReportInfo videoCaptureReportInfo2;
        Bundle bundle;
        Bitmap bitmap = (Bitmap) obj;
        int i16 = 0;
        this.f210040d.invoke(Boolean.valueOf(bitmap != null));
        if (bitmap == null) {
            m2.e("MicroMsg.TimelineEditorRemuxPlugin", "saveThumbBitmap error", null);
        } else {
            c40 c40Var = this.f210041e;
            LinkedList<wa6> tracks = c40Var.f396126d;
            kotlin.jvm.internal.o.f(tracks, "tracks");
            long j16 = 0;
            long j17 = 0;
            for (wa6 wa6Var : tracks) {
                int i17 = wa6Var.f413245e;
                if (i17 == 2 || i17 == 1) {
                    j17 += wa6Var.f413249i - wa6Var.f413248h;
                }
            }
            LinkedList baseItemData = c40Var.f396133n.f395297e;
            kotlin.jvm.internal.o.f(baseItemData, "baseItemData");
            Iterator it = baseItemData.iterator();
            int i18 = 0;
            int i19 = 0;
            while (it.hasNext()) {
                int i26 = ((fd) it.next()).f398978d;
                kj3.e eVar = kj3.e.f290623e;
                if (i26 == 2) {
                    i18++;
                } else if (i26 == 1) {
                    i19++;
                }
            }
            yi3.h hVar = yi3.h.f437076a;
            hVar.n("KEY_VIDEO_CROP_DURATION_MS_INT", Long.valueOf(j17));
            hVar.n("KEY_ADD_EMOJI_COUNT_INT", Integer.valueOf(i18));
            hVar.n("KEY_ADD_TEXT_COUNT_INT", Integer.valueOf(i19));
            gi3.e eVar2 = gi3.e.f247261c;
            eVar2.f247263b.putByteArray("video_composition", c40Var.toByteArray());
            Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
            q0 q0Var = this.f210042f;
            RecordConfigProvider recordConfigProvider = q0Var.f210068h;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            com.tencent.mm.sdk.platformtools.x.z0(bitmap, 60, compressFormat, recordConfigProvider.C, true);
            Boolean bool = Boolean.TRUE;
            RecordConfigProvider recordConfigProvider2 = q0Var.f210068h;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", recordConfigProvider2.C, -1L, Boolean.FALSE, hVar.l());
            fn0.b bVar = q0Var.f210069i;
            Bundle bundle2 = eVar2.f247263b;
            if (bVar != null && (bundle = bVar.f231936n) != null) {
                byte[] byteArray = bundle.getByteArray("KEY_POST_VIDEO_TEMPLATE");
                bundle2.putByteArray("KEY_POST_VIDEO_TEMPLATE", byteArray);
                if (byteArray != null) {
                    gc4.a.f237246a.a(2);
                }
            }
            bundle2.putParcelableArrayList("KEY_POST_HALF_RECT_LIST", ph5.c0.d(this.f210043g));
            RecordConfigProvider recordConfigProvider3 = q0Var.f210068h;
            if (recordConfigProvider3 != null && (videoCaptureReportInfo2 = recordConfigProvider3.I) != null) {
                i16 = videoCaptureReportInfo2.f146481i;
            }
            bundle2.putInt("key_ref_enter_scene", i16);
            RecordConfigProvider recordConfigProvider4 = q0Var.f210068h;
            if (recordConfigProvider4 != null && (videoCaptureReportInfo = recordConfigProvider4.I) != null) {
                j16 = videoCaptureReportInfo.f146480h;
            }
            bundle2.putLong("key_ref_feed_id", j16);
            eVar2.a(q0Var.f210067g, captureDataManager$CaptureVideoNormalModel);
            eVar2.d(true, hVar.l());
            uh3.y yVar = q0Var.f210070m;
            if (yVar != null) {
                vh3.h hVar2 = (vh3.h) yVar;
                m2.j("MicroMsg.RecordUIRouter", "onDestroy " + hVar2.f381806g, null);
                x3.h(new vh3.f(hVar2));
            }
        }
        return oh5.f0.f319900a;
    }
}
