package pk;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class a implements f {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f327835a;

    public a(b bVar) {
        this.f327835a = bVar;
    }

    public void a(yt0.b bVar) {
        String str = "";
        synchronized (this.f327835a.f327839d) {
            if (bVar != null) {
                this.f327835a.f327836a.remove(bVar.f439314b);
                str = bVar.f439314b;
            }
        }
        int i16 = uk.b.f373543a;
        m2.e("MicroMsg.Audio.AudioDownloadMgr", "download fail, src:%s", str);
    }
}
