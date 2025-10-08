package com.tencent.mm.sns_compose;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import com.tencent.mm.autogen.mmdata.rpt.MomentsTogetherHistoryBrowsingStruct;
import com.tencent.mm.mm_compose.MMComposeView;
import com.tencent.mm.sdk.coroutines.LifecycleScope;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sns_compose.page.p1;
import com.tencent.mm.ui.MMComposeActivity;
import hu4.d;
import hu4.e;
import hu4.f;
import java.util.ArrayList;
import k6.a;
import k6.j;
import kotlin.Metadata;
import kotlin.jvm.internal.i0;
import kotlin.jvm.internal.o;
import lu4.u;
import oh5.g;
import oh5.h;
import oh5.l;
import oh5.n;
import ph5.n0;
import q1.i;
import v6.b;
import v6.c;

@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/sns_compose/SnsWithTaUI;", "Lcom/tencent/mm/ui/MMComposeActivity;", "<init>", "()V", "sns-compose_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class SnsWithTaUI extends MMComposeActivity {

    /* renamed from: h, reason: collision with root package name */
    public static final /* synthetic */ int f182936h = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f182937e;

    /* renamed from: f, reason: collision with root package name */
    public final long f182938f = System.currentTimeMillis();

    /* renamed from: g, reason: collision with root package name */
    public final g f182939g = h.a(new f(this));

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View getLayoutView() {
        MMComposeView mMComposeView = new MMComposeView(this, null);
        mMComposeView.setContent(i.c(880148175, true, new d(this)));
        return mMComposeView;
    }

    @Override // com.tencent.mm.ui.MMComposeActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws IllegalAccessException, InstantiationException {
        super.onCreate(bundle);
        p1 p1Var = (p1) ((n) this.f182939g).getValue();
        p1Var.getClass();
        p1Var.f183083d = new LifecycleScope("compose_playVideo", this, 0, 4, null);
        Context context = a3.f181960a;
        o.f(context, "getContext(...)");
        if (!lu4.d.f300765a) {
            lu4.d.f300765a = true;
            k6.i iVar = new k6.i(context);
            Bitmap.Config bitmapConfig = Bitmap.Config.ARGB_8888;
            o.g(bitmapConfig, "bitmapConfig");
            c cVarA = c.a(iVar.f286542b, null, null, null, bitmapConfig, false, false, null, null, null, null, null, null, 4087, null);
            iVar.f286542b = cVarA;
            iVar.f286542b = c.a(cVarA, null, null, null, null, false, false, null, null, null, b.ENABLED, null, null, 3583, null);
            ArrayList arrayList = new ArrayList();
            ArrayList arrayList2 = new ArrayList();
            ArrayList arrayList3 = new ArrayList();
            ArrayList arrayList4 = new ArrayList();
            arrayList3.add(new l(new u(), Uri.class));
            arrayList4.add(new ju4.c(context));
            iVar.f286543c = new k6.c(n0.Q0(arrayList), n0.Q0(arrayList2), n0.Q0(arrayList3), n0.Q0(arrayList4));
            j jVarA = iVar.a();
            synchronized (a.class) {
                a.f286528b = jVarA;
            }
        }
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        this.f182937e = getIntent().getIntExtra("CONTACT_INFO_UI_SOURCE", 0);
        lp1.f fVar = lp1.g.f299044a;
        String strD = i0.a(MomentsTogetherHistoryBrowsingStruct.class).d();
        o.d(strD);
        fVar.h("MomentsTogetherHistoryBrowsing", strD);
        fVar.i("MomentsTogetherHistoryBrowsing", "ifRedDot", Integer.valueOf(getIntent().getIntExtra("has_dot", 0)));
        fVar.i("MomentsTogetherHistoryBrowsing", oa.b.SOURCE, Integer.valueOf(this.f182937e));
        fVar.i("MomentsTogetherHistoryBrowsing", "withFriendFeedTime", Long.valueOf(System.currentTimeMillis()));
        fVar.i("MomentsTogetherHistoryBrowsing", "pageOwnerUsername", "");
        setBackBtn(new e(this));
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long jCurrentTimeMillis = System.currentTimeMillis() - this.f182938f;
        lp1.f fVar = lp1.g.f299044a;
        fVar.i("MomentsTogetherHistoryBrowsing", "withFriendFeedTime", Long.valueOf(jCurrentTimeMillis));
        fVar.i("MomentsTogetherHistoryBrowsing", "ownerSetting", 0);
        fVar.i("SnsUserBehaviourInfo", "withFriendsStayTime", Long.valueOf(jCurrentTimeMillis));
        lp1.f.b(fVar, "MomentsTogetherHistoryBrowsing", false, false, 6, null);
    }
}
