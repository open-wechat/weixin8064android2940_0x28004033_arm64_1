package mh2;

import com.tencent.mm.sdk.platformtools.m2;
import di5.l;
import kotlin.jvm.internal.q;
import oh5.f0;
import qp2.x;

/* loaded from: classes5.dex */
public final class b extends q implements l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ l f304976d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public b(l lVar) {
        super(1);
        this.f304976d = lVar;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        x xVar = (x) obj;
        f0 f0Var = f0.f319900a;
        f0 f0Var2 = null;
        if (xVar != null) {
            m2.j("NearbyPreloadManager", "startPreloadSquareTabs hit requestCacheAsync", null);
            f0Var2 = f0Var;
        }
        if (f0Var2 == null) {
            this.f304976d.invoke("requestCacheAsync");
        }
        return f0Var;
    }
}
