package com.tencent.mm.plugin.finder.live.plugin;

import android.widget.ImageView;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import org.json.JSONException;
import wq4.fl1;
import wq4.gl1;

/* loaded from: classes.dex */
public final class xg extends vh5.l implements di5.p {

    /* renamed from: d */
    public int f108999d;

    /* renamed from: e */
    public final /* synthetic */ String f109000e;

    /* renamed from: f */
    public final /* synthetic */ long f109001f;

    /* renamed from: g */
    public final /* synthetic */ com.tencent.mm.protobuf.g f109002g;

    /* renamed from: h */
    public final /* synthetic */ long f109003h;

    /* renamed from: i */
    public final /* synthetic */ yg f109004i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public xg(String str, long j16, com.tencent.mm.protobuf.g gVar, long j17, yg ygVar, Continuation continuation) {
        super(2, continuation);
        this.f109000e = str;
        this.f109001f = j16;
        this.f109002g = gVar;
        this.f109003h = j17;
        this.f109004i = ygVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new xg(this.f109000e, this.f109001f, this.f109002g, this.f109003h, this.f109004i, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        return ((xg) create((kotlinx.coroutines.x0) obj, (Continuation) obj2)).invokeSuspend(oh5.f0.f319900a);
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws JSONException {
        gl1 gl1Var;
        wq4.h40 h40Var;
        wq4.g40 g40Var;
        Object next;
        uh5.a aVar = uh5.a.f373049d;
        int i16 = this.f108999d;
        String str = this.f109000e;
        try {
            if (i16 == 0) {
                ResultKt.throwOnFailure(obj);
                fl1 fl1Var = new fl1();
                long j16 = this.f109001f;
                com.tencent.mm.protobuf.g gVar = this.f109002g;
                long j17 = this.f109003h;
                fl1Var.set(1, g32.i4.f235504a.a(10635));
                fl1Var.set(2, str);
                fl1Var.set(3, Long.valueOf(j16));
                fl1Var.set(5, gVar);
                fl1Var.set(4, Long.valueOf(j17));
                fl1Var.set(7, 2);
                com.tencent.mm.modelbase.i iVarD = fl1Var.d();
                this.f108999d = 1;
                obj = ch0.h.a(iVarD, 0L, null, this, 3, null);
                if (obj == aVar) {
                    return aVar;
                }
            } else {
                if (i16 != 1) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
                ResultKt.throwOnFailure(obj);
            }
            gl1Var = (gl1) obj;
        } catch (ch0.j e16) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderLiveConcertTicketPlugin", "#tryToShowTicket FinderLiveGetConcertTicketInfoRequest fail. " + e16, null);
            gl1Var = null;
        }
        if (gl1Var != null && (h40Var = (wq4.h40) gl1Var.getCustom(1)) != null) {
            if (!h40Var.getBoolean(6)) {
                h40Var = null;
            }
            if (h40Var != null) {
                LinkedList list = h40Var.getList(22);
                if (list != null) {
                    Iterator it = list.iterator();
                    while (true) {
                        if (!it.hasNext()) {
                            next = null;
                            break;
                        }
                        next = it.next();
                        if (kotlin.jvm.internal.o.b(((wq4.g40) next).getString(0), h40Var.getString(21))) {
                            break;
                        }
                    }
                    g40Var = (wq4.g40) next;
                } else {
                    g40Var = null;
                }
                ((yc2.p0) bv4.n0.c(yc2.p0.class)).Zd(1, str);
                yg ygVar = this.f109004i;
                ygVar.K0(0);
                ygVar.f109142r.setText(g40Var != null ? g40Var.getString(1) : null);
                oe2.p1 p1Var = oe2.p1.f319052a;
                gj0.c cVarB = p1Var.e().b(new oe2.z3(g40Var != null ? g40Var.getString(4) : null, com.tencent.mm.plugin.finder.storage.f40.f119621e), p1Var.h(oe2.o1.f319037s));
                ImageView imageView = ygVar.f109143s;
                cVarB.c(imageView);
                imageView.setOnClickListener(new wg(str, ygVar, h40Var));
            }
        }
        return oh5.f0.f319900a;
    }
}
