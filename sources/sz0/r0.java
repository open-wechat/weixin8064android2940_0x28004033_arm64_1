package sz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;

/* loaded from: classes8.dex */
public class r0 implements DialogInterface.OnCancelListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ rz0.f1 f359768d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ RecommendFriendUI f359769e;

    public r0(RecommendFriendUI recommendFriendUI, rz0.f1 f1Var) {
        this.f359769e = recommendFriendUI;
        this.f359768d = f1Var;
    }

    @Override // android.content.DialogInterface.OnCancelListener
    public void onCancel(DialogInterface dialogInterface) {
        rg0.j1.d().d(this.f359768d);
        this.f359769e.finish();
    }
}
