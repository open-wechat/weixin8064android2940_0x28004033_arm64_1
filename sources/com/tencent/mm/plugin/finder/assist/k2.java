package com.tencent.mm.plugin.finder.assist;

import android.content.Context;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.handoff.model.HandOff;
import com.tencent.mm.plugin.handoff.model.HandOffFinderFeed;
import com.tencent.mm.protocal.protobuf.FinderContact;

/* loaded from: classes7.dex */
public final class k2 {

    /* renamed from: a, reason: collision with root package name */
    public static final k2 f96832a = new k2();

    public final void a(FinderItem item) {
        String nickname;
        String headUrl;
        kotlin.jvm.internal.o.g(item, "item");
        mx2.i iVar = (mx2.i) bv4.n0.c(mx2.i.class);
        bv4.m mVarC = bv4.n0.c(v20.e.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        FinderContact contact = item.getFeedObject().getContact();
        String str = (contact == null || (headUrl = contact.getHeadUrl()) == null) ? "" : headUrl;
        FinderContact contact2 = item.getFeedObject().getContact();
        String str2 = (contact2 == null || (nickname = contact2.getNickname()) == null) ? "" : nickname;
        String strT = ah0.v.t(item.getId());
        String nonceId = item.getObjectNonceId();
        String key = HandOff.Companion.a(7, 1);
        kotlin.jvm.internal.o.g(nonceId, "nonceId");
        kotlin.jvm.internal.o.g(key, "key");
        iVar.F5(new HandOffFinderFeed(str, str2, strT, nonceId, 1, "", "", key));
    }

    public final void b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        tw4.u7.i(context, is4.a.r(context, R.string.mry), R.raw.icons_outlined_colorful_handoff_success);
    }
}
