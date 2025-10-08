package hz4;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class c implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ int f265878d;

    /* renamed from: e */
    public final /* synthetic */ int f265879e;

    /* renamed from: f */
    public final /* synthetic */ boolean f265880f;

    /* renamed from: g */
    public final /* synthetic */ boolean f265881g;

    /* renamed from: h */
    public final /* synthetic */ e f265882h;

    public c(e eVar, int i16, int i17, boolean z16, boolean z17) {
        this.f265882h = eVar;
        this.f265878d = i16;
        this.f265879e = i17;
        this.f265880f = z16;
        this.f265881g = z17;
    }

    @Override // java.lang.Runnable
    public void run() {
        e eVar = this.f265882h;
        int iJ = eVar.f265891b.j();
        int i16 = this.f265878d;
        if (iJ <= i16 && i16 <= eVar.f265891b.n()) {
            m2.j("MicroMsg.ChattingLoader.AbstractDataPresenter", "[protectSetSelection] successfully! pos:" + i16, null);
            return;
        }
        m2.j("MicroMsg.ChattingLoader.AbstractDataPresenter", "[protectSetSelection] pos:" + i16 + " reTryCount:" + eVar.f265895f, null);
        nx4.c cVar = eVar.f265891b;
        boolean z16 = cVar.f315268p;
        boolean z17 = this.f265881g;
        boolean z18 = this.f265880f;
        if (z16) {
            cVar.Q(i16, is4.a.b(cVar.g(), 120), z18, z17);
        } else {
            cVar.Q(i16, this.f265879e, z18, z17);
        }
        int i17 = eVar.f265895f - 1;
        eVar.f265895f = i17;
        if (i17 >= 0) {
            eVar.f265891b.o().postDelayed(this, 20L);
        }
    }
}
