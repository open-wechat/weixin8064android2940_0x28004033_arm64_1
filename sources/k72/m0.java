package k72;

import com.tencent.mm.sdk.platformtools.m2;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlinx.coroutines.x0;
import wq4.oq1;
import wq4.uq1;

/* loaded from: classes9.dex */
public final class m0 extends vh5.l implements di5.p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ m82.h f286825d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ String f286826e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ r0 f286827f;

    /* renamed from: g, reason: collision with root package name */
    public final /* synthetic */ String f286828g;

    /* renamed from: h, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.h0 f286829h;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public m0(m82.h hVar, Continuation continuation, String str, r0 r0Var, String str2, kotlin.jvm.internal.h0 h0Var) {
        super(2, continuation);
        this.f286825d = hVar;
        this.f286826e = str;
        this.f286827f = r0Var;
        this.f286828g = str2;
        this.f286829h = h0Var;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new m0(this.f286825d, continuation, this.f286826e, this.f286827f, this.f286828g, this.f286829h);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) {
        m0 m0Var = (m0) create((x0) obj, (Continuation) obj2);
        oh5.f0 f0Var = oh5.f0.f319900a;
        m0Var.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        oq1 oq1Var = (oq1) ((m82.i) this.f286825d).f303345b;
        r0 r0Var = this.f286827f;
        String str = r0Var.f286876p;
        String str2 = this.f286826e;
        if (kotlin.jvm.internal.o.b(str2, str)) {
            StringBuilder sb6 = new StringBuilder("FinderLiveKtvSearchMusicRequest success, realKey ");
            sb6.append(str2);
            sb6.append(", ID ");
            sb6.append(this.f286828g);
            sb6.append(", result continueFlag ");
            sb6.append(oq1Var.f406732f);
            sb6.append(' ');
            LinkedList play_basic_info_list = oq1Var.f406730d;
            kotlin.jvm.internal.o.f(play_basic_info_list, "play_basic_info_list");
            ArrayList arrayList = new ArrayList(ph5.d0.q(play_basic_info_list, 10));
            Iterator it = play_basic_info_list.iterator();
            while (it.hasNext()) {
                arrayList.add(((uq1) it.next()).f411871e);
            }
            sb6.append(arrayList);
            m2.j("FinderLiveRequestSongController", sb6.toString(), null);
            this.f286829h.f292782d = oq1Var;
        } else {
            m2.j("FinderLiveRequestSongController", "FinderLiveKtvSearchMusicRequest: Search for key:" + str2 + " has outdated. Drop search result and wait for " + r0Var.f286876p + "'s result back", null);
        }
        return oh5.f0.f319900a;
    }
}
