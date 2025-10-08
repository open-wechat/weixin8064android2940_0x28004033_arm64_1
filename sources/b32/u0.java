package b32;

import android.content.Context;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.LinkedList;
import pp2.m4;
import wq4.j51;

/* loaded from: classes2.dex */
public final class u0 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ lf0.g f11654a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ Context f11655b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ m4 f11656c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f11657d;

    public u0(lf0.g gVar, Context context, m4 m4Var, String str) {
        this.f11654a = gVar;
        this.f11655b = context;
        this.f11656c = m4Var;
        this.f11657d = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        String username;
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        if (fVar.f66520a == 0 && fVar.f66521b == 0) {
            LinkedList list = ((j51) fVar.f66523d).getList(1);
            kotlin.jvm.internal.o.f(list, "getContactList(...)");
            FinderContact finderContact = (FinderContact) ph5.n0.X(list);
            String str = (finderContact == null || (username = finderContact.getUsername()) == null) ? "" : username;
            String string = ((j51) fVar.f66523d).getString(3);
            a1.O(a1.f11528a, this.f11654a, this.f11655b, this.f11656c, this.f11657d, str, string == null ? "" : string, null, 64, null);
        } else {
            m2.j("FinderRouterApi", "CgiFinderGetUser failed.", null);
        }
        return oh5.f0.f319900a;
    }
}
