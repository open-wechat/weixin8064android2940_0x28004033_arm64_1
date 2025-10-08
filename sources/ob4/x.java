package ob4;

import android.media.MediaFormat;
import com.tencent.mm.plugin.mmsight.segment.FFmpegMetadataRetriever;
import com.tencent.mm.plugin.report.service.g0;
import com.tencent.mm.plugin.vlog.model.l1;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.vfs.w6;
import gm0.d0;
import kk3.c0;
import oh5.f0;

/* loaded from: classes13.dex */
public final class x extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ y f317735d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public x(y yVar) {
        super(0);
        this.f317735d = yVar;
    }

    @Override // di5.a
    public Object invoke() throws Exception {
        MediaFormat mediaFormat;
        String str;
        boolean z16;
        im0.f lVar;
        boolean z17;
        y yVar = this.f317735d;
        int i16 = yVar.f317738c.f152663a;
        l1 l1Var = yVar.f317737b;
        if (l1Var.f165595k <= 0) {
            l1Var.f165595k = 1;
        }
        if (l1Var.f165594j <= 0) {
            l1Var.f165594j = 44100;
        }
        if (!w6.k(yVar.f317745j)) {
            m2.j("MicroMsg.VLogRemuxer", "local has no music ,musicPath:" + yVar.f317745j + "  and set Mute", null);
            yVar.f317746k = true;
        } else if (yVar.f317737b.f165586b == 0) {
            m2.j("MicroMsg.VLogRemuxer", "mix silent, ignore remuxMusic", null);
            yVar.f317746k = true;
        } else {
            m2.j("MicroMsg.VLogRemuxer", "remuxMusic, mixType:" + yVar.f317737b.f165586b + " musicPath:" + yVar.f317745j, null);
            String str2 = yVar.f317745j;
            if (str2 != null) {
                km0.a aVar = new km0.a(str2);
                if (aVar.f291476k) {
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxMusicMediaExtractorCreateFailed", null);
                    g0.INSTANCE.B(986L, 15L, 1L);
                    m2.e("MicroMsg.VLogRemuxer", "markRemuxMusicMediaExtractorCreateFailed", null);
                    yVar.f317746k = true;
                    yVar.b();
                    di5.r rVar = yVar.f317754s;
                    if (rVar != null) {
                        rVar.E("", "", Boolean.FALSE, 2);
                    }
                } else {
                    yVar.f317743h = aVar;
                    mediaFormat = aVar.f291471f;
                }
            } else {
                mediaFormat = null;
            }
            g gVar = new g(yVar.f317736a.f165603b);
            if (yVar.f317737b.f165586b == 1) {
                m2.j("MicroMsg.VLogRemuxer", "mix background, delete musicFile:" + yVar.f317745j, null);
                c0.f290904a.j(yVar.f317745j);
                yVar.f317745j = null;
                km0.a aVar2 = yVar.f317743h;
                if (aVar2 != null) {
                    aVar2.d();
                }
                yVar.f317743h = null;
                mediaFormat = gVar.A;
            }
            if (yVar.f317737b.f165586b == 3) {
                if (!gVar.f317704v.isEmpty()) {
                    m2.j("MicroMsg.VLogRemuxer", "has video mix all", null);
                    yVar.f317737b.f165586b = 3;
                } else {
                    m2.j("MicroMsg.VLogRemuxer", "do not have video mix music", null);
                    yVar.f317737b.f165586b = 2;
                }
            }
            l1 l1Var2 = yVar.f317737b;
            d0 d0Var = new d0(l1Var2.f165586b, l1Var2.f165594j, l1Var2.f165595k, new n(yVar));
            yVar.f317744i = d0Var;
            l1 l1Var3 = yVar.f317737b;
            if (l1Var3.f165586b == 2) {
                str = "MicroMsg.VLogRemuxer";
                d0Var.j(null, yVar.f317743h, 0L, l1Var3.f165585a);
                gVar.e();
                z16 = false;
            } else {
                str = "MicroMsg.VLogRemuxer";
                z16 = false;
                km0.a aVar3 = yVar.f317743h;
                long j16 = l1Var3.f165585a;
                m2.j("MicroMsg.MediaCodecAACCodec", "initWithBackgroundDecoder, backgroundDecoder:" + gVar + ", music:" + aVar3 + ", startTime:0, endTime:" + j16, null);
                try {
                    d0Var.f254320f = gVar;
                    gVar.f270858e = new gm0.t(d0Var);
                    gVar.f270859f = new gm0.u(d0Var);
                    if (aVar3 != null) {
                        if (eo.h.a(23)) {
                            lVar = new im0.h(aVar3, "music", 0L, j16 - 0, new gm0.v(d0Var), new gm0.w(d0Var));
                        } else {
                            d0Var.f254334t = true;
                            lVar = new im0.l(aVar3, "music", 0L, j16 - 0, new gm0.x(d0Var), new gm0.y(d0Var));
                        }
                        d0Var.f254319e = lVar;
                    }
                } catch (Exception e16) {
                    m2.n("MicroMsg.MediaCodecAACCodec", e16, "", new Object[0]);
                    m2.j("MicroMsg.MediaEditorIDKeyStat", "markRemuxAACDecoderInitFailed", null);
                    g0.INSTANCE.B(986L, 22L, 1L);
                    throw e16;
                }
            }
            if ((mediaFormat == null || mediaFormat.containsKey(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE)) ? z16 : true) {
                mediaFormat.setInteger(FFmpegMetadataRetriever.METADATA_KEY_VARIANT_BITRATE, yVar.f317737b.f165591g);
            }
            if (mediaFormat != null) {
                mediaFormat.setInteger("channel-count", yVar.f317737b.f165595k);
            }
            if (mediaFormat != null) {
                d0 d0Var2 = yVar.f317744i;
                if (d0Var2 != null) {
                    d0Var2.k(mediaFormat);
                }
                z17 = true;
            } else {
                z17 = z16;
            }
            if (z17) {
                d0 d0Var3 = yVar.f317744i;
                if (d0Var3 != null) {
                    d0Var3.m(new o(yVar));
                }
            } else {
                m2.e(str, "remuxMusic cannot init encoder, return", null);
                km0.a aVar4 = yVar.f317743h;
                if (aVar4 != null) {
                    aVar4.d();
                }
                yVar.f317746k = true;
                yVar.c();
            }
        }
        return f0.f319900a;
    }
}
