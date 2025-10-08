package com.tencent.mm.plugin.finder.ui;

import android.view.View;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.ArrayList;
import java.util.Collections;
import kotlin.Metadata;
import org.json.JSONException;

@Metadata(d1 = {"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u000e\u0012\u0004\u0012\u00020\u0002\u0012\u0004\u0012\u00020\u00030\u0001B\u0007\u00a2\u0006\u0004\b\u0004\u0010\u0005\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderBaseFeedUI;", "Lcom/tencent/mm/plugin/finder/feed/a9;", "Lcom/tencent/mm/plugin/finder/ui/dk;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderShareFeedDetailUI extends FinderBaseFeedUI<com.tencent.mm.plugin.finder.feed.a9, dk> {

    /* renamed from: J, reason: collision with root package name */
    public static final /* synthetic */ int f121111J = 0;
    public com.tencent.mm.protobuf.g D;
    public int E;
    public View G;
    public View H;
    public boolean I;

    /* renamed from: s, reason: collision with root package name */
    public dk f121113s;

    /* renamed from: t, reason: collision with root package name */
    public com.tencent.mm.plugin.finder.feed.a9 f121114t;

    /* renamed from: u, reason: collision with root package name */
    public long f121115u;

    /* renamed from: x, reason: collision with root package name */
    public int f121118x;

    /* renamed from: r, reason: collision with root package name */
    public final String f121112r = "Finder.FinderShareFeedDetailUI";

    /* renamed from: v, reason: collision with root package name */
    public String f121116v = "";

    /* renamed from: w, reason: collision with root package name */
    public String f121117w = "";

    /* renamed from: y, reason: collision with root package name */
    public final int f121119y = 2;

    /* renamed from: z, reason: collision with root package name */
    public String f121120z = "";
    public final oh5.g A = oh5.h.a(new zg(this));
    public final oh5.g B = oh5.h.a(new ah(this));
    public boolean C = true;
    public final boolean F = ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).xg();

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    /* renamed from: N6 */
    public int getA() {
        return 25;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI
    public int P6() {
        return 2;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public com.tencent.mm.plugin.finder.feed.l0 T6() {
        dk dkVar = this.f121113s;
        if (dkVar != null) {
            return dkVar;
        }
        kotlin.jvm.internal.o.o("presenter");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public com.tencent.mm.plugin.finder.feed.r0 U6() {
        com.tencent.mm.plugin.finder.feed.a9 a9Var = this.f121114t;
        if (a9Var != null) {
            return a9Var;
        }
        kotlin.jvm.internal.o.o("viewCallback");
        throw null;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public void V6() {
        setMMTitle(R.string.f8e);
        View viewFindViewById = findViewById(R.id.mss);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.H = viewFindViewById;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI", "initViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI
    public void W6() {
        h42.c cVarO0;
        h42.c cVarO02;
        FinderItem finderItemH;
        this.f121115u = getIntent().getLongExtra("feed_object_id", 0L);
        String stringExtra = getIntent().getStringExtra("feed_encrypted_object_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f121116v = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("feed_object_nonceId");
        this.f121117w = stringExtra2 != null ? stringExtra2 : "";
        this.f121118x = getIntent().getIntExtra("report_scene", 0);
        this.f121120z = getIntent().getStringExtra("from_user");
        this.C = getIntent().getBooleanExtra("key_show_jump_entry", true);
        this.E = getIntent().getIntExtra("key_source_comment_scene", 0);
        String stringExtra3 = getIntent().getStringExtra("key_like_buffer");
        if (stringExtra3 != null && !com.tencent.mm.sdk.platformtools.x8.K0(stringExtra3)) {
            this.D = com.tencent.mm.protobuf.g.b(com.tencent.mm.sdk.platformtools.x8.h(stringExtra3));
        }
        if (this.f121115u == 0 && com.tencent.mm.sdk.platformtools.x8.K0(this.f121116v)) {
            com.tencent.mm.sdk.platformtools.m2.s(this.f121112r, "objectId " + this.f121115u + ", encryptedObjectId " + this.f121116v + ", finish", null);
            finish();
        }
        boolean z16 = !this.F;
        int i16 = this.f121119y;
        dk dkVar = new dk(i16, this, z16);
        this.f121113s = dkVar;
        this.f121114t = new com.tencent.mm.plugin.finder.feed.a9(this, dkVar, this.f121119y, 25, z16);
        long j16 = this.f121115u;
        if (j16 != 0 && (finderItemH = cl2.k.f24702a.h(j16)) != null) {
            BaseFinderFeed baseFinderFeedP = dl2.t.f214868a.p(finderItemH);
            dk dkVar2 = this.f121113s;
            if (dkVar2 == null) {
                kotlin.jvm.internal.o.o("presenter");
                throw null;
            }
            ArrayList arrayList = dkVar2.f105374t;
            if (arrayList != null) {
                arrayList.add(baseFinderFeedP);
            }
        }
        if (this.f121118x != 0) {
            ql3.f.INSTANCE.idkeyStat(1278L, 14L, 1L, false);
        }
        X6().v0(i16, 25, new bh(this));
        AppCompatActivity context = getContext();
        kotlin.jvm.internal.o.f(context, "getContext(...)");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        if (jzVar != null && (cVarO02 = pp2.k9.O0(jzVar, 0, 1, null)) != null) {
            cVarO02.a(X6());
        }
        oh5.g gVar = this.B;
        pp2.i7 i7Var = (pp2.i7) ((oh5.n) gVar).getValue();
        ch chVar = new ch(this);
        com.tencent.mm.plugin.finder.feed.a9 a9Var = this.f121114t;
        if (a9Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        ((com.tencent.mm.plugin.finder.feed.model.e4) i7Var).x0(chVar, a9Var.getRecyclerView());
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        if (jzVar2 == null || (cVarO0 = pp2.k9.O0(jzVar2, 0, 1, null)) == null) {
            return;
        }
        com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) gVar).getValue());
        e4Var.getClass();
        cVarO0.a(e4Var);
    }

    public final com.tencent.mm.plugin.finder.feed.model.m0 X6() {
        return (com.tencent.mm.plugin.finder.feed.model.m0) ((oh5.n) this.A).getValue();
    }

    public final void Y6(Integer num, String str) {
        com.tencent.mm.plugin.finder.feed.a9 a9Var = this.f121114t;
        if (a9Var == null) {
            kotlin.jvm.internal.o.o("viewCallback");
            throw null;
        }
        a9Var.getRecyclerView().setVisibility(8);
        View view = this.H;
        if (view == null) {
            kotlin.jvm.internal.o.o("tipsLayout");
            throw null;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI", "showErrorUi", "(Ljava/lang/Integer;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/finder/ui/FinderShareFeedDetailUI", "showErrorUi", "(Ljava/lang/Integer;Ljava/lang/String;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View view2 = this.H;
        if (view2 == null) {
            kotlin.jvm.internal.o.o("tipsLayout");
            throw null;
        }
        TextView textView = (TextView) view2.findViewById(R.id.cti);
        if (num != null && num.intValue() == -4011) {
            if (str != null) {
                if (!(str.length() == 0)) {
                    textView.setText(str);
                    return;
                }
            }
            textView.setText(R.string.cv_);
            return;
        }
        if (num != null && num.intValue() == -4033) {
            if (str != null) {
                if (!(str.length() == 0)) {
                    textView.setText(str);
                    return;
                }
            }
            textView.setText(R.string.cwu);
            return;
        }
        if (num == null || num.intValue() != -4036) {
            textView.setText(R.string.cv_);
            return;
        }
        if (str != null) {
            if (!(str.length() == 0)) {
                textView.setText(str);
                return;
            }
        }
        textView.setText(R.string.f47928f45);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.f45151b91;
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        h42.c cVarO0;
        h42.c cVarO02;
        if (this.f121118x != 0 && !this.I) {
            bv4.m mVarC = bv4.n0.c(fk2.f3.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            fk2.f3 f3Var = (fk2.f3) mVarC;
            long j16 = this.f121115u;
            int i16 = this.f121118x;
            String str = this.f121120z;
            if (str == null) {
                str = "";
            }
            String str2 = str;
            AppCompatActivity context = getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
            f3Var.jd(j16, i16, str2, 0, (384 & 16) != 0 ? 0 : 0, (384 & 32) != 0 ? null : jzVar != null ? jzVar.J3().getString(1) : null, (384 & 64) != 0 ? 0 : this.E, (384 & 128) != 0 ? 0L : 0L, (384 & 256) != 0 ? null : null);
            this.I = true;
        }
        X6().onDetach();
        AppCompatActivity context2 = getContext();
        kotlin.jvm.internal.o.f(context2, "getContext(...)");
        jz jzVar2 = context2 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context2).a(jz.class) : null;
        if (jzVar2 != null && (cVarO02 = pp2.k9.O0(jzVar2, 0, 1, null)) != null) {
            cVarO02.d(X6());
        }
        oh5.g gVar = this.B;
        ((com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) gVar).getValue())).onDetach();
        AppCompatActivity context3 = getContext();
        kotlin.jvm.internal.o.f(context3, "getContext(...)");
        jz jzVar3 = context3 instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context3).a(jz.class) : null;
        if (jzVar3 != null && (cVarO0 = pp2.k9.O0(jzVar3, 0, 1, null)) != null) {
            com.tencent.mm.plugin.finder.feed.model.e4 e4Var = (com.tencent.mm.plugin.finder.feed.model.e4) ((pp2.i7) ((oh5.n) gVar).getValue());
            e4Var.getClass();
            cVarO0.d(e4Var);
        }
        dk dkVar = this.f121113s;
        if (dkVar == null) {
            kotlin.jvm.internal.o.o("presenter");
            throw null;
        }
        dkVar.onDetach();
        super.onDestroy();
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderBaseFeedUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (((ad0) ((pp2.ia) bv4.n0.c(pp2.ia.class))).da() && ((Number) a20.f118939a.y().p()).intValue() == 1) {
            Y6(-4036, getContext().getResources().getString(R.string.f7n));
            return;
        }
        long j16 = this.f121115u;
        String str = this.f121117w;
        String str2 = this.f121116v;
        jz jzVar = (jz) d05.z.f207384a.a(this).a(jz.class);
        new g32.w3(j16, str, 25, 2, "", true, null, null, 0L, null, false, false, str2, jzVar != null ? jzVar.J3() : null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67096512, null).j().s(new eh(this));
    }
}
