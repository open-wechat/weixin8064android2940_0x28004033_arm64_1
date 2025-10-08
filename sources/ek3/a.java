package ek3;

import android.os.Bundle;
import android.view.View;
import bk3.g;
import pj3.e;

/* loaded from: classes12.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    public static final a f221951a = new a();

    public static void a(a aVar, e eVar, int i16, g gVar, View view, boolean z16, boolean z17, Bundle bundle, int i17, Object obj) {
        boolean z18 = (i17 & 16) != 0 ? false : z16;
        boolean z19 = (i17 & 32) != 0 ? false : z17;
        Bundle bundle2 = (i17 & 64) != 0 ? null : bundle;
        aVar.getClass();
        if (gVar == null || eVar == null) {
            return;
        }
        eVar.g(gVar.f16837d, i16, view, z18, z19, bundle2);
    }
}
