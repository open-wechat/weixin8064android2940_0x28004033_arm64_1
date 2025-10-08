package com.tencent.mm.ui.conversation;

import android.os.Bundle;
import com.tencent.mm.ui.LauncherUI;

/* loaded from: classes7.dex */
public class s2 implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ LauncherUI f195195d;

    /* renamed from: e */
    public final /* synthetic */ com.tencent.mm.storage.p3 f195196e;

    /* renamed from: f */
    public final /* synthetic */ Bundle f195197f;

    public s2(t2 t2Var, LauncherUI launcherUI, com.tencent.mm.storage.p3 p3Var, Bundle bundle) {
        this.f195195d = launcherUI;
        this.f195196e = p3Var;
        this.f195197f = bundle;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        if (!((Boolean) obj).booleanValue()) {
            return null;
        }
        this.f195195d.startChatting(this.f195196e.l1(), this.f195197f, true);
        return null;
    }
}
