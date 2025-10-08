package xk2;

import android.app.Activity;
import android.content.Intent;
import com.tencent.mm.app.b0;
import com.tencent.mm.autogen.events.FinderMiniWindowEvent;
import com.tencent.mm.plugin.finder.shopping.presenter.FinderLiveShoppingManagerPresenter$feedChangeListener$1;
import com.tencent.mm.sdk.event.IEvent;
import com.tencent.mm.sdk.event.IListener;
import com.tencent.mm.sdk.platformtools.m2;
import dl.lc;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import kotlin.jvm.internal.o;
import oh5.f0;
import oh5.n;
import ph5.d0;
import vk2.r;
import wq4.is5;
import wq4.ts5;
import x52.nl;
import xk2.e;
import zk2.a4;

/* loaded from: classes3.dex */
public final class e {

    /* renamed from: a */
    public final Activity f424420a;

    /* renamed from: b */
    public final String f424421b;

    /* renamed from: c */
    public final boolean f424422c;

    /* renamed from: d */
    public final LinkedList f424423d;

    /* renamed from: e */
    public j f424424e;

    /* renamed from: f */
    public ts5 f424425f;

    /* renamed from: g */
    public final FinderLiveShoppingManagerPresenter$feedChangeListener$1 f424426g;

    /* JADX WARN: Type inference failed for: r0v1, types: [com.tencent.mm.plugin.finder.shopping.presenter.FinderLiveShoppingManagerPresenter$feedChangeListener$1] */
    public e(Activity activity) {
        o.g(activity, "activity");
        this.f424420a = activity;
        this.f424421b = "FinderLiveShoppingManagerPresenter";
        nl nlVar = nl.f420402a;
        this.f424422c = ((Number) ((o32.g) ((n) nl.f420597y2).getValue()).p()).intValue() == 0;
        this.f424423d = new LinkedList();
        final b0 b0Var = b0.f50648d;
        this.f424426g = new IListener<FinderMiniWindowEvent>(b0Var) { // from class: com.tencent.mm.plugin.finder.shopping.presenter.FinderLiveShoppingManagerPresenter$feedChangeListener$1
            {
                this.__eventId = -1676225923;
            }

            @Override // com.tencent.mm.sdk.event.IListener
            public boolean callback(IEvent iEvent) {
                FinderMiniWindowEvent event = (FinderMiniWindowEvent) iEvent;
                o.g(event, "event");
                e eVar = this.f118837d;
                String str = eVar.f424421b;
                StringBuilder sb6 = new StringBuilder("FinderMiniWindowEvent change isLive:");
                lc lcVar = event.f51652g;
                sb6.append(lcVar.f213497a);
                sb6.append(",isAnchor:");
                sb6.append(lcVar.f213498b);
                m2.j(str, sb6.toString(), null);
                if (lcVar.f213497a != 1 || lcVar.f213498b != 1) {
                    return false;
                }
                eVar.b(3);
                eVar.f424420a.finish();
                return false;
            }
        };
    }

    public final void a(List allList, boolean z16) {
        o.g(allList, "allList");
        Intent intent = new Intent();
        ArrayList arrayList = new ArrayList(d0.q(allList, 10));
        Iterator it = allList.iterator();
        while (it.hasNext()) {
            arrayList.add(((is5) it.next()).toByteArray());
        }
        intent.putExtra("KEY_PRODUCTLIST", new ArrayList(arrayList));
        intent.putExtra("KEY_DELETE", z16);
        this.f424420a.setResult(-1, intent);
    }

    public final void b(int i16) {
        f0 f0Var;
        a4 a4Var;
        r rVar;
        j jVar = this.f424424e;
        String str = this.f424421b;
        if (jVar == null || (a4Var = jVar.f424435c) == null || (rVar = a4Var.f445398q) == null) {
            f0Var = null;
        } else {
            m2.j(str, "userBack source:" + i16 + ",productIdList:" + rVar.F(), null);
            if (((ArrayList) rVar.F()).isEmpty()) {
                a(rVar.f383881m, true);
            } else {
                a(rVar.F(), false);
            }
            f0Var = f0.f319900a;
        }
        if (f0Var == null) {
            m2.j(str, "userBack source:" + i16 + " editAdapter is null!", null);
        }
    }
}
