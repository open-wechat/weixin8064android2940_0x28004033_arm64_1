package xf3;

import android.util.Base64;
import com.tencent.mm.autogen.mmdata.rpt.BrandCreatorProfileOperationStruct;
import com.tencent.mm.plugin.profile.ui.tab.m;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.i1;
import fg3.g;
import io.flutter.embedding.android.KeyboardMap;
import kotlin.jvm.internal.o;

/* loaded from: classes13.dex */
public final class a implements Runnable {

    /* renamed from: d */
    public final /* synthetic */ long f422995d;

    /* renamed from: e */
    public final /* synthetic */ String f422996e;

    /* renamed from: f */
    public final /* synthetic */ long f422997f;

    /* renamed from: g */
    public final /* synthetic */ Long f422998g;

    /* renamed from: h */
    public final /* synthetic */ Long f422999h;

    /* renamed from: i */
    public final /* synthetic */ long f423000i;

    public a(long j16, String str, long j17, Long l16, Long l17, long j18) {
        this.f422995d = j16;
        this.f422996e = str;
        this.f422997f = j17;
        this.f422998g = l16;
        this.f422999h = l17;
        this.f423000i = j18;
    }

    @Override // java.lang.Runnable
    public final void run() {
        BrandCreatorProfileOperationStruct brandCreatorProfileOperationStruct = new BrandCreatorProfileOperationStruct();
        long jU = this.f422995d;
        if (jU == 0) {
            byte[] bArrDecode = Base64.decode(m.f145284a.b(), 0);
            o.f(bArrDecode, "decode(...)");
            jU = x8.U(new String(bArrDecode, wk5.c.f393260a), 0L);
        }
        String str = this.f422996e;
        boolean z16 = str == null || str.length() == 0;
        long j16 = this.f422997f;
        if (z16 || j16 != 1) {
            if (this.f422998g == null) {
                brandCreatorProfileOperationStruct.f52735e = 0L;
            } else {
                brandCreatorProfileOperationStruct.f52735e = ((int) r6.longValue()) & KeyboardMap.kValueMask;
            }
        } else {
            brandCreatorProfileOperationStruct.f52735e = g.a(str).f229207a;
        }
        brandCreatorProfileOperationStruct.f52734d = jU;
        Long l16 = this.f422999h;
        brandCreatorProfileOperationStruct.f52736f = l16 != null ? l16.longValue() : 0L;
        brandCreatorProfileOperationStruct.f52737g = this.f423000i;
        brandCreatorProfileOperationStruct.f52738h = j16;
        brandCreatorProfileOperationStruct.f52739i = brandCreatorProfileOperationStruct.b("SessionId", String.valueOf(i1.f183472b), true);
        brandCreatorProfileOperationStruct.k();
    }
}
