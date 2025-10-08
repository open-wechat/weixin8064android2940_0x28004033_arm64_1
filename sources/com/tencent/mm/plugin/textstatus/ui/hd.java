package com.tencent.mm.plugin.textstatus.ui;

import android.view.View;
import com.tencent.mm.autogen.events.StatusSquareItemScrollEvent;
import dl.xx;

/* loaded from: classes10.dex */
public final class hd implements Runnable {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ String f164050d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ TextStatusOtherTopicFriendsActivity f164051e;

    public hd(String str, TextStatusOtherTopicFriendsActivity textStatusOtherTopicFriendsActivity) {
        this.f164050d = str;
        this.f164051e = textStatusOtherTopicFriendsActivity;
    }

    @Override // java.lang.Runnable
    public final void run() {
        StatusSquareItemScrollEvent statusSquareItemScrollEvent = new StatusSquareItemScrollEvent();
        xx xxVar = statusSquareItemScrollEvent.f52209g;
        String str = this.f164050d;
        xxVar.f214605a = str;
        if (!(str == null || wk5.n0.K(str))) {
            dd ddVar = TextStatusOtherTopicFriendsActivity.f163719y;
            View viewFindViewWithTag = this.f164051e.M6().findViewWithTag("status_avatar_" + str);
            if (viewFindViewWithTag != null) {
                int[] iArr = new int[2];
                viewFindViewWithTag.getLocationInWindow(iArr);
                int i16 = iArr[0];
                int i17 = iArr[1];
                xxVar.f214606b = i16;
                xxVar.f214607c = i17;
            }
        }
        statusSquareItemScrollEvent.e();
    }
}
