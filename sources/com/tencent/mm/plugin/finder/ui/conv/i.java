package com.tencent.mm.plugin.finder.ui.conv;

import android.app.Activity;
import android.content.Intent;
import android.view.MenuItem;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.messenger.foundation.u1;
import com.tencent.mm.sdk.platformtools.i9;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.storage.d3;
import com.tencent.mm.storage.i8;
import com.tencent.mm.ui.chatting.t3;
import d90.v0;
import java.util.ArrayList;
import java.util.Locale;
import kotlin.jvm.internal.o;
import r53.i3;
import rg0.j1;
import rn0.q;
import sn0.f0;
import sn0.g0;
import tw4.e1;
import tw4.t4;
import wk5.i0;

/* loaded from: classes7.dex */
public final class i implements t4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ BaseFinderFeed f121342d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ k f121343e;

    public i(BaseFinderFeed baseFinderFeed, k kVar) {
        this.f121342d = baseFinderFeed;
        this.f121343e = kVar;
    }

    @Override // tw4.t4
    public final void onMMMenuItemSelected(MenuItem menuItem, int i16) {
        int i17;
        f0 f0Var = g0.U0;
        BaseFinderFeed baseFinderFeed = this.f121342d;
        i8 i8VarN = f0Var.n(baseFinderFeed.getFeedObject().getMsgTalker(), baseFinderFeed.getFeedObject().getMsgId());
        if (i8VarN != null) {
            BaseFinderFeed baseFinderFeed2 = this.f121342d;
            int itemId = menuItem.getItemId();
            k kVar = this.f121343e;
            kVar.getClass();
            m2.j("Finder.ConvSearchFeedViewCallback", "[handleSelectedItem] index:%s", Integer.valueOf(itemId));
            Activity context = kVar.f121345a;
            String str = kVar.f121349e;
            if (itemId == 1) {
                q qVarU = q.u(i8VarN.j());
                if (qVarU == null || (!(51 == (i17 = qVarU.f347435i) || 129 == i17) || i9.SessionChannels.k(context, null))) {
                    com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(219L, 19L, 1L, true);
                    Locale locale = Locale.getDefault();
                    o.f(locale, "getDefault(...)");
                    String lowerCase = str.toLowerCase(locale);
                    o.f(lowerCase, "toLowerCase(...)");
                    boolean zL = i0.l(lowerCase, "@chatroom", false);
                    ArrayList arrayList = new ArrayList(1);
                    arrayList.add(i8VarN);
                    v0 v0Var = (v0) n0.c(v0.class);
                    e eVar = new e();
                    a15.e eVar2 = (a15.e) v0Var;
                    eVar2.getClass();
                    o.g(context, "context");
                    t3.d(context, arrayList, zL, str, new a15.d(eVar, eVar2));
                    return;
                }
                return;
            }
            if (itemId == 2) {
                sf2.v0.b(sf2.v0.f355628a, baseFinderFeed2, context, null, null, 12, null);
                return;
            }
            if (itemId != 3) {
                return;
            }
            long msgId = i8VarN.getMsgId();
            m2.j("Finder.ConvSearchFeedViewCallback", "[gotoChattingUIWithPosition] msgLocalId:%s", Long.valueOf(msgId));
            if (!d3.E4(str)) {
                d3 d3VarN = ((u1) ((i3) j1.s(i3.class))).fa().n(str, true);
                if (d3VarN == null || !d3VarN.u2()) {
                    if (d3VarN == null) {
                        m2.s("Finder.ConvSearchFeedViewCallback", "[gotoChattingUIWithPosition] contact is null! username:%s", str);
                    } else {
                        m2.s("Finder.ConvSearchFeedViewCallback", "[gotoChattingUIWithPosition] isContact not ! username:%s", str);
                    }
                    e1.s(context, context.getString(R.string.f2o), context.getString(R.string.f2p), null);
                    return;
                }
            } else if (((zn1.a) ((ao1.f) j1.s(ao1.f.class))).a().G0(str) == null) {
                m2.s("Finder.ConvSearchFeedViewCallback", "[gotoChattingUIWithPosition] member is null! username:%s", str);
                e1.s(context, context.getString(R.string.f2o), context.getString(R.string.f2p), null);
                return;
            }
            Intent intentPutExtra = new Intent().putExtra("Chat_User", str).putExtra("finish_direct", true).putExtra("from_global_search", true).putExtra("msg_local_id", msgId);
            o.f(intentPutExtra, "putExtra(...)");
            oq4.l.u(context, ".ui.chatting.ChattingUI", intentPutExtra, null);
        }
    }
}
