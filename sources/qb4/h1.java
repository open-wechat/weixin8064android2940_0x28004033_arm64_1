package qb4;

import android.graphics.Bitmap;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.plugin.sight.base.SightVideoJNI;
import com.tencent.mm.plugin.vlog.ui.MultiVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import java.io.IOException;
import wq4.b40;
import wq4.c40;

/* loaded from: classes13.dex */
public final class h1 extends kotlin.jvm.internal.q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ MultiVideoPluginLayout f335302d;

    /* renamed from: e */
    public final /* synthetic */ String f335303e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public h1(MultiVideoPluginLayout multiVideoPluginLayout, String str) {
        super(3);
        this.f335302d = multiVideoPluginLayout;
        this.f335303e = str;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws IOException {
        boolean zBooleanValue = ((Boolean) obj).booleanValue();
        c40 c40Var = (c40) obj2;
        Bitmap bitmap = (Bitmap) obj3;
        MultiVideoPluginLayout multiVideoPluginLayout = this.f335302d;
        multiVideoPluginLayout.A.z();
        multiVideoPluginLayout.J();
        if (zBooleanValue) {
            if (c40Var == null) {
                String outPath = this.f335303e;
                SightVideoJNI.optimizeMP4VFS(outPath);
                String str = outPath + "_thumb";
                kk3.c0 c0Var = kk3.c0.f290904a;
                kotlin.jvm.internal.o.f(outPath, "$outPath");
                c0Var.A(outPath, str, -1);
                kk3.d0 d0VarA = kk3.e0.f290924a.a(outPath);
                m2.j("MicroMsg.MultiVideoPluginLayout", "vlog video output path:" + outPath + " info:" + d0VarA, null);
                gi3.e.f247261c.a(multiVideoPluginLayout.getContext(), new CaptureDataManager$CaptureVideoNormalModel(Boolean.valueOf(zBooleanValue), this.f335303e, str, Long.valueOf(d0VarA != null ? d0VarA.f290914c : 0), Boolean.FALSE, yi3.h.f437076a.l()));
                fn0.b bVar = multiVideoPluginLayout.F;
                if (bVar != null && bVar.f231925c) {
                    z = true;
                }
                if (z) {
                    ((rd5.t0) rd5.t0.f344539d).g(new kk3.y(bVar));
                }
                if (multiVideoPluginLayout.A1) {
                    c0Var.r(outPath);
                }
            } else {
                Bitmap.CompressFormat compressFormat = Bitmap.CompressFormat.JPEG;
                RecordConfigProvider recordConfigProvider = multiVideoPluginLayout.E;
                kotlin.jvm.internal.o.d(recordConfigProvider);
                com.tencent.mm.sdk.platformtools.x.z0(bitmap, 60, compressFormat, recordConfigProvider.C, true);
                Boolean bool = Boolean.TRUE;
                RecordConfigProvider recordConfigProvider2 = multiVideoPluginLayout.E;
                kotlin.jvm.internal.o.d(recordConfigProvider2);
                CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel = new CaptureDataManager$CaptureVideoNormalModel(bool, "", recordConfigProvider2.C, -1L, Boolean.FALSE, yi3.h.f437076a.l());
                b40 b40Var = c40Var.f396133n;
                fn0.b bVar2 = multiVideoPluginLayout.F;
                b40Var.f395298f = bVar2 != null ? bVar2.f231925c : false;
                gi3.e eVar = gi3.e.f247261c;
                eVar.f247263b.putByteArray("video_composition", c40Var.toByteArray());
                eVar.a(multiVideoPluginLayout.getContext(), captureDataManager$CaptureVideoNormalModel);
            }
            gi3.e.f247261c.d(true, yi3.h.f437076a.l());
        } else {
            m2.j("MicroMsg.MultiVideoPluginLayout", " export failed", null);
            MultiVideoPluginLayout.G(this.f335302d, false, false, 0L, 7, null);
            multiVideoPluginLayout.f165819v.onResume();
            ah0.v.V(new g1(multiVideoPluginLayout));
        }
        return oh5.f0.f319900a;
    }
}
