package r34;

import com.tencent.mm.pointers.PByteArray;
import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class v extends f8 {

    /* renamed from: h */
    public final /* synthetic */ int[] f341822h;

    /* renamed from: i */
    public final /* synthetic */ String f341823i;

    /* renamed from: j */
    public final /* synthetic */ y f341824j;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(y yVar, long j16, byte[] bArr, int[] iArr, String str) {
        super(j16, bArr);
        this.f341824j = yVar;
        this.f341822h = iArr;
        this.f341823i = str;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        PByteArray pByteArray = new PByteArray();
        this.f341822h[0] = this.f341824j.f341828e.GetStatis(pByteArray, this.f341823i);
        return pByteArray.value;
    }
}
