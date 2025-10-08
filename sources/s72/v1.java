package s72;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderObject;
import wq4.al2;

/* loaded from: classes3.dex */
public final class v1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ b2 f353408d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Context f353409e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ FinderObject f353410f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ al2 f353411g;

    public v1(b2 b2Var, Context context, FinderObject finderObject, al2 al2Var) {
        this.f353408d = b2Var;
        this.f353409e = context;
        this.f353410f = finderObject;
        this.f353411g = al2Var;
    }

    @Override // java.lang.Runnable
    public final void run() {
        b2 b2Var = this.f353408d;
        b2Var.N3(this.f353409e, this.f353410f, this.f353411g, true, b2Var.f352821x).j();
    }
}
