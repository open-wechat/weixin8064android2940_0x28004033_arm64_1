package g24;

import com.tencent.mm.sdk.platformtools.x8;
import java.util.List;

/* loaded from: classes4.dex */
public final class v extends androidx.recyclerview.widget.b0 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ w f235289a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ List f235290b;

    public v(w wVar, List list) {
        this.f235289a = wVar;
        this.f235290b = list;
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean a(int i16, int i17) {
        w wVar = this.f235289a;
        boolean z16 = ((x14.a) wVar.f235291d.get(i16)).f419402f;
        List list = this.f235290b;
        return z16 == ((x14.a) list.get(i17)).f419402f && x8.D0(((x14.a) wVar.f235291d.get(i16)).f419398b, ((x14.a) list.get(i17)).f419398b);
    }

    @Override // androidx.recyclerview.widget.b0
    public boolean b(int i16, int i17) {
        w wVar = this.f235289a;
        long j16 = ((x14.a) wVar.f235291d.get(i16)).f419400d;
        List list = this.f235290b;
        return j16 == ((x14.a) list.get(i17)).f419400d && ((x14.a) wVar.f235291d.get(i16)).f419401e == ((x14.a) list.get(i17)).f419401e;
    }

    @Override // androidx.recyclerview.widget.b0
    public int d() {
        return this.f235290b.size();
    }

    @Override // androidx.recyclerview.widget.b0
    public int e() {
        return this.f235289a.f235291d.size();
    }
}
