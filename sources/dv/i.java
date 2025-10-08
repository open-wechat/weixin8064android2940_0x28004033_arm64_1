package dv;

import android.content.Context;
import com.tencent.mm.sdk.platformtools.x8;
import e80.f1;
import e80.g1;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes.dex */
public final class i extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ boolean f216205d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ g1 f216206e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ di5.l f216207f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ Context f216208g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i(boolean z16, g1 g1Var, di5.l lVar, Context context, Continuation continuation) {
        super(2, continuation);
        this.f216205d = z16;
        this.f216206e = g1Var;
        this.f216207f = lVar;
        this.f216208g = context;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new i(this.f216205d, this.f216206e, this.f216207f, this.f216208g, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        i iVar = (i) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        iVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        ArrayList arrayList;
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        boolean z16 = this.f216205d;
        g1 g1Var = this.f216206e;
        if (z16) {
            l lVar = l.f216220a;
            kotlinx.coroutines.l.d(l.f216221b, null, null, new d(g1Var.f219661d, this.f216208g, this.f216207f, g1Var.f219664g, null), 3, null);
        } else {
            List list = g1Var.f219661d;
            if (list != null) {
                arrayList = new ArrayList();
                Iterator it = list.iterator();
                while (it.hasNext()) {
                    String str = ((f1) it.next()).f219648b;
                    if (str == null || !(!x8.K0(str))) {
                        str = null;
                    }
                    if (str != null) {
                        arrayList.add(str);
                    }
                }
            } else {
                arrayList = null;
            }
            l lVar2 = l.f216220a;
            kotlinx.coroutines.l.d(l.f216221b, null, null, new g(arrayList, this.f216208g, this.f216207f, null), 3, null);
        }
        return f0.f319900a;
    }
}
