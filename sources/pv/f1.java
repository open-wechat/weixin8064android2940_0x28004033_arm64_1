package pv;

import java.util.ArrayList;
import kotlin.Result;

/* loaded from: classes.dex */
public final class f1 implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ di5.l f330870d;

    public f1(di5.l lVar) {
        this.f330870d = lVar;
    }

    @Override // java.lang.Runnable
    public final void run() {
        ArrayList arrayList = new ArrayList();
        di5.l lVar = this.f330870d;
        if (lVar != null) {
            lVar.invoke(Result.m310boximpl(Result.m311constructorimpl(arrayList)));
        }
    }
}
