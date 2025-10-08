package sz0;

import android.content.DialogInterface;
import com.tencent.mm.plugin.account.friend.ui.RecommendFriendUI;

/* loaded from: classes4.dex */
public class s0 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ RecommendFriendUI f359771d;

    public s0(RecommendFriendUI recommendFriendUI) {
        this.f359771d = recommendFriendUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) {
        this.f359771d.finish();
    }
}
