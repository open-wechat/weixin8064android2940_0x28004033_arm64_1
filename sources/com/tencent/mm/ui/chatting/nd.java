package com.tencent.mm.ui.chatting;

import android.content.Context;
import android.content.SharedPreferences;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.opensdk.channel.MMessageActV2;
import com.tencent.mm.opensdk.modelmsg.GetMessageFromWX;
import com.tencent.mm.ui.MMFragment;
import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;

/* loaded from: classes7.dex */
public final class nd implements d9 {

    /* renamed from: d */
    public static final ht4.t0 f189801d = new ld();

    /* renamed from: a */
    public final MMFragment f189802a;

    /* renamed from: b */
    public final nx4.c f189803b;

    /* renamed from: c */
    public final Set f189804c = new HashSet();

    public nd(nx4.c cVar) {
        this.f189802a = cVar.f315264l;
        this.f189803b = cVar;
    }

    public static void d(Context context, Set set) {
        String string;
        if (set == null || set.size() <= 0) {
            string = null;
        } else {
            StringBuilder sb6 = new StringBuilder();
            Iterator it = set.iterator();
            while (it.hasNext()) {
                sb6.append((String) it.next());
                sb6.append(";");
            }
            string = sb6.toString();
        }
        SharedPreferences.Editor editorEdit = context.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.f181961b + "_tmp_preferences", 0).edit();
        editorEdit.putString("transactions_array_key", string);
        editorEdit.apply();
    }

    /* JADX WARN: Removed duplicated region for block: B:153:0x029c  */
    @Override // com.tencent.mm.ui.chatting.d9
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void a(android.os.Bundle r33) throws android.content.res.Resources.NotFoundException {
        /*
            Method dump skipped, instructions count: 702
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.ui.chatting.nd.a(android.os.Bundle):void");
    }

    public final String b(com.tencent.mm.pluginsdk.model.app.m mVar) {
        MMFragment mMFragment = this.f189802a;
        return mMFragment.getString(R.string.bb4, ((cs.c) ((ds.i0) bv4.n0.c(ds.i0.class))).ya(mMFragment.getContext(), mVar));
    }

    public boolean c(String str, String str2) {
        GetMessageFromWX.Req req = new GetMessageFromWX.Req();
        req.username = this.f189803b.v();
        StringBuilder sb6 = new StringBuilder("");
        boolean z16 = com.tencent.mm.sdk.platformtools.x8.f182599a;
        sb6.append(System.currentTimeMillis());
        req.transaction = rj.k.g(sb6.toString().getBytes());
        req.openId = str2;
        MMFragment mMFragment = this.f189802a;
        req.lang = com.tencent.mm.sdk.platformtools.k2.n(mMFragment.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0), mMFragment.getContext());
        req.country = (String) nt0.n8.b().q().l(274436, null);
        Bundle bundle = new Bundle();
        req.toBundle(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.g(bundle);
        com.tencent.mm.pluginsdk.model.app.k1.h(bundle);
        MMessageActV2.Args args = new MMessageActV2.Args();
        args.targetPkgName = str;
        args.bundle = bundle;
        args.flags = 268435456;
        boolean zSend = MMessageActV2.send(mMFragment.getContext(), args);
        Set set = this.f189804c;
        ((HashSet) set).add(req.transaction);
        d(mMFragment.getContext(), set);
        return zSend;
    }
}
