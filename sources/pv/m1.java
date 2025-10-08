package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;

/* loaded from: classes12.dex */
public final class m1 implements com.tencent.mm.ipcinvoker.wx_extension.v {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330927a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ long f330928b;

    public m1(FlutterBizPlugin flutterBizPlugin, long j16) {
        this.f330927a = flutterBizPlugin;
        this.f330928b = j16;
    }

    @Override // com.tencent.mm.ipcinvoker.wx_extension.v
    public final void a(int i16, int i17, String str, com.tencent.mm.modelbase.o oVar) {
        ((rd5.t0) rd5.t0.f344539d).B(new l1(this.f330927a, this.f330928b, i17));
    }
}
