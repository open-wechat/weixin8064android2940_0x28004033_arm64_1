package p63;

import com.tencent.mars.cdn.CdnLogic;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.o;
import xv.v;

/* loaded from: classes14.dex */
public final class g implements v {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h f325290d;

    public g(h hVar) {
        this.f325290d = hVar;
    }

    @Override // xv.v
    public int a(String str, int i16, int i17) {
        return 0;
    }

    @Override // xv.v
    public int b(String str, int i16, int i17) {
        List listC = this.f325290d.c(str);
        if (!h.a(this.f325290d, str, listC, "onDataAvailable", "downloader", "offset:" + i16 + " length:" + i17)) {
            return 0;
        }
        ArrayList<q63.d> arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof q63.d) {
                arrayList.add(obj);
            }
        }
        for (q63.d dVar : arrayList) {
            m2.j("MMMarsTaskDistributor", "onDataAvailable by downloader offset:" + i16 + " length:" + i17 + " task" + dVar, null);
            o.d(str);
            dVar.onDataAvailable(str, (long) i16, (long) i17);
        }
        return 1;
    }

    @Override // xv.v
    public int c(String str, int i16, int i17, CdnLogic.VideoInfo videoInfo) {
        String str2 = videoInfo != null ? videoInfo.svrFlag : null;
        if (str2 == null) {
            str2 = "";
        }
        List listC = this.f325290d.c(str);
        if (!h.a(this.f325290d, str, listC, "onMoovReady", "downloader", "offset:" + i16 + " length:" + i17 + " svrflag:" + str2)) {
            return 0;
        }
        ArrayList<q63.d> arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof q63.d) {
                arrayList.add(obj);
            }
        }
        for (q63.d dVar : arrayList) {
            m2.j("MMMarsTaskDistributor", "onMoovReady by downloader onMoovReady mediaId:" + str + " offset:" + i16 + " length:" + i17 + " task:" + dVar, null);
            o.d(str);
            dVar.onMoovReady(str, (long) i16, (long) i17, videoInfo);
        }
        return 1;
    }

    @Override // xv.v
    public int onM3U8Ready(String str, String str2) {
        return 0;
    }

    @Override // xv.v
    public int x(String str, dm.f fVar, dm.g gVar) {
        List listC = this.f325290d.c(str);
        h hVar = this.f325290d;
        StringBuilder sb6 = new StringBuilder("progressFinishLength:");
        sb6.append(fVar != null ? fVar.field_finishedLength : -123456L);
        sb6.append(" sceneResultRet:");
        sb6.append(gVar != null ? gVar.field_retCode : -123456);
        if (!h.a(hVar, str, listC, "callback", "downloader", sb6.toString())) {
            return 0;
        }
        ArrayList<q63.d> arrayList = new ArrayList();
        for (Object obj : listC) {
            if (obj instanceof q63.d) {
                arrayList.add(obj);
            }
        }
        for (q63.d dVar : arrayList) {
            if (fVar != null) {
                m2.j("MMMarsTaskDistributor", "callback by downloader onProgress progressFinishLength:" + fVar.field_finishedLength + ' ' + dVar + ' ', null);
                o.d(str);
                dVar.f(str, fVar.field_finishedLength, fVar.field_toltalLength);
            }
            if (gVar != null) {
                m2.j("MMMarsTaskDistributor", "callback by downloader onFinish sceneResultRet:" + gVar.field_retCode + ' ' + dVar, null);
                o.d(str);
                dVar.e(str, gVar.field_retCode, gVar);
            }
        }
        return 1;
    }
}
