package gc5;

import android.os.Bundle;
import java.util.ArrayList;
import java.util.List;

/* loaded from: classes13.dex */
public final class r extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ v f237419d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ long f237420e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ List f237421f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f237422g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ Bundle f237423h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(v vVar, long j16, List list, ArrayList arrayList, Bundle bundle) {
        super(0);
        this.f237419d = vVar;
        this.f237420e = j16;
        this.f237421f = list;
        this.f237422g = arrayList;
        this.f237423h = bundle;
    }

    @Override // di5.a
    public Object invoke() {
        v vVar = this.f237419d;
        hc5.b bVar = vVar.f237452m;
        if (bVar != null) {
            bVar.b(this.f237420e, this.f237421f, this.f237422g, ph5.p0.f327427d, this.f237423h);
        }
        vVar.a(this.f237420e, com.tencent.wechat.aff.iam_scan.h0.DECODE_SUCCESS);
        return oh5.f0.f319900a;
    }
}
