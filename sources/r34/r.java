package r34;

import com.tencent.mm.sdk.platformtools.f8;

/* loaded from: classes11.dex */
public class r extends f8 {

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ int f341809h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ y f341810i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(y yVar, long j16, Integer num, int i16) {
        super(j16, num);
        this.f341810i = yVar;
        this.f341809h = i16;
    }

    @Override // com.tencent.mm.sdk.platformtools.f8
    public Object b() {
        return Integer.valueOf(this.f341810i.f341828e.SetCurrentMicId(this.f341809h));
    }
}
