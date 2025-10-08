package pu2;

import bv4.n0;
import com.tencent.mm.plugin.game.autogen.chatroom.AdminInfo;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import oh5.f0;

/* loaded from: classes9.dex */
public final class t extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public int f330768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ x f330769e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ AdminInfo f330770f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f330771g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ boolean f330772h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t(x xVar, AdminInfo adminInfo, String str, boolean z16, Continuation continuation) {
        super(2, continuation);
        this.f330769e = xVar;
        this.f330770f = adminInfo;
        this.f330771g = str;
        this.f330772h = z16;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new t(this.f330769e, this.f330770f, this.f330771g, this.f330772h, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((t) create((x0) obj, (Continuation) obj2)).invokeSuspend(f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f330768d;
        boolean z16 = this.f330772h;
        x xVar = this.f330769e;
        if (i16 == 0) {
            ResultKt.throwOnFailure(obj);
            String str = xVar.f330783g;
            LinkedList<String> admin_username_list = this.f330770f.admin_username_list;
            kotlin.jvm.internal.o.f(admin_username_list, "admin_username_list");
            for (String str2 : admin_username_list) {
                if (!xVar.f330785i.contains(str2)) {
                    xVar.f330785i.add(str2);
                }
            }
            ArrayList arrayList = xVar.f330785i;
            String str3 = this.f330771g;
            if (!arrayList.contains(str3)) {
                xVar.f330785i.add(str3);
            }
            if (str == null) {
                x.A3(xVar, null, z16);
                return f0.f319900a;
            }
            m mVar = m.f330752d;
            this.f330768d = 1;
            kotlinx.coroutines.r rVar = new kotlinx.coroutines.r(uh5.f.b(this), 1);
            rVar.j();
            ((bu2.d) ((du2.g) n0.c(du2.g.class))).aa(str, new c(str, rVar));
            obj = rVar.i();
            uh5.a aVar2 = uh5.a.f373049d;
            if (obj == aVar) {
                return aVar;
            }
        } else {
            if (i16 != 1) {
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }
            ResultKt.throwOnFailure(obj);
        }
        x.A3(xVar, (fu2.e) obj, z16);
        return f0.f319900a;
    }
}
