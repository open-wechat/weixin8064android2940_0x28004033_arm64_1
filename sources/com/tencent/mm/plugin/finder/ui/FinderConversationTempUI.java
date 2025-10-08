package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.os.SystemClock;
import androidx.fragment.app.Fragment;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a30;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderConversationTempUI;", "Lcom/tencent/mm/plugin/finder/ui/FinderConversationParentUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes9.dex */
public final class FinderConversationTempUI extends FinderConversationParentUI {

    /* renamed from: r, reason: collision with root package name */
    public int f120840r;

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 333;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: O6 */
    public String getF103558s() {
        return "FinderConversationTempUI";
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderConversationParentUI
    public Fragment T6() {
        if (this.f120839q == null) {
            this.f120839q = new FinderWxConversationFragment();
        }
        FinderBaseConversationFragment finderBaseConversationFragment = this.f120839q;
        kotlin.jvm.internal.o.d(finderBaseConversationFragment);
        return finderBaseConversationFragment;
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderConversationParentUI
    public String U6() {
        String string = getString(R.string.cqv);
        kotlin.jvm.internal.o.f(string, "getString(...)");
        return string;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        ((com.tencent.mm.plugin.finder.extension.reddot.b1) ((dz0.w6) bv4.n0.c(dz0.w6.class)).ke().U()).h(null, pp2.y7.f329632n);
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderConversationParentUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.f120840r = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc().S0(1, 3, "");
    }

    @Override // com.tencent.mm.plugin.finder.ui.FinderConversationParentUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() throws Throwable {
        super.onResume();
        String str = "";
        int iS0 = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc().S0(1, 3, "");
        t32.h0 h0Var = (t32.h0) ((FinderBaseConversationFragment) T6()).e0();
        ht4.l0 l0VarC = h0Var.c();
        kotlin.jvm.internal.o.e(l0VarC, "null cannot be cast to non-null type com.tencent.mm.plugin.finder.storage.FinderConversationStorage");
        List listD1 = ((a30) l0VarC).d1(h0Var.f360439a, 0, 1, new int[]{3}, h0Var.f360441c);
        if (!listD1.isEmpty()) {
            str = ((t32.t) listD1.get(0)).f360518y1 + ':' + ((t32.t) listD1.get(0)).field_digest;
        }
        long j16 = listD1.isEmpty() ? 0L : ((t32.t) listD1.get(0)).field_updateTime;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderConversationParentUI", "[onResume] digest:" + str, null);
        a30 a30VarJc = ((dz0.w6) bv4.n0.c(dz0.w6.class)).Jc();
        a30VarJc.getClass();
        long jUptimeMillis = SystemClock.uptimeMillis();
        lt4.i0 i0Var = gl.v3.B;
        LinkedList linkedList = new LinkedList();
        LinkedList linkedList2 = new LinkedList();
        LinkedList linkedList3 = new LinkedList();
        lt4.i iVarD = gl.v3.H.i(1).d(gl.v3.G.i(3));
        lt4.d0 d0VarG = gl.v3.B.g(linkedList);
        d0VarG.f300465d = iVarD;
        d0VarG.f300467f = linkedList2;
        d0VarG.f300468g = linkedList3;
        lt4.g0 g0VarA = d0VarG.a();
        List listK = g0VarA.k(a30VarJc.f119331d, t32.t.class);
        String name = Thread.currentThread().getName();
        kotlin.jvm.internal.o.f(name, "getName(...)");
        String sql = g0VarA.f300524a;
        kotlin.jvm.internal.o.g(sql, "sql");
        new t32.r("FinderConversationStorage.getAliasConvCount", wk5.i0.s(sql, ',', ';', false, 4, null), SystemClock.uptimeMillis() - jUptimeMillis, name, 0L).a();
        int size = ((ArrayList) listK).size();
        t32.t tVarO0 = a30VarJc.O0("finderaliassessionholder");
        if (size <= 0) {
            long j17 = tVarO0.systemRowid;
            if (j17 > 0 && size == 0 && a30VarJc.delete(j17)) {
                a30VarJc.doNotify(tVarO0.field_sessionId, 6, tVarO0);
                return;
            }
            return;
        }
        if (tVarO0.systemRowid <= 0 || (kotlin.jvm.internal.o.b(str, tVarO0.field_digest) && j16 == tVarO0.field_updateTime)) {
            if (this.f120840r != iS0) {
                this.f120840r = iS0;
                a30VarJc.doNotify(tVarO0.field_sessionId, 1, tVarO0);
                return;
            }
            return;
        }
        tVarO0.field_digest = str;
        tVarO0.field_updateTime = j16;
        if (a30VarJc.update(tVarO0.systemRowid, tVarO0, false)) {
            a30VarJc.doNotify(tVarO0.field_sessionId, 1, tVarO0);
        }
    }
}
