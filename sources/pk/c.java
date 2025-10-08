package pk;

import android.os.Handler;
import android.text.TextUtils;
import com.tencent.mm.sdk.platformtools.m2;
import v93.i;
import v93.r;
import v93.s;

/* loaded from: classes13.dex */
public class c implements h {

    /* renamed from: a, reason: collision with root package name */
    public boolean f327841a = false;

    /* renamed from: b, reason: collision with root package name */
    public volatile boolean f327842b = true;

    /* renamed from: c, reason: collision with root package name */
    public f f327843c;

    /* renamed from: d, reason: collision with root package name */
    public yt0.b f327844d;

    public c(f fVar) {
        this.f327843c = fVar;
    }

    public void a(d dVar) {
        Handler handler;
        Object[] objArr = {Boolean.valueOf(this.f327841a)};
        int i16 = uk.b.f373543a;
        m2.j("MicroMsg.Mix.AudioDownloadProcess", "download process end, download finish:%b", objArr);
        if (e.f327848e == null) {
            synchronized (e.class) {
                if (e.f327848e == null) {
                    e.f327848e = new e();
                }
            }
        }
        e eVar = e.f327848e;
        synchronized (eVar.f327849a) {
            eVar.f327851c.remove(dVar);
            if (eVar.f327851c.size() <= 4) {
                eVar.f327852d = 4;
                eVar.a(4);
            }
        }
        eVar.f327850b.remove(dVar);
        if (this.f327841a) {
            f fVar = this.f327843c;
            if (fVar != null) {
                yt0.b bVar = this.f327844d;
                a aVar = (a) fVar;
                String str = "";
                synchronized (aVar.f327835a.f327839d) {
                    if (bVar != null) {
                        aVar.f327835a.f327836a.remove(bVar.f439314b);
                        str = bVar.f439314b;
                        aVar.f327835a.f327838c.add(bVar.f439314b);
                    }
                }
                m2.j("MicroMsg.Audio.AudioDownloadMgr", "download finish, src:%s", str);
                g gVar = aVar.f327835a.f327840e;
                if (gVar != null) {
                    s sVar = (s) gVar;
                    m2.j("MicroMsg.Audio.AudioPlayerMgr", "loadCache audio:%s", bVar.f439313a);
                    String str2 = bVar.f439313a;
                    i iVar = sVar.f380426a;
                    yt0.b bVarN = iVar.n(str2);
                    boolean z16 = (bVarN == null || TextUtils.isEmpty(bVarN.f439315c) || !iVar.B.e(bVarN.f439315c)) ? false : true;
                    m2.j("MicroMsg.Audio.AudioPlayerMgr", "cached:%b", Boolean.valueOf(z16));
                    if (!z16 && (handler = iVar.f380388J) != null) {
                        handler.post(new r(sVar, bVar));
                    }
                }
            }
        } else {
            f fVar2 = this.f327843c;
            if (fVar2 != null) {
                ((a) fVar2).a(this.f327844d);
            }
        }
        this.f327842b = true;
        dVar.f327847i = null;
        this.f327843c = null;
    }
}
