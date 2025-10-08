package l03;

import com.tencent.mm.sdk.platformtools.m2;

/* loaded from: classes5.dex */
public class n implements y91.d {

    /* renamed from: a */
    public final /* synthetic */ v f295027a;

    public n(v vVar) {
        this.f295027a = vVar;
    }

    @Override // y91.d
    public void a(byte[] bArr, int i16, boolean z16) {
        this.f295027a.getClass();
        m2.j("MicroMsg.LiteAppRecordMgr", "onFrameRecorded  buffSize:%d, isLastFrameL:%b", Integer.valueOf(i16), Boolean.valueOf(z16));
    }
}
