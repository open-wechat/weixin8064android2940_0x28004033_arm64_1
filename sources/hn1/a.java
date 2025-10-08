package hn1;

import com.tencent.mm.sdk.platformtools.m2;
import di5.p;
import java.io.BufferedReader;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.x0;
import oh5.f0;
import s.e;
import vh5.l;

/* loaded from: classes12.dex */
public final class a extends l implements p {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ c f263419d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public a(c cVar, Continuation continuation) {
        super(2, continuation);
        this.f263419d = cVar;
    }

    @Override // vh5.a
    public final Continuation create(Object obj, Continuation continuation) {
        return new a(this.f263419d, continuation);
    }

    @Override // di5.p
    public Object invoke(Object obj, Object obj2) throws IOException {
        a aVar = (a) create((x0) obj, (Continuation) obj2);
        f0 f0Var = f0.f319900a;
        aVar.invokeSuspend(f0Var);
        return f0Var;
    }

    @Override // vh5.a
    public final Object invokeSuspend(Object obj) throws IOException {
        uh5.a aVar = uh5.a.f373049d;
        ResultKt.throwOnFailure(obj);
        c cVar = this.f263419d;
        BufferedReader bufferedReader = cVar.f263423c;
        if (bufferedReader == null) {
            o.o("reader");
            throw null;
        }
        while (cVar.f263422b) {
            try {
                if (bufferedReader.ready()) {
                    String line = bufferedReader.readLine();
                    Iterator it = ((ArrayList) cVar.f263421a).iterator();
                    if (it.hasNext()) {
                        e.a(it.next());
                        o.d(line);
                        throw null;
                    }
                } else {
                    continue;
                }
            } catch (NullPointerException e16) {
                m2.e("reader", "No elements come", e16);
            } catch (Exception e17) {
                m2.e("reader", "Unknown error", e17);
            }
        }
        return f0.f319900a;
    }
}
