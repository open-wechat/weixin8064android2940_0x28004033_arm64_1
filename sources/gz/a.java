package gz;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes7.dex */
public class a implements kq.i {

    /* renamed from: a */
    public final /* synthetic */ d f257059a;

    public a(d dVar) {
        this.f257059a = dVar;
    }

    @Override // kq.i
    public void onResult(int i16, String str) {
        d dVar = this.f257059a;
        if (i16 == 0) {
            dVar.aa();
        } else {
            dVar.fa(5);
            m2.e("MicroMsg.emoji.EmojiBypService", "uploadCDN error", null);
        }
    }
}
