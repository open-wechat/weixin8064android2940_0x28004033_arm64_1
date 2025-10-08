package com.tencent.mm.plugin.finder.feed.ui;

import android.app.Activity;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.protocal.protobuf.FinderAuthInfo;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Set;
import kotlin.Metadata;

@tw4.a(32)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameLiveAuthUI;", "Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameLiveBaseUI;", "Lcom/tencent/mm/modelbase/u0;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes.dex */
public final class FinderGameLiveAuthUI extends FinderGameLiveBaseUI implements com.tencent.mm.modelbase.u0 {

    /* renamed from: t */
    public final String f103462t = "Finder.FinderGameLiveAuthUI";

    /* renamed from: u */
    public int f103463u;

    /* renamed from: v */
    public boolean f103464v;

    /* renamed from: w */
    public boolean f103465w;

    /* renamed from: x */
    public boolean f103466x;

    /* renamed from: y */
    public kd2.g0 f103467y;

    public FinderGameLiveAuthUI() {
        int i16 = xb5.i.f422278a;
        this.f103463u = 1;
        this.f103466x = true;
    }

    public final void U6() {
        Class cls;
        View view;
        String avatarUrl;
        TextView textView;
        FinderAuthInfo finderAuthInfo;
        String authProfession;
        FinderAuthInfo finderAuthInfo2;
        com.tencent.mm.sdk.platformtools.m2.j(this.f103462t, "checkShow, mode:" + this.f103463u + ", account:" + ((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie() + ", checkingPost:" + this.f103465w, null);
        Object objM = rg0.j1.u().d().m(com.tencent.mm.storage.y2.USERINFO_FINDER_LIVE_GAME_PROTOCOL_SHOW_GUIDE_BOOLEAN_SYNC, Boolean.FALSE);
        kotlin.jvm.internal.o.e(objM, "null cannot be cast to non-null type kotlin.Boolean");
        boolean zBooleanValue = ((Boolean) objM).booleanValue();
        if (this.f103463u == 1 && !zBooleanValue) {
            d05.z zVar = d05.z.f207384a;
            ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).C3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).f110729o = new u4(this);
            ((com.tencent.mm.plugin.finder.live.viewmodel.g) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.g.class)).C3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.l) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l.class)).B3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.b) zVar.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.b.class)).C3();
            return;
        }
        if (!((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie()) {
            d05.z zVar2 = d05.z.f207384a;
            ((com.tencent.mm.plugin.finder.live.viewmodel.g) zVar2.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.g.class)).C3();
            com.tencent.mm.plugin.finder.live.viewmodel.l lVar = (com.tencent.mm.plugin.finder.live.viewmodel.l) zVar2.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l.class);
            if (com.tencent.mm.plugin.finder.assist.x2.f97170b == 19) {
                View view2 = lVar.f110750d;
                if (view2 == null) {
                    kotlin.jvm.internal.o.o("root");
                    throw null;
                }
                if (view2.getVisibility() == 8) {
                    com.tencent.mm.plugin.finder.assist.x2.f97169a.b(3);
                }
            }
            View view3 = lVar.f110750d;
            if (view3 == null) {
                kotlin.jvm.internal.o.o("root");
                throw null;
            }
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view3, arrayList.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view3.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view3, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveCreateAccountUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ((com.tencent.mm.plugin.finder.live.viewmodel.b) zVar2.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.b.class)).C3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar2.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).B3();
            this.f103464v = true;
            return;
        }
        if (this.f103463u != 1) {
            if (this.f103465w) {
                return;
            }
            d05.z zVar3 = d05.z.f207384a;
            ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar3.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).C3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar3.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).f110729o = new w4(this);
            ((com.tencent.mm.plugin.finder.live.viewmodel.g) zVar3.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.g.class)).C3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.l) zVar3.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l.class)).B3();
            ((com.tencent.mm.plugin.finder.live.viewmodel.b) zVar3.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.b.class)).C3();
            return;
        }
        d05.z zVar4 = d05.z.f207384a;
        com.tencent.mm.plugin.finder.live.viewmodel.g gVar = (com.tencent.mm.plugin.finder.live.viewmodel.g) zVar4.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.g.class);
        View view4 = gVar.f110651e;
        if (view4 == null) {
            kotlin.jvm.internal.o.o("root");
            throw null;
        }
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = je0.c.f279565a;
        arrayList2.add(0);
        Collections.reverse(arrayList2);
        ie0.a.d(view4, arrayList2.toArray(), "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view4.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(view4, "com/tencent/mm/plugin/finder/live/viewmodel/FinderGameLiveAccountUIC", "show", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = (ImageView) gVar.findViewById(R.id.d8);
        TextView textView2 = (TextView) gVar.findViewById(R.id.do_res_0x7f0900b0);
        ImageView imageView2 = (ImageView) gVar.findViewById(R.id.a86);
        TextView textView3 = (TextView) gVar.findViewById(R.id.dc);
        View viewFindViewById = gVar.findViewById(R.id.dp);
        View viewFindViewById2 = gVar.findViewById(R.id.dr);
        b32.s1 s1VarB = b32.h.f11556a.b(np2.c.e(gVar.getContext()));
        oe2.p1 p1Var = oe2.p1.f319052a;
        fj0.d dVarA = p1Var.a();
        String str = "";
        if (s1VarB != null) {
            cls = com.tencent.mm.plugin.finder.live.viewmodel.b.class;
            view = viewFindViewById;
            avatarUrl = s1VarB.getAvatarUrl();
        } else {
            cls = com.tencent.mm.plugin.finder.live.viewmodel.b.class;
            view = viewFindViewById;
            avatarUrl = "";
        }
        oe2.w wVar = new oe2.w(avatarUrl, null, 2, null);
        kotlin.jvm.internal.o.d(imageView);
        dVarA.c(wVar, imageView, p1Var.h(oe2.o1.f319029h));
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Activity context = gVar.getContext();
        String strG0 = s1VarB != null ? s1VarB.G0() : "";
        ((w90.e) xVar).getClass();
        textView2.setText(com.tencent.mm.pluginsdk.ui.span.a0.i(context, strG0));
        int authIconType = (s1VarB == null || (finderAuthInfo2 = s1VarB.field_authInfo) == null) ? 0 : finderAuthInfo2.getAuthIconType();
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        b32.g1 g1Var = b32.g1.f11555a;
        kotlin.jvm.internal.o.d(imageView2);
        View view5 = view;
        pp2.la.a(g1Var, imageView2, s1VarB != null ? s1VarB.field_authInfo : null, 0, 4, null);
        if (authIconType == 1) {
            textView = textView3;
            imageView2.setVisibility(0);
            if (s1VarB != null && (finderAuthInfo = s1VarB.field_authInfo) != null && (authProfession = finderAuthInfo.getAuthProfession()) != null) {
                str = authProfession;
            }
            textView.setText(str);
        } else if (authIconType != 2) {
            imageView2.setVisibility(8);
            textView = textView3;
            textView.setText("");
        } else {
            textView = textView3;
            imageView2.setVisibility(0);
            textView.setText("");
        }
        CharSequence text = textView.getText();
        if (text == null || text.length() == 0) {
            textView.setVisibility(8);
        } else {
            textView.setVisibility(0);
        }
        view5.setOnClickListener(new com.tencent.mm.plugin.finder.live.viewmodel.e(gVar));
        viewFindViewById2.setOnClickListener(new com.tencent.mm.plugin.finder.live.viewmodel.f(gVar));
        ((com.tencent.mm.plugin.finder.live.viewmodel.l) zVar4.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l.class)).B3();
        ((com.tencent.mm.plugin.finder.live.viewmodel.b) zVar4.a(this).a(cls)).C3();
        ((com.tencent.mm.plugin.finder.live.viewmodel.k2) zVar4.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.k2.class)).B3();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.ajq;
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.z.y0(new Class[]{com.tencent.mm.plugin.finder.live.viewmodel.g.class, com.tencent.mm.plugin.finder.live.viewmodel.l.class, com.tencent.mm.plugin.finder.live.viewmodel.b.class, com.tencent.mm.plugin.finder.live.viewmodel.k2.class, com.tencent.mm.plugin.finder.live.viewmodel.h.class});
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveBaseUI, com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(51);
        com.tencent.mm.plugin.finder.assist.b3.f96532a.a(findViewById(R.id.gir));
        Intent intent = getIntent();
        int i16 = xb5.i.f422278a;
        this.f103463u = intent.getIntExtra("KEY_AUTH_MODE", 1);
    }

    @Override // com.tencent.mm.plugin.finder.feed.ui.FinderGameLiveBaseUI, com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        rg0.j1.d().s(7289, this);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        if (!this.f103466x) {
            if (this.f103464v) {
                U6();
            }
        } else {
            if (((dz0.w6) ((pp2.f5) bv4.n0.c(pp2.f5.class))).Ie()) {
                U6();
            } else {
                rg0.j1.d().a(7289, this);
                ((dz0.d2) ((dz0.pa) bv4.n0.c(dz0.pa.class))).getClass();
                k12.b.f285577e.i0(8).j();
            }
            this.f103466x = false;
        }
    }

    @Override // com.tencent.mm.hellhoundlib.activities.HellActivity, com.tencent.mm.modelbase.u0
    public void onSceneEnd(int i16, int i17, String str, com.tencent.mm.modelbase.n1 n1Var) {
        if (i16 == 0 && i17 == 0) {
            U6();
        } else {
            tw4.u7.makeText(getContext(), R.string.dgq, 0).show();
        }
    }
}
