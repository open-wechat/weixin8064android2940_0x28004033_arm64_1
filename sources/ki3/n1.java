package ki3;

import android.graphics.Rect;
import android.os.Bundle;
import com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView;
import com.tencent.mm.ui.nk;

/* loaded from: classes13.dex */
public final class n1 implements com.tencent.mm.pluginsdk.ui.tools.r3 {

    /* renamed from: d */
    public final /* synthetic */ o1 f290143d;

    /* renamed from: e */
    public final /* synthetic */ ui3.z f290144e;

    public n1(o1 o1Var, ui3.z zVar) {
        this.f290143d = o1Var;
        this.f290144e = zVar;
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void R4(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onCompletion() {
        StringBuilder sb6 = new StringBuilder("onCompletion, startTime:");
        o1 o1Var = this.f290143d;
        sb6.append(o1Var.f290164o);
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", sb6.toString(), null);
        VideoPlayerTextureView videoPlayerTextureView = o1Var.f290156d;
        if (videoPlayerTextureView != null) {
            videoPlayerTextureView.a(o1Var.f290164o, true);
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onError(int i16, int i17) {
        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MMRecordUI", "%d on error what %d extra %d", Integer.valueOf(hashCode()), Integer.valueOf(i16), Integer.valueOf(i17));
    }

    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    public void onPrepared() {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EditVideoPlayPlugin", "video onPrepared", null);
        o1 o1Var = this.f290143d;
        if (o1Var.f290166q) {
            nk.b(o1Var.f290159g);
            xh3.n nVar = xh3.n.f423880a;
            Rect rect = xh3.n.f423883d;
            int i16 = hi3.p.f261969a;
            rect.set(new Rect(0, 0, hi3.p.f261969a, hi3.p.f261970b));
        } else {
            VideoPlayerTextureView videoPlayerTextureView = o1Var.f290156d;
            if (videoPlayerTextureView != null) {
                videoPlayerTextureView.invalidate();
            }
            VideoPlayerTextureView videoPlayerTextureView2 = o1Var.f290156d;
            if (videoPlayerTextureView2 != null) {
                videoPlayerTextureView2.post(new k1(o1Var));
            }
        }
        o1Var.f290160h = -1L;
        VideoPlayerTextureView videoPlayerTextureView3 = o1Var.f290156d;
        if (videoPlayerTextureView3 != null) {
            videoPlayerTextureView3.start();
        }
        VideoPlayerTextureView videoPlayerTextureView4 = o1Var.f290156d;
        if (videoPlayerTextureView4 != null) {
            videoPlayerTextureView4.setLoop(true);
        }
        VideoPlayerTextureView videoPlayerTextureView5 = o1Var.f290156d;
        ui3.z zVar = this.f290144e;
        if (videoPlayerTextureView5 != null) {
            videoPlayerTextureView5.setOneTimeVideoTextureUpdateCallback(new m1(o1Var, zVar));
        }
        Bundle bundle = new Bundle();
        if (o1Var.f290165p - o1Var.f290164o > o1Var.f290162m + 750) {
            bundle.putBoolean("PARAM_VIDEO_NEED_CROP", true);
        }
        zVar.l(ui3.y.f373251v1, bundle);
        int i17 = o1Var.f290165p - o1Var.f290164o;
        int i18 = o1Var.f290162m;
        if (i17 > i18 + 750) {
            o1Var.f290165p = i18 + 250;
            ui3.z.p(zVar, ui3.y.f373257x0, null, 2, null);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:43:0x0017  */
    @Override // com.tencent.mm.pluginsdk.ui.tools.r3
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int p(int r7, int r8) {
        /*
            r6 = this;
            ki3.o1 r7 = r6.f290143d
            long r0 = r7.f290160h
            r2 = 0
            int r8 = (r0 > r2 ? 1 : (r0 == r2 ? 0 : -1))
            if (r8 <= 0) goto L17
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r4 = android.os.SystemClock.elapsedRealtime()
            long r4 = r4 - r0
            r0 = 1000(0x3e8, double:4.94E-321)
            int r8 = (r4 > r0 ? 1 : (r4 == r0 ? 0 : -1))
            if (r8 < 0) goto L2f
        L17:
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            if (r8 == 0) goto L1e
            r8.isPlaying()
        L1e:
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            if (r8 == 0) goto L25
            r8.getCurrentPosition()
        L25:
            int r8 = r7.f290165p
            boolean r8 = com.tencent.mm.sdk.platformtools.x8.f182599a
            long r0 = android.os.SystemClock.elapsedRealtime()
            r7.f290160h = r0
        L2f:
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            kotlin.jvm.internal.o.d(r8)
            boolean r8 = r8.isPlaying()
            if (r8 == 0) goto Le1
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            kotlin.jvm.internal.o.d(r8)
            int r8 = r8.getCurrentPosition()
            int r0 = r7.f290165p
            if (r8 < r0) goto L9d
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            kotlin.jvm.internal.o.d(r8)
            int r8 = r8.getDuration()
            if (r0 >= r8) goto L9d
            java.lang.StringBuilder r8 = new java.lang.StringBuilder
            java.lang.String r0 = "currentPosition:"
            r8.<init>(r0)
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r0 = r7.f290156d
            r1 = 0
            if (r0 == 0) goto L67
            int r0 = r0.getCurrentPosition()
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            goto L68
        L67:
            r0 = r1
        L68:
            r8.append(r0)
            java.lang.String r0 = " reach endTime:"
            r8.append(r0)
            int r0 = r7.f290165p
            r8.append(r0)
            java.lang.String r0 = ", seekTo startTime:"
            r8.append(r0)
            int r0 = r7.f290164o
            r8.append(r0)
            java.lang.String r0 = ", isClipMode:"
            r8.append(r0)
            boolean r0 = r7.f290163n
            r8.append(r0)
            java.lang.String r8 = r8.toString()
            java.lang.String r0 = "MicroMsg.EditVideoPlayPlugin"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r8, r1)
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r8 = r7.f290156d
            if (r8 == 0) goto L9d
            int r0 = r7.f290164o
            double r0 = (double) r0
            r4 = 1
            r8.a(r0, r4)
        L9d:
            boolean r8 = r7.f290163n
            ui3.z r0 = r6.f290144e
            java.lang.String r1 = "EDIT_CROP_VIDEO_CURRENT_TIME_INT"
            if (r8 == 0) goto Lbc
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r7 = r7.f290156d
            kotlin.jvm.internal.o.d(r7)
            int r7 = r7.getCurrentPosition()
            r8.putInt(r1, r7)
            ui3.y r7 = ui3.y.f373223l1
            r0.l(r7, r8)
            goto Le1
        Lbc:
            long r4 = java.lang.System.currentTimeMillis()
            r7.getClass()
            long r4 = r4 - r2
            int r8 = r7.f290167r
            long r2 = (long) r8
            int r8 = (r4 > r2 ? 1 : (r4 == r2 ? 0 : -1))
            if (r8 < 0) goto Le1
            android.os.Bundle r8 = new android.os.Bundle
            r8.<init>()
            com.tencent.mm.pluginsdk.ui.tools.VideoPlayerTextureView r7 = r7.f290156d
            kotlin.jvm.internal.o.d(r7)
            int r7 = r7.getCurrentPosition()
            r8.putInt(r1, r7)
            ui3.y r7 = ui3.y.f373223l1
            r0.l(r7, r8)
        Le1:
            r7 = 0
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: ki3.n1.p(int, int):int");
    }
}
