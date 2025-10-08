package ja3;

import com.tencent.mm.sdk.platformtools.l5;

/* loaded from: classes9.dex */
public class a implements l5 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ b f278918a;

    public a(b bVar) {
        this.f278918a = bVar;
    }

    @Override // com.tencent.mm.sdk.platformtools.l5
    public void a(int i16) {
        b bVar = this.f278918a;
        if (i16 == 0) {
            if (bVar.f278919a) {
                bVar.f278919a = false;
                bVar.resume();
                return;
            }
            return;
        }
        if ((i16 == 1 || i16 == 2) && bVar.i()) {
            bVar.f278919a = true;
            bVar.pause();
        }
    }
}
