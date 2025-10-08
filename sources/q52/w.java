package q52;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import oe2.s4;
import xm2.oa;

/* loaded from: classes2.dex */
public class w implements oa {

    /* renamed from: d, reason: collision with root package name */
    public final Context f333304d;

    /* renamed from: e, reason: collision with root package name */
    public final FinderObject f333305e;

    /* renamed from: f, reason: collision with root package name */
    public final int f333306f;

    /* renamed from: g, reason: collision with root package name */
    public final int f333307g;

    public w(Context context, FinderObject finderObject, int i16, int i17) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(finderObject, "finderObject");
        this.f333304d = context;
        this.f333305e = finderObject;
        this.f333306f = i16;
        this.f333307g = i17;
    }

    @Override // xm2.oa
    public void B(int i16, int i17, s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
        m2.j("FinderOpenRedPacketEditPageHelper", "onProgressDownload offset:" + i16 + " total:" + i17, null);
    }

    @Override // xm2.oa
    public void D(int i16, s4 video, dm.g gVar) {
        kotlin.jvm.internal.o.g(video, "video");
        String path = video.getPath();
        b0 b0Var = b0.f333191a;
        boolean zA = b0Var.a(path);
        StringBuilder sb6 = new StringBuilder("onFinishDownload ret:");
        sb6.append(i16);
        sb6.append(" mediaId:");
        sb6.append(gVar != null ? gVar.f214923a : null);
        sb6.append(" videoPath:");
        sb6.append(path);
        sb6.append(" isFileLegal:");
        sb6.append(zA);
        sb6.append(" feedId:");
        sb6.append(ah0.v.t(this.f333305e.getId()));
        m2.j("FinderOpenRedPacketEditPageHelper", sb6.toString(), null);
        if (i16 == 0 && zA) {
            b0Var.c(this.f333304d, this.f333305e, path, this.f333306f, this.f333307g);
        } else {
            b0Var.b(this.f333304d, true);
        }
    }

    @Override // xm2.oa
    public void m(s4 video) {
        kotlin.jvm.internal.o.g(video, "video");
        m2.j("FinderOpenRedPacketEditPageHelper", "onStartDownload", null);
    }

    @Override // xm2.oa
    public void o(String mediaId, int i16, int i17) {
        kotlin.jvm.internal.o.g(mediaId, "mediaId");
        m2.j("FinderOpenRedPacketEditPageHelper", "onStopDownload mediaId:" + mediaId + " offset:" + i16 + " length:" + i17, null);
    }

    @Override // xm2.oa
    public void q(s4 video, dm.n nVar, dm.g gVar) {
        kotlin.jvm.internal.o.g(video, "video");
        m2.j("FinderOpenRedPacketEditPageHelper", "onStopDownload", null);
    }

    @Override // xm2.oa
    public void z(int i16, int i17, s4 video, boolean z16) {
        kotlin.jvm.internal.o.g(video, "video");
        m2.j("FinderOpenRedPacketEditPageHelper", "onMoovReadyDownload offset:" + i16 + " total:" + i17 + " moovFirstDownloaded:" + z16, null);
    }
}
