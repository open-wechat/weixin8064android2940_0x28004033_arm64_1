package wd2;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.component.UIComponent;
import java.util.HashMap;

/* loaded from: classes3.dex */
public final class t4 extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final String f391088d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f391089e;

    /* renamed from: f, reason: collision with root package name */
    public long f391090f;

    /* renamed from: g, reason: collision with root package name */
    public ViewGroup f391091g;

    /* renamed from: h, reason: collision with root package name */
    public int f391092h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f391093i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public t4(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f391088d = "FinderLiveExitAnimateOp@" + hashCode() + '}';
    }

    public final void B3(String str) {
        com.tencent.mm.sdk.platformtools.m2.j(this.f391088d, "notifyFinish source: " + str + " start finish", null);
        this.f391089e = true;
        getActivity().finish();
        y72.a aVar = y72.a.f432712a;
        StringBuilder sb6 = new StringBuilder("clearFluentList fluentExitLiveRoomPlayerList: ");
        HashMap map = y72.a.f432714c;
        sb6.append(map.size());
        sb6.append(" directorSize: ");
        HashMap map2 = y72.a.f432713b;
        sb6.append(map2.size());
        com.tencent.mm.sdk.platformtools.m2.j("FinderFluentReplaySwitchManager", sb6.toString(), null);
        map2.clear();
        map.clear();
    }

    public final void C3() {
        getActivity().getWindow().setBackgroundDrawable(new ColorDrawable(0));
        getActivity().getWindow().getDecorView().setBackgroundColor(0);
        y72.r rVarB = y72.a.f432712a.b(this.f391090f);
        if (rVarB == null || !(rVarB instanceof y72.f)) {
            B3("director = null");
            return;
        }
        if (rVarB.d() == null) {
            B3("onDirectorExit object = null");
            return;
        }
        y72.n nVarD = rVarB.d();
        kotlin.jvm.internal.o.d(nVarD);
        up2.a aVar = nVarD.f432754a;
        long j16 = this.f391090f;
        ViewGroup viewGroup = this.f391091g;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("parentView");
            throw null;
        }
        e82.a aVar2 = new e82.a(aVar, j16, viewGroup, null);
        rVarB.a(aVar2);
        com.tencent.mm.sdk.platformtools.m2.j(this.f391088d, "onDirectorExit params = " + aVar2, null);
        rVarB.f(new s4(this));
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public boolean onBackPressed() {
        this.f391093i = true;
        return super.onBackPressed();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        long longExtra = getIntent().getLongExtra("CURRENT_FEED_ID", 0L);
        this.f391090f = longExtra;
        y72.r rVarB = y72.a.f432712a.b(longExtra);
        this.f391092h = rVarB != null ? rVarB.hashCode() : 0;
        com.tencent.mm.sdk.platformtools.m2.j(this.f391088d, "onCreate currentFeedId: " + this.f391090f + " directorHashCode: " + this.f391092h, null);
        View viewFindViewById = getActivity().findViewById(R.id.gd9);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f391091g = (ViewGroup) viewFindViewById;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        String str = this.f391088d;
        com.tencent.mm.sdk.platformtools.m2.j(str, "onDestroy", null);
        y72.a aVar = y72.a.f432712a;
        y72.r rVarB = aVar.b(this.f391090f);
        StringBuilder sb6 = new StringBuilder("directorHashCode: ");
        sb6.append(this.f391092h);
        sb6.append(" direct: ");
        sb6.append(rVarB != null ? rVarB.hashCode() : 0);
        com.tencent.mm.sdk.platformtools.m2.j(str, sb6.toString(), null);
        if ((rVarB != null ? rVarB.hashCode() : 0) == this.f391092h) {
            aVar.a(this.f391090f);
        }
    }
}
