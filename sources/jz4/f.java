package jz4;

import android.os.Bundle;
import android.view.View;
import bv4.n0;
import java.lang.ref.WeakReference;
import java.util.LinkedList;
import java.util.Map;
import p53.j1;
import xp4.l3;

/* loaded from: classes.dex */
public class f extends p53.a {

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ Bundle f285216e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ LinkedList f285217f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Map f285218g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ WeakReference f285219h;

    /* renamed from: i, reason: collision with root package name */
    public final /* synthetic */ WeakReference f285220i;

    /* renamed from: m, reason: collision with root package name */
    public final /* synthetic */ g f285221m;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f(g gVar, int i16, l3 l3Var, Bundle bundle, LinkedList linkedList, Map map, WeakReference weakReference, WeakReference weakReference2) {
        super(i16, l3Var);
        this.f285221m = gVar;
        this.f285216e = bundle;
        this.f285217f = linkedList;
        this.f285218g = map;
        this.f285219h = weakReference;
        this.f285220i = weakReference2;
    }

    @Override // p53.a
    public void a(View view) {
        long j16 = this.f285216e.getLong("msg_id");
        g gVar = this.f285221m;
        gVar.d(j16, this.f285217f, 1);
        j1 j1Var = (j1) n0.c(j1.class);
        gVar.getClass();
        ((a63.e) j1Var).ga("link_revoke", this.f285218g, this.f285216e, this.f285219h, this.f285220i);
    }
}
