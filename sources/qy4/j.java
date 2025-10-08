package qy4;

import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.storage.i8;
import com.tencent.wcdb.core.Database;
import java.util.ArrayList;
import java.util.List;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.internal.o;
import ph5.c0;
import ph5.g0;
import ph5.n0;
import r53.i3;
import rg0.j1;

/* loaded from: classes7.dex */
public final class j {

    /* renamed from: a */
    public final String f340941a;

    /* renamed from: b */
    public final di5.a f340942b;

    /* renamed from: c */
    public final l f340943c;

    /* renamed from: d */
    public final List f340944d;

    /* renamed from: e */
    public boolean f340945e;

    public j(String talkUsername, di5.a deleteCreateTimeGetter) {
        o.g(talkUsername, "talkUsername");
        o.g(deleteCreateTimeGetter, "deleteCreateTimeGetter");
        l lVar = l.f340947e;
        l lVar2 = l.f340947e;
        this.f340941a = talkUsername;
        this.f340942b = deleteCreateTimeGetter;
        this.f340943c = lVar2;
        this.f340944d = new ArrayList();
    }

    public final long a() {
        return ((Number) this.f340942b.invoke()).longValue();
    }

    public final long b() {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            i8 i8Var = (i8) n0.Y(this.f340944d, 0);
            objM311constructorimpl = Result.m311constructorimpl(i8Var != null ? Long.valueOf(i8Var.W1()) : null);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Long l16 = (Long) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
        if (l16 != null) {
            return l16.longValue();
        }
        return 0L;
    }

    public final long c() {
        Object objM311constructorimpl;
        try {
            Result.Companion companion = Result.INSTANCE;
            List list = this.f340944d;
            i8 i8Var = (i8) n0.Y(list, c0.h(list));
            objM311constructorimpl = Result.m311constructorimpl(i8Var != null ? Long.valueOf(i8Var.W1()) : null);
        } catch (Throwable th6) {
            Result.Companion companion2 = Result.INSTANCE;
            objM311constructorimpl = Result.m311constructorimpl(ResultKt.createFailure(th6));
        }
        Long l16 = (Long) (Result.m317isFailureimpl(objM311constructorimpl) ? null : objM311constructorimpl);
        return l16 != null ? l16.longValue() : Database.DictDefaultMatchValue;
    }

    public final boolean d() {
        return c() >= ((u1) ((i3) j1.s(i3.class))).Ka().C5(this.f340941a);
    }

    public final List e(int i16) {
        List list = this.f340944d;
        ((ArrayList) list).clear();
        this.f340945e = false;
        e eVar = e.f340940a;
        long jA = a();
        String talker = this.f340941a;
        o.g(talker, "talker");
        ((ArrayList) list).addAll(eVar.b(talker, i16, jA, 0L));
        ArrayList arrayList = (ArrayList) list;
        if (arrayList.size() > 1) {
            g0.t(arrayList, new f());
        }
        ArrayList arrayList2 = (ArrayList) list;
        arrayList2.size();
        return arrayList2;
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x003b  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.util.List f(java.lang.String r29, long r30, boolean r32) {
        /*
            Method dump skipped, instructions count: 343
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: qy4.j.f(java.lang.String, long, boolean):java.util.List");
    }
}
