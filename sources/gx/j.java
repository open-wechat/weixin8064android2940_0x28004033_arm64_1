package gx;

import com.tencent.mm.sdk.platformtools.q3;

/* loaded from: classes9.dex */
public class j implements vu2.b {

    /* renamed from: a */
    public final /* synthetic */ m f256708a;

    public j(m mVar) {
        this.f256708a = mVar;
    }

    @Override // vu2.b
    public void a() {
        if (wn1.a.f394000a == null) {
            synchronized (wn1.a.f394001b) {
                if (wn1.a.f394000a == null) {
                    wn1.a.f394000a = new q3("CDNDownloader#WorkThread");
                }
            }
        }
        wn1.a.f394000a.postDelayed(new i(this), 0L);
    }
}
