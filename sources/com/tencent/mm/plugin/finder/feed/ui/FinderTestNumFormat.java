package com.tencent.mm.plugin.finder.feed.ui;

import android.os.Bundle;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.ui.widget.MMEditText;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes6.dex */
public final class FinderTestNumFormat extends MMFinderUI implements com.tencent.mm.modelbase.u0 {
    public static final /* synthetic */ int D = 0;

    /* renamed from: q */
    public final oh5.g f103816q = oh5.h.a(new pk(this));

    /* renamed from: r */
    public final oh5.g f103817r = oh5.h.a(new ek(this));

    /* renamed from: s */
    public final oh5.g f103818s = oh5.h.a(new lk(this));

    /* renamed from: t */
    public final oh5.g f103819t = oh5.h.a(new nk(this));

    /* renamed from: u */
    public final oh5.g f103820u = oh5.h.a(new ok(this));

    /* renamed from: v */
    public final oh5.g f103821v = oh5.h.a(new kk(this));

    /* renamed from: w */
    public final oh5.g f103822w = oh5.h.a(new dk(this));

    /* renamed from: x */
    public final oh5.g f103823x = oh5.h.a(new mk(this));

    /* renamed from: y */
    public final oh5.g f103824y = oh5.h.a(new ck(this));

    /* renamed from: z */
    public final oh5.g f103825z = oh5.h.a(new gk(this));
    public final oh5.g A = oh5.h.a(new fk(this));
    public final oh5.g B = oh5.h.a(new bk(this));
    public final oh5.g C = oh5.h.a(new ak(this));

    public final void T6() {
        View view = (View) ((oh5.n) this.f103820u).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat", "initCommentConfig", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat", "initCommentConfig", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
        f0Var.f292775d = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_INT_SYNC, 100);
        kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
        f0Var2.f292775d = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_COUNT_INT_SYNC, 2);
        kotlin.jvm.internal.f0 f0Var3 = new kotlin.jvm.internal.f0();
        f0Var3.f292775d = rg0.j1.u().d().r(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_COMMENT_INTERVAL_SPEED_INT_SYNC, 200);
        oh5.g gVar = this.f103821v;
        ((MMEditText) ((oh5.n) gVar).getValue()).setHint("\u95f4\u9694\u591a\u5c11\u6beb\u79d2\u53d6\u8bc4\u8bba\uff08\u5f53\u524d:" + f0Var.f292775d + '\uff09');
        oh5.g gVar2 = this.f103822w;
        ((MMEditText) ((oh5.n) gVar2).getValue()).setHint("\u6bcf\u6b21\u53d6\u591a\u5c11\u6761\uff08\u5f53\u524d:" + f0Var2.f292775d + '\uff09');
        oh5.g gVar3 = this.f103823x;
        ((MMEditText) ((oh5.n) gVar3).getValue()).setHint("\u8bc4\u8bba\u6ed1\u52a8\u901f\u5ea6,\u8d8a\u5927\u8d8a\u6162\uff08\u5f53\u524d:" + f0Var3.f292775d + '\uff09');
        ((MMEditText) ((oh5.n) gVar).getValue()).setText("");
        ((MMEditText) ((oh5.n) gVar2).getValue()).setText("");
        ((MMEditText) ((oh5.n) gVar3).getValue()).setText("");
        ((View) ((oh5.n) this.f103824y).getValue()).setOnClickListener(new hk(this, f0Var, f0Var2, f0Var3));
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.awc;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        int intExtra = getIntent().getIntExtra("SCENE_TEST_PAGE", 1);
        if (intExtra != 1) {
            if (intExtra == 2) {
                T6();
                return;
            }
            return;
        }
        View view = (View) ((oh5.n) this.f103816q).getValue();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat", "initTestNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/feed/ui/FinderTestNumFormat", "initTestNum", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ((MMEditText) ((oh5.n) this.f103817r).getValue()).addTextChangedListener(new jk(this));
        ((View) ((oh5.n) this.A).getValue()).setOnClickListener(new ik(this));
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        rg0.j1.n().f345592b.s(233, this);
        if (i16 == 0 && i17 == 0) {
            kotlin.jvm.internal.o.e(n1Var, "null cannot be cast to non-null type com.tencent.mm.feature.geta8key.api.INetSceneGetA8Key");
            ((MMEditText) ((oh5.n) this.B).getValue()).setText(((com.tencent.mm.modelsimple.j0) ((q20.k) n1Var)).S());
        }
    }
}
