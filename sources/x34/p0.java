package x34;

import android.content.Context;
import com.tencent.mm.plugin.multitask.model.MultiTaskInfo;

/* loaded from: classes9.dex */
public final class p0 implements zq.o {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ Context f419888a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MultiTaskInfo f419889b;

    public p0(Context context, MultiTaskInfo multiTaskInfo) {
        this.f419888a = context;
        this.f419889b = multiTaskInfo;
    }

    @Override // zq.o
    public boolean a(zq.n nVar) {
        ((y34.j) nVar).I5(this.f419888a, this.f419889b);
        return false;
    }
}
