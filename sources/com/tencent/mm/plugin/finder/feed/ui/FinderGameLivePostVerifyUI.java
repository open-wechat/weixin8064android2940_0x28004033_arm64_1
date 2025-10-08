package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMLiveFinderUI;
import com.tencent.mm.protocal.protobuf.FinderObject;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Set;
import kotlin.Metadata;
import wq4.cv0;
import wq4.ic2;
import wq4.jp1;
import wq4.rv1;
import wq4.sv1;

@tw4.a(39)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/FinderGameLivePostVerifyUI;", "Lcom/tencent/mm/plugin/finder/ui/MMLiveFinderUI;", "Lcom/tencent/mm/plugin/finder/live/viewmodel/b1;", "<init>", "()V", "plugin-finder-live_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes.dex */
public final class FinderGameLivePostVerifyUI extends MMLiveFinderUI implements com.tencent.mm.plugin.finder.live.viewmodel.b1 {

    /* renamed from: x, reason: collision with root package name */
    public static final /* synthetic */ int f103470x = 0;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f103471s = oh5.h.a(new z4(this));

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f103472t = oh5.h.a(new e5(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f103473u = oh5.h.a(new b5(this));

    /* renamed from: v, reason: collision with root package name */
    public final oh5.g f103474v = oh5.h.a(new a5(this));

    /* renamed from: w, reason: collision with root package name */
    public final oh5.g f103475w = oh5.h.a(new d5(this));

    public FinderGameLivePostVerifyUI() {
        Intent intent = getIntent();
        if (intent != null) {
            intent.getIntExtra("LANDSCAPE_TYPE", 0);
        }
    }

    public final int U6() {
        Intent intent = getIntent();
        Integer numValueOf = intent != null ? Integer.valueOf(intent.getIntExtra("LANDSCAPE_TYPE", 0)) : null;
        if (numValueOf != null && numValueOf.intValue() == 1) {
            return 0;
        }
        return (numValueOf != null && numValueOf.intValue() == 2) ? 8 : -1;
    }

    public void V6(boolean z16, cv0 cv0Var, ic2 ic2Var, boolean z17, int i16, long j16) {
        Object next;
        String objectNonceId;
        if (!z16) {
            finish();
            return;
        }
        if (!z17 || ((Boolean) ((oh5.n) this.f103473u).getValue()).booleanValue()) {
            String str = (String) ((oh5.n) this.f103471s).getValue();
            i62.v vVar = new i62.v(str == null ? "" : str, 0, false, null, false, null, 60, null);
            vVar.q(this, getResources().getString(R.string.f9y), 500L);
            ma5.g gVarJ = vVar.j();
            gVarJ.m(this);
            gVarJ.K(new c5(this, i16, j16, cv0Var));
            return;
        }
        if (cv0Var != null) {
            LinkedList linkedList = new LinkedList();
            LinkedList linkedList2 = cv0Var.R;
            if (linkedList2 != null) {
                Iterator it = linkedList2.iterator();
                while (it.hasNext()) {
                    LinkedList list = ((sv1) it.next()).getList(0);
                    if (list != null) {
                        if (!(!list.isEmpty())) {
                            list = null;
                        }
                        if (list != null) {
                            linkedList.addAll(list);
                        }
                    }
                }
            }
            Iterator it5 = linkedList.iterator();
            while (true) {
                if (!it5.hasNext()) {
                    next = null;
                    break;
                } else {
                    next = it5.next();
                    if ((((rv1) next).getInteger(6) & 1) == 1) {
                        break;
                    }
                }
            }
            rv1 rv1Var = (rv1) next;
            bv4.m mVarC = bv4.n0.c(dz0.na.class);
            kotlin.jvm.internal.o.f(mVarC, "getService(...)");
            dz0.na naVar = (dz0.na) mVarC;
            FinderObject finderObject = cv0Var.f396795i;
            kotlin.jvm.internal.o.d(finderObject);
            long id6 = finderObject.getId();
            FinderObject finderObject2 = cv0Var.f396795i;
            if (finderObject2 == null || (objectNonceId = finderObject2.getObjectNonceId()) == null) {
                objectNonceId = "";
            }
            FinderObject finderObject3 = cv0Var.f396795i;
            kotlin.jvm.internal.o.d(finderObject3);
            jp1 liveInfo = finderObject3.getLiveInfo();
            kotlin.jvm.internal.o.d(liveInfo);
            FinderObject finderObject4 = cv0Var.f396795i;
            dz0.na.n4(naVar, this, id6, objectNonceId, liveInfo, null, rv1Var, null, null, finderObject4 != null ? finderObject4.getSessionBuffer() : null, cv0Var.f396799o, new Intent(), 208, null);
        }
        finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return U6();
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        return ph5.o1.a(com.tencent.mm.plugin.finder.live.viewmodel.l1.class);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMLiveFinderUI, com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        supportRequestWindowFeature(1);
        super.onCreate(bundle);
        if (((com.tencent.mm.feature.finder.live.v4) ((s00.x0) bv4.n0.c(s00.x0.class))).Ce()) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderGameLivePostVerifyUI", "onCreate: isVisitorLiving = true, finish!", null);
            tw4.u7.makeText(getContext(), getContext().getResources().getString(R.string.cmy), 0).show();
            finish();
            return;
        }
        setRequestedOrientation(U6());
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(67108864);
        getWindow().clearFlags(67108864);
        getWindow().getDecorView().setSystemUiVisibility(1792);
        getWindow().addFlags(Integer.MIN_VALUE);
        getWindow().setStatusBarColor(0);
        getWindow().setNavigationBarColor(0);
        getWindow().setFormat(-3);
        getWindow().setSoftInputMode(51);
        ((com.tencent.mm.plugin.finder.live.viewmodel.l1) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l1.class)).f110754f = this;
        ((com.tencent.mm.plugin.finder.live.viewmodel.l1) d05.z.f207384a.a(this).a(com.tencent.mm.plugin.finder.live.viewmodel.l1.class)).f110755g = 14;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public void onCreateBeforeSetContentView() {
        super.onCreateBeforeSetContentView();
        S6(true);
        setTheme(R.style.f49890l8);
    }
}
