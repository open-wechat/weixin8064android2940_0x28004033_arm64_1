package com.tencent.mm.ui;

import android.content.DialogInterface;
import java.util.List;
import org.json.JSONException;

/* loaded from: classes.dex */
public class x4 implements DialogInterface.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FindMoreFriendsUI f199154d;

    public x4(FindMoreFriendsUI findMoreFriendsUI) {
        this.f199154d = findMoreFriendsUI;
    }

    @Override // android.content.DialogInterface.OnClickListener
    public void onClick(DialogInterface dialogInterface, int i16) throws JSONException {
        ((pp2.f5) bv4.n0.c(pp2.f5.class)).getClass();
        Boolean bool = Boolean.FALSE;
        k32.l lVar = k32.l.f286025e;
        lVar.getClass();
        k32.u0.r(lVar, kotlin.jvm.internal.o.b(bool, Boolean.TRUE) ? "remove_accept_protobuf" : "", null, false, false, null, null, 60, null);
        List list = FindMoreFriendsUI.K1;
        this.f199154d.z0(false, false);
    }
}
