package p003if;

import af.t;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;

/* loaded from: classes8.dex */
public class o0 implements t {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ f f269712a;

    public o0(f fVar) {
        this.f269712a = fVar;
    }

    @Override // af.t
    public String e() {
        m2.j(this.f269712a.B(), "getPosterPath, posterPath: " + this.f269712a.M1, null);
        if (x8.K0(this.f269712a.M1)) {
            this.f269712a.M1 = "" + this.f269712a.f269646h.getDuration();
        }
        return this.f269712a.M1;
    }

    @Override // af.t
    public String getTitle() {
        m2.j(this.f269712a.B(), "getTitle, title: " + this.f269712a.L1, null);
        return this.f269712a.L1;
    }
}
