package w72;

import android.view.View;
import com.tencent.mm.plugin.finder.assist.u3;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.protocal.protobuf.FinderObject;
import com.tencent.mm.sdk.platformtools.m2;
import java.util.HashMap;
import kotlin.coroutines.Continuation;
import ph5.c1;
import wq4.jp1;
import yc2.q1;

/* loaded from: classes2.dex */
public abstract class b {

    /* renamed from: a, reason: collision with root package name */
    public final u42.g f389527a;

    public b(u42.g store) {
        kotlin.jvm.internal.o.g(store, "store");
        this.f389527a = store;
    }

    public abstract Object a(View view, Continuation continuation);

    /* JADX WARN: Removed duplicated region for block: B:7:0x0013  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final java.lang.Object b(kotlin.coroutines.Continuation r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof w72.a
            if (r0 == 0) goto L13
            r0 = r8
            w72.a r0 = (w72.a) r0
            int r1 = r0.f389526g
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L13
            int r1 = r1 - r2
            r0.f389526g = r1
            goto L18
        L13:
            w72.a r0 = new w72.a
            r0.<init>(r7, r8)
        L18:
            java.lang.Object r8 = r0.f389524e
            uh5.a r1 = uh5.a.f373049d
            int r2 = r0.f389526g
            r3 = 1
            r4 = 0
            if (r2 == 0) goto L34
            if (r2 != r3) goto L2c
            java.lang.Object r0 = r0.f389523d
            android.view.View r0 = (android.view.View) r0
            kotlin.ResultKt.throwOnFailure(r8)
            goto L62
        L2c:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L34:
            kotlin.ResultKt.throwOnFailure(r8)
            u42.g r8 = r7.f389527a
            c75.s0 r8 = r8.f369890i
            if (r8 == 0) goto L40
            android.content.Context r8 = r8.f20431e
            goto L41
        L40:
            r8 = r4
        L41:
            if (r8 != 0) goto L44
            return r4
        L44:
            android.view.LayoutInflater r8 = android.view.LayoutInflater.from(r8)
            int r2 = r7.c()
            r5 = 0
            android.view.View r8 = r8.inflate(r2, r4, r5)
            kotlin.jvm.internal.o.d(r8)
            r0.f389523d = r8
            r0.f389526g = r3
            java.lang.Object r0 = r7.a(r8, r0)
            if (r0 != r1) goto L5f
            return r1
        L5f:
            r6 = r0
            r0 = r8
            r8 = r6
        L62:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L6b
            return r0
        L6b:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: w72.b.b(kotlin.coroutines.Continuation):java.lang.Object");
    }

    public abstract int c();

    public final HashMap d() {
        FinderItem feedObject;
        FinderObject finderObject;
        jp1 liveInfo;
        BaseFinderFeed baseFinderFeed = this.f389527a.f369889h;
        return c1.h(new oh5.l("liveid", String.valueOf((baseFinderFeed == null || (feedObject = baseFinderFeed.getFeedObject()) == null || (finderObject = feedObject.getFinderObject()) == null || (liveInfo = finderObject.getLiveInfo()) == null) ? 0L : liveInfo.getLong(0))), new oh5.l("components_bar_type", String.valueOf(e())), new oh5.l("components_bar_txt", f()));
    }

    public abstract int e();

    public abstract String f();

    public abstract String g();

    public final void h() {
        v42.e eVar = (v42.e) this.f389527a.b(v42.e.class);
        u3.f97096a.d(eVar != null ? ((v32.l) eVar).Q3() : null, q1.T2, d());
        m2.j(g(), "ILiveConvertExpItem report click, type = " + e() + ", wording = " + f(), null);
    }
}
