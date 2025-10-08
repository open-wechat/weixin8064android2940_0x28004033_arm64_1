package pv;

import com.tencent.mm.feature.brandservice.flutter.model.FlutterBizPlugin;
import kotlin.Result;

/* loaded from: classes.dex */
public final class b2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FlutterBizPlugin f330837d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f330838e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b2(FlutterBizPlugin flutterBizPlugin, int i16) {
        super(1);
        this.f330837d = flutterBizPlugin;
        this.f330838e = i16;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        ((Result) obj).getValue();
        com.tencent.mm.sdk.platformtools.m2.j(this.f330837d.f62144d, "onBizFinderLiveInfoUpdate " + this.f330838e, null);
        return oh5.f0.f319900a;
    }
}
