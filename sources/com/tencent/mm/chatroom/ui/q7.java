package com.tencent.mm.chatroom.ui;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.chatroom.ui.preference.StillNotifyMessageManagerFollowMemberPreference;
import java.util.ArrayList;
import java.util.Iterator;

/* loaded from: classes.dex */
public final class q7 implements a65.a {

    /* renamed from: a, reason: collision with root package name */
    public final /* synthetic */ RoomStillNotifyMessageManagerUI f61485a;

    /* renamed from: b, reason: collision with root package name */
    public final /* synthetic */ String f61486b;

    public q7(RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI, String str) {
        this.f61485a = roomStillNotifyMessageManagerUI;
        this.f61486b = str;
    }

    @Override // a65.a
    public Object call(Object obj) {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        Object[] objArr = new Object[4];
        objArr[0] = 447;
        objArr[1] = Integer.valueOf(fVar.f66521b);
        objArr[2] = Integer.valueOf(fVar.f66520a);
        String str = fVar.f66522c;
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        if (str == null) {
            str = "";
        }
        objArr[3] = str;
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.RoomStillNotifyMessageManagerUI", "scene type:%s errCode:%s, errType:%s, errMsg:%s", objArr);
        RoomStillNotifyMessageManagerUI roomStillNotifyMessageManagerUI = this.f61485a;
        com.tencent.mm.ui.widget.dialog.r3 r3Var = roomStillNotifyMessageManagerUI.f60941o;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        if (fVar.f66520a != 0 || fVar.f66521b != 0) {
            AppCompatActivity context = roomStillNotifyMessageManagerUI.getContext();
            String str2 = fVar.f66522c;
            String string = roomStillNotifyMessageManagerUI.getString(R.string.f49147k22);
            if (str2 == null) {
                str2 = string;
            }
            tw4.e1.r(context, str2, roomStillNotifyMessageManagerUI.getString(R.string.f46545yv));
            return null;
        }
        ArrayList arrayList = roomStillNotifyMessageManagerUI.f60940n;
        Iterator it = arrayList.iterator();
        kotlin.jvm.internal.o.f(it, "iterator(...)");
        while (it.hasNext()) {
            Object next = it.next();
            kotlin.jvm.internal.o.f(next, "next(...)");
            if (((com.tencent.mm.storage.d3) next).h1().equals(this.f61486b)) {
                it.remove();
            }
        }
        StillNotifyMessageManagerFollowMemberPreference stillNotifyMessageManagerFollowMemberPreferenceM6 = roomStillNotifyMessageManagerUI.M6();
        if (stillNotifyMessageManagerFollowMemberPreferenceM6 == null) {
            return null;
        }
        stillNotifyMessageManagerFollowMemberPreferenceM6.V(arrayList);
        return null;
    }
}
