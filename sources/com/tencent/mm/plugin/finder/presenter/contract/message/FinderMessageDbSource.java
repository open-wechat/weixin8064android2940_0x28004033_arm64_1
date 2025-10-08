package com.tencent.mm.plugin.finder.presenter.contract.message;

import com.tencent.mm.sdk.platformtools.m2;
import dl2.x;
import dl2.y;
import gl.dd;
import hi2.a0;
import hi2.z;
import java.io.IOException;
import java.lang.reflect.InvocationTargetException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.i;
import kotlin.jvm.internal.o;
import sf2.g;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageDbSource;", "Lhi2/a0;", "Lsf2/g;", "Companion", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMessageDbSource implements a0 {

    /* renamed from: d */
    public final int[] f116350d;

    /* renamed from: e */
    public final int f116351e;

    /* renamed from: f */
    public final String f116352f;

    /* renamed from: g */
    public final int f116353g;

    /* renamed from: h */
    public final z f116354h;

    /* renamed from: i */
    public long f116355i;

    /* renamed from: m */
    public int f116356m;

    @Metadata(d1 = {"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/presenter/contract/message/FinderMessageDbSource$Companion;", "", "()V", "TAG", "", "plugin-finder_release"}, k = 1, mv = {1, 9, 0}, xi = 48)
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(i iVar) {
            this();
        }
    }

    static {
        new Companion(null);
    }

    public FinderMessageDbSource(int[] messageTypes, int i16, String username, int i17) {
        o.g(messageTypes, "messageTypes");
        o.g(username, "username");
        this.f116350d = messageTypes;
        this.f116351e = i16;
        this.f116352f = username;
        this.f116353g = i17;
        StringBuilder sb6 = new StringBuilder();
        for (int i18 : messageTypes) {
            sb6.append(i18);
        }
        StringBuilder sb7 = new StringBuilder();
        sb7.append((Object) sb6);
        sb7.append('-');
        sb7.append(this.f116351e);
        sb7.append('-');
        sb7.append(this.f116353g);
        this.f116354h = new z(sb7.toString());
    }

    @Override // hi2.a0
    public Object d(Continuation continuation) throws IllegalAccessException, IOException, IllegalArgumentException, InvocationTargetException {
        x xVar = y.f214881a;
        List listB = xVar.b(this.f116355i, this.f116356m, this.f116350d, this.f116351e, this.f116352f, this.f116353g);
        ArrayList arrayList = new ArrayList();
        Iterator it = listB.iterator();
        while (it.hasNext()) {
            g gVarJ = xVar.j((dd) it.next());
            if (gVarJ != null) {
                arrayList.add(gVarJ);
            }
        }
        m2.j("Finder.FinderMessageDbSource", "load:" + arrayList.size(), null);
        return new FinderMessageLoaderData(arrayList, false);
    }

    @Override // hi2.a0, iq1.m
    /* renamed from: getKey */
    public Object getF116354h() {
        return this.f116354h;
    }

    @Override // hi2.a0, iq1.m
    /* renamed from: getKey, reason: from getter */
    public z getF116354h() {
        return this.f116354h;
    }
}
