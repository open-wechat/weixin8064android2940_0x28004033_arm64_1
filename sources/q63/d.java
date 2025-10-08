package q63;

import bv4.n0;
import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import dm.g;
import dm.j;
import dm.m;
import dm.n;
import j63.f;
import j63.p;
import java.io.ByteArrayOutputStream;
import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.o;
import na0.s;
import na0.t;
import oa0.r;
import p63.h;
import qr.c1;
import wq4.qs;

/* loaded from: classes14.dex */
public final class d extends p63.b implements m, j {

    /* renamed from: o */
    public final f f333478o;

    /* renamed from: p */
    public AtomicBoolean f333479p;

    /* renamed from: q */
    public boolean f333480q;

    /* renamed from: r */
    public c f333481r;

    /* renamed from: s */
    public b f333482s;

    /* renamed from: t */
    public g f333483t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(p onePlayContext, o63.d mediaSource, f fVar) {
        super(onePlayContext, mediaSource);
        o.g(onePlayContext, "onePlayContext");
        o.g(mediaSource, "mediaSource");
        this.f333478o = fVar;
        this.f333479p = new AtomicBoolean(false);
        this.f325282f = "MMMarsDownloaderTask";
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    @Override // dm.j
    public int N5(String mediaId, int i16, dm.f fVar, g gVar, boolean z16) {
        o.g(mediaId, "mediaId");
        String strB = b();
        StringBuilder sb6 = new StringBuilder("downloaderOnStart mediaId=");
        sb6.append(mediaId);
        sb6.append(" startRet=");
        sb6.append(i16);
        sb6.append(" finishedLength=");
        sb6.append(fVar != null ? Long.valueOf(fVar.field_finishedLength) : null);
        sb6.append(" fileFormat=");
        sb6.append(gVar != null ? gVar.field_videoFlag : null);
        sb6.append(' ');
        sb6.append(this);
        m2.j(strB, sb6.toString(), null);
        if (fVar != null) {
            if (!(i16 == 0 && fVar.field_finishedLength > 0)) {
                fVar = null;
            }
            if (fVar != null) {
                long j16 = fVar.field_finishedLength;
                long j17 = fVar.field_toltalLength;
                this.f325286m.g(j16, j17, j16 >= j17 ? 3 : 1);
            }
        }
        return 0;
    }

    public void d() {
        int iA;
        g gVar;
        p pVar = this.f325280d;
        ((h) pVar.c()).b(this);
        g gVar2 = new g();
        h hVar = (h) pVar.c();
        String str = this.f325283g;
        List listC = hVar.c(str);
        boolean zIsEmpty = ((CopyOnWriteArrayList) listC).isEmpty();
        String str2 = this.f325284h;
        if (zIsEmpty) {
            b bVar = this.f333482s;
            iA = bVar != null ? bVar.a(str, gVar2) : -112;
            m2.j(b(), "stopDownloadInternal real stop ret:" + iA + " taskId:" + str2, null);
        } else {
            m2.j(b(), "stopDownloadInternal fake stop ret:0 taskId:" + str2 + " list:" + listC, null);
            iA = 0;
        }
        if (iA != 0 && (gVar = this.f333483t) != null && this.f325285i == p63.a.f325276h) {
            o.d(gVar);
            gVar2 = gVar;
        }
        f fVar = this.f333478o;
        if (fVar != null) {
            o63.d mediaSource = this.f325281e;
            n nVar = mediaSource.f316888c;
            o.g(mediaSource, "mediaSource");
            ((m63.a) fVar).f302887d.h(nVar, gVar2);
        }
    }

    @Override // dm.m
    public void e(String mediaId, int i16, g sceneResult) {
        o.g(mediaId, "mediaId");
        o.g(sceneResult, "sceneResult");
        m2.j(b(), "onFinish mediaId=" + mediaId + " ret=" + i16 + " recvBytes=" + sceneResult.field_recvedBytes + " fileLength=" + sceneResult.field_fileLength + " format:" + sceneResult.field_videoFormat, null);
        if (i16 != 0) {
            a(p63.a.f325277i);
            this.f325286m.f(i16);
        } else {
            this.f333483t = sceneResult;
            a(p63.a.f325276h);
            i63.a aVar = this.f325286m;
            long j16 = sceneResult.field_fileLength;
            aVar.g(j16, j16, 3);
        }
        ((h) this.f325280d.c()).b(this);
        o63.d mediaSource = this.f325281e;
        n nVar = mediaSource.f316888c;
        if (nVar.R1 && sceneResult.field_retCode == 0) {
            qs qsVar = new qs();
            qsVar.f408479d = nVar.field_fullpath;
            qsVar.f408480e = sceneResult.field_fileLength;
            r rVar = (r) n0.c(r.class);
            String strB = b();
            String str = nVar.field_mediaId;
            ((t) rVar).getClass();
            ((so3.r) ((c1) n0.c(c1.class))).sa(6, str, qsVar, new s(strB));
        }
        f fVar = this.f333478o;
        if (fVar != null) {
            o.g(mediaSource, "mediaSource");
            ((m63.a) fVar).f302887d.f(i16, sceneResult);
        }
    }

    @Override // dm.m
    public void f(String mediaId, long j16, long j17) {
        o.g(mediaId, "mediaId");
        m2.j(b(), "onProgress start offset=" + j16 + " total=" + j17 + ' ' + this, null);
        this.f325286m.g(j16, j17, 1);
        f fVar = this.f333478o;
        if (fVar != null) {
            o63.d mediaSource = this.f325281e;
            o.g(mediaSource, "mediaSource");
            ((m63.a) fVar).f302887d.getClass();
        }
        m2.j(b(), "onProgress end offset=" + j16 + " total=" + j17 + ' ' + this, null);
    }

    public final void g(boolean z16) {
        m2.j(b(), "updateRequestingData " + z16 + ' ' + this, null);
        this.f333479p.set(z16);
    }

    @Override // dm.m
    public void onDataAvailable(String mediaId, long j16, long j17) {
        o.g(mediaId, "mediaId");
        g(false);
        f fVar = this.f333478o;
        if (fVar != null) {
            o63.d mediaSource = this.f325281e;
            o.g(mediaSource, "mediaSource");
            ((m63.a) fVar).f302887d.getClass();
        }
        m2.j(b(), "onDataAvailable offset=" + j16 + " length=" + j17 + ' ' + this + '}', null);
    }

    @Override // dm.m
    public void onM3U8Ready(String mediaId, String str) {
        o.g(mediaId, "mediaId");
        m2.j(b(), "mediaId:" + mediaId + " m3u8:" + str, null);
    }

    @Override // dm.m
    public void onMoovReady(String str, long j16, long j17, CdnLogic.VideoInfo videoInfo) {
        String str2 = videoInfo != null ? videoInfo.svrFlag : null;
        if (str2 == null) {
            str2 = "";
        }
        m2.j(b(), "onMoovReady start offset=" + j16 + " length=" + j17 + " svrflag=" + str2 + ' ' + this, null);
        this.f333481r = new c(j16, j17);
        this.f325280d.getClass();
        i63.a aVar = this.f325286m;
        boolean zE = aVar.e() ^ true;
        aVar.h();
        aVar.d(str2);
        f fVar = this.f333478o;
        if (fVar != null) {
            o63.d mediaSource = this.f325281e;
            o.g(mediaSource, "mediaSource");
            ((m63.a) fVar).f302887d.g((int) j16, (int) j17, zE);
        }
        m2.j(b(), "onMoovReady end offset=" + j16 + " length=" + j17 + " svrflag=" + str2 + ' ' + this, null);
    }

    @Override // java.lang.Runnable
    public void run() {
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
