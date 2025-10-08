package lz1;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes13.dex */
public class b implements wk.v {

    /* renamed from: a */
    public short[] f301470a;

    /* renamed from: b */
    public final /* synthetic */ f f301471b;

    public b(f fVar) {
        this.f301471b = fVar;
    }

    @Override // wk.c
    public void a(int i16, int i17) {
        m2.e("MicroMsg.FaceVoiceRecordLogic", "onRecError state = " + i16 + " detailState = " + i17, null);
        f fVar = this.f301471b;
        fVar.b();
        e eVar = fVar.f301476a;
        if (eVar != null) {
            ((v) eVar).a(2);
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:276:0x017f  */
    @Override // wk.c
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void b(byte[] r20, int r21) {
        /*
            Method dump skipped, instructions count: 572
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: lz1.b.b(byte[], int):void");
    }
}
