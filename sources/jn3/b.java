package jn3;

import android.os.Bundle;
import com.tencent.mm.plugin.scanner.model.i1;
import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b implements i1 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f281447d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f281448e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ int f281449f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ f f281450g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ long f281451h;

    public b(g gVar, String str, int i16, int i17, f fVar, long j16) {
        this.f281447d = str;
        this.f281448e = i16;
        this.f281449f = i17;
        this.f281450g = fVar;
        this.f281451h = j16;
    }

    @Override // java.lang.Runnable
    public void run() {
        try {
            byte[] bArrB = ho3.l.b(this.f281447d, this.f281448e, -1, null);
            if (!(bArrB != null && bArrB.length <= 122880)) {
                m2.e("MicroMsg.AiScanImageDecodeQueueNew", "compressImage failed", null);
                f fVar = this.f281450g;
                if (fVar != null) {
                    fVar.b(this.f281451h, this.f281449f, 1, "");
                    return;
                }
                return;
            }
            m2.j("MicroMsg.AiScanImageDecodeQueueNew", "compressImage success final data length: %d", Integer.valueOf(bArrB.length));
            Bundle bundle = new Bundle();
            bundle.putInt("scan_source", this.f281449f);
            bundle.putInt("key_scan_goods_mode", 1);
            bundle.putBoolean("result_is_best_img", true);
            bundle.putByteArray("result_best_img", bArrB);
            f fVar2 = this.f281450g;
            if (fVar2 != null) {
                fVar2.a(this.f281451h, bundle);
            }
        } catch (Exception e16) {
            m2.n("MicroMsg.AiScanImageDecodeQueueNew", e16, "decodeFile exception", new Object[0]);
        }
    }
}
