package ie2;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderJumpInfo;

/* loaded from: classes3.dex */
public final class s extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d */
    public final /* synthetic */ t f269582d;

    /* renamed from: e */
    public final /* synthetic */ Context f269583e;

    /* renamed from: f */
    public final /* synthetic */ FinderJumpInfo f269584f;

    /* renamed from: g */
    public final /* synthetic */ String f269585g;

    /* renamed from: h */
    public final /* synthetic */ String f269586h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(t tVar, Context context, FinderJumpInfo finderJumpInfo, String str, String str2) {
        super(0);
        this.f269582d = tVar;
        this.f269583e = context;
        this.f269584f = finderJumpInfo;
        this.f269585g = str;
        this.f269586h = str2;
    }

    @Override // di5.a
    public Object invoke() {
        this.f269582d.h(this.f269583e, this.f269584f, this.f269585g, this.f269586h);
        return oh5.f0.f319900a;
    }
}
