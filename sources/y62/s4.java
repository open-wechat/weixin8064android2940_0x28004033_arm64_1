package y62;

import android.content.Context;
import com.tencent.mm.ui.widget.MMSwitchBtn;
import com.tencent.mm.view.recyclerview.WxRecyclerView;
import java.util.ArrayList;

/* loaded from: classes.dex */
public final class s4 implements y45.u1 {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ u4 f431673a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ MMSwitchBtn f431674b;

    /* renamed from: c, reason: collision with root package name */
    public final /* synthetic */ Context f431675c;

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ ArrayList f431676d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ WxRecyclerView f431677e;

    public s4(u4 u4Var, MMSwitchBtn mMSwitchBtn, Context context, ArrayList arrayList, WxRecyclerView wxRecyclerView) {
        this.f431673a = u4Var;
        this.f431674b = mMSwitchBtn;
        this.f431675c = context;
        this.f431676d = arrayList;
        this.f431677e = wxRecyclerView;
    }

    @Override // y45.u1
    public final void onStatusChange(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("Finder.GestureEffectAnchorSettingController", "switchBtn click, " + z16, null);
        if (z16 != u4.f431880n.c(this.f431673a.getStore().getLiveRoomData())) {
            this.f431674b.setEnabled(false);
            u4 u4Var = this.f431673a;
            ld2.u.d(u4Var, null, null, new r4(this.f431675c, u4Var, z16, this.f431674b, this.f431676d, this.f431677e, null), 3, null);
        }
    }
}
