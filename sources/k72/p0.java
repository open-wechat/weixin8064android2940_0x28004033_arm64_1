package k72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.ar1;
import wq4.qq1;

/* loaded from: classes9.dex */
public final class p0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286852d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f286853e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f286854f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286855g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286856h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public p0(m82.h hVar, Continuation continuation, String str, r0 r0Var, String str2, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286852d = hVar;
        this.f286853e = str;
        this.f286854f = r0Var;
        this.f286855g = str2;
        this.f286856h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new p0(this.f286852d, continuation, this.f286853e, this.f286854f, this.f286855g, this.f286856h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        p0 p0Var = (p0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        p0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        qq1 qq1Var = (qq1) ((m82.i) this.f286852d).f303345b;
        r0 r0Var = this.f286854f;
        String str = r0Var.f286875o;
        String str2 = this.f286853e;
        if (kotlin.jvm.internal.o.b(str2, str)) {
            StringBuilder sb6 = new StringBuilder("FinderLiveKtvSearchMusicSmartBoxRequest success, content ");
            sb6.append(str2);
            sb6.append(", ID ");
            sb6.append(this.f286855g);
            sb6.append(", ");
            LinkedList<ar1> item_list = qq1Var.f408437d;
            kotlin.jvm.internal.o.f(item_list, "item_list");
            ArrayList arrayList = new ArrayList(ph5.d0.q(item_list, 10));
            for (ar1 ar1Var : item_list) {
                arrayList.add(ar1Var.f395029f + ' ' + ar1Var.f395030g);
            }
            sb6.append(arrayList);
            m2.j("FinderLiveRequestSongController", sb6.toString(), null);
            this.f286856h.f292782d = qq1Var;
        } else {
            m2.j("FinderLiveRequestSongController", "FinderLiveKtvSearchMusicSmartBoxRequest: Search for:" + str2 + " has outdated. Drop search result and wait for " + r0Var.f286875o + "'s result back", null);
        }
        return oh5.f0.f319900a;
    }
}
