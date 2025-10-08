package bd2;

import java.util.ArrayList;
import oh5.f0;
import ph5.n0;

/* loaded from: classes3.dex */
public final class t extends kotlin.jvm.internal.q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f14505d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ int f14506e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ u f14507f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ ArrayList f14508g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ di5.a f14509h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(int i16, int i17, u uVar, ArrayList arrayList, di5.a aVar) {
        super(0);
        this.f14505d = i16;
        this.f14506e = i17;
        this.f14507f = uVar;
        this.f14508g = arrayList;
        this.f14509h = aVar;
    }

    @Override // di5.a
    public Object invoke() {
        int i16;
        int i17 = this.f14505d;
        if (i17 >= 0 && (i16 = this.f14506e) >= 0 && i17 <= i16) {
            while (true) {
                a aVar = (a) n0.Y(this.f14508g, i17);
                u uVar = this.f14507f;
                uVar.d(i17, aVar, uVar.f14516g != 1 ? 2 : 1);
                uVar.f14518i.add(Integer.valueOf(i17));
                if (i17 == i16) {
                    break;
                }
                i17++;
            }
        }
        ah0.v.V(new s(this.f14509h));
        return f0.f319900a;
    }
}
