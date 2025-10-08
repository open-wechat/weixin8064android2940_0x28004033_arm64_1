package com.tencent.mm.ipcinvoker.wx_extension.service;

import android.os.Parcelable;
import com.tencent.mm.ipcinvoker.d0;
import com.tencent.mm.ipcinvoker.r;
import com.tencent.mm.sdk.platformtools.a3;

/* loaded from: classes6.dex */
public class ToolsProcessIPCService extends MMBaseIPCService {

    /* renamed from: e */
    public static final String f64462e = a3.f181961b + ":tools";

    public static boolean a(Parcelable parcelable, Class cls, r rVar) {
        if (a3.r(a3.f181961b + ":tools")) {
            return d0.e(f64462e, parcelable, cls, rVar, null);
        }
        return false;
    }
}
