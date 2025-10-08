package tc4;

import android.graphics.Bitmap;
import bv4.n0;
import com.tencent.mm.plugin.vlog.ui.video.textstatus.RecordTextStatusEditVideoPluginLayout;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x3;
import com.tencent.mm.vfs.w6;
import e50.i;
import f50.l;
import java.io.IOException;
import kk3.d0;
import kk3.e0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;
import oh5.f0;
import org.json.JSONException;

/* loaded from: classes10.dex */
public final class a extends q implements di5.q {

    /* renamed from: d */
    public final /* synthetic */ fn0.b f363601d;

    /* renamed from: e */
    public final /* synthetic */ RecordTextStatusEditVideoPluginLayout f363602e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(fn0.b bVar, RecordTextStatusEditVideoPluginLayout recordTextStatusEditVideoPluginLayout) {
        super(3);
        this.f363601d = bVar;
        this.f363602e = recordTextStatusEditVideoPluginLayout;
    }

    @Override // di5.q
    public Object invoke(Object obj, Object obj2, Object obj3) throws JSONException, IOException {
        int i16;
        String mixVideo = (String) obj;
        String mixThumb = (String) obj2;
        boolean zBooleanValue = ((Boolean) obj3).booleanValue();
        o.g(mixVideo, "mixVideo");
        o.g(mixThumb, "mixThumb");
        m2.j("MicroMsg.TextStatusEditVideoPluginLayout", "is in main thread:" + x3.e(), null);
        if (zBooleanValue) {
            fn0.b bVar = this.f363601d;
            if (w6.k(bVar != null ? bVar.f231923a : null)) {
                e0 e0Var = e0.f290924a;
                o.d(bVar);
                d0 d0VarA = e0Var.a(bVar.f231923a);
                if (d0VarA != null) {
                    int iSa = ((oy1.e) ((iw1.e0) n0.c(iw1.e0.class))).sa(iw1.d0.clicfg_text_state_image_size, 1920);
                    int i17 = d0VarA.f290913b;
                    int i18 = d0VarA.f290912a;
                    if (i18 > i17) {
                        i16 = iSa;
                        iSa = (i17 * iSa) / i18;
                    } else {
                        i16 = (i18 * iSa) / i17;
                    }
                    StringBuilder sb6 = new StringBuilder("outputHeight:");
                    sb6.append(iSa);
                    sb6.append(" outputWidth:");
                    sb6.append(i16);
                    sb6.append(" startTime:");
                    int i19 = RecordTextStatusEditVideoPluginLayout.f166051l1;
                    RecordTextStatusEditVideoPluginLayout recordTextStatusEditVideoPluginLayout = this.f363602e;
                    sb6.append(recordTextStatusEditVideoPluginLayout.getPreviewPlugin().f290164o);
                    m2.j("MicroMsg.TextStatusEditVideoPluginLayout", sb6.toString(), null);
                    l lVar = (l) n0.c(l.class);
                    String str = bVar.f231923a;
                    long j16 = recordTextStatusEditVideoPluginLayout.getPreviewPlugin().f290164o;
                    ((i) lVar).getClass();
                    Bitmap bitmapQ = s63.d.q(str, j16);
                    if (iSa < i17 || i16 < i18) {
                        Bitmap bitmapCreateScaledBitmap = Bitmap.createScaledBitmap(bitmapQ, i16, iSa, true);
                        bitmapQ.recycle();
                        bitmapQ = bitmapCreateScaledBitmap;
                    }
                    if (bitmapQ != null) {
                        w6.h(mixThumb);
                        x.z0(bitmapQ, 100, Bitmap.CompressFormat.JPEG, mixThumb, true);
                    }
                }
            }
        }
        return f0.f319900a;
    }
}
