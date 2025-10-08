package d10;

import android.content.Context;
import bv4.n0;
import bv4.w;
import e10.m;
import e10.n;
import e10.o;
import e10.p;
import xr2.l0;

@cv4.b
/* loaded from: classes7.dex */
public final class i extends w implements o {
    public void aa(Context context, int i16, boolean z16, n callback) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(callback, "callback");
        cs2.b.f205719a.a(context, i16, z16, callback);
    }

    public p da(String forcePushId, String avatarUrl, String nickname, String wording, String feedId, String liveId, String nonceId, String str, String str2, String str3, String str4, String str5, String str6, int i16, String str7) {
        kotlin.jvm.internal.o.g(forcePushId, "forcePushId");
        kotlin.jvm.internal.o.g(avatarUrl, "avatarUrl");
        kotlin.jvm.internal.o.g(nickname, "nickname");
        kotlin.jvm.internal.o.g(wording, "wording");
        kotlin.jvm.internal.o.g(feedId, "feedId");
        kotlin.jvm.internal.o.g(liveId, "liveId");
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        return new yr2.o(forcePushId, avatarUrl, nickname, wording, feedId, liveId, nonceId, str, str2, str3, str4, str5, str6, i16, str7);
    }

    public void fa(m item) {
        kotlin.jvm.internal.o.g(item, "item");
        l0 l0Var = (l0) n0.c(l0.class);
        l0Var.getClass();
        yr2.n.f438968c.a().a((yr2.h) item);
        if (l0Var.sa()) {
            l0Var.Na(false);
        } else {
            l0Var.Pa();
        }
    }
}
