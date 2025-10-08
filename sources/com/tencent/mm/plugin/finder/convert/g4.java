package com.tencent.mm.plugin.finder.convert;

import android.content.Context;
import android.content.Intent;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.viewmodel.component.fz;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.protocal.protobuf.FinderObject;
import org.json.JSONException;
import wq4.wz0;

/* loaded from: classes2.dex */
public final class g4 implements a65.a {

    /* renamed from: a */
    public final /* synthetic */ c75.s0 f97830a;

    /* renamed from: b */
    public final /* synthetic */ long f97831b;

    public g4(c75.s0 s0Var, long j16) {
        this.f97830a = s0Var;
        this.f97831b = j16;
    }

    @Override // a65.a
    public Object call(Object obj) throws JSONException {
        com.tencent.mm.modelbase.f fVar = (com.tencent.mm.modelbase.f) obj;
        c75.s0 s0Var = this.f97830a;
        if (fVar == null) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedMsgNotifyConvert", "get feed detail result is null", null);
            return tw4.e1.i(s0Var.f20431e, R.string.cwu, 0);
        }
        int i16 = fVar.f66520a;
        oh5.f0 f0Var = oh5.f0.f319900a;
        if ((i16 == 0 && fVar.f66521b == 0) || j42.o.b(i16, fVar.f66521b)) {
            FinderObject finderObject = (FinderObject) ((wz0) fVar.f66523d).getCustom(2);
            if (finderObject == null) {
                return null;
            }
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedMsgNotifyConvert", "get feed detail success", null);
            b32.g gVar = b32.h.f11556a;
            if (!gVar.g(finderObject.getUsername())) {
                FinderContact finderContact = new FinderContact();
                FinderContact contact = finderObject.getContact();
                finderContact.setUsername(contact != null ? contact.getUsername() : null);
                FinderContact contact2 = finderObject.getContact();
                finderContact.setNickname(contact2 != null ? contact2.getNickname() : null);
                FinderContact contact3 = finderObject.getContact();
                finderContact.setHeadUrl(contact3 != null ? contact3.getHeadUrl() : null);
                b32.g.m(gVar, finderContact, false, 2, null);
            }
            cl2.k.f24702a.n(FinderItem.Companion.a(finderObject, 32), cl2.j.f24700l);
            Intent intent = new Intent();
            intent.putExtra("feed_object_id", this.f97831b);
            fz fzVar = jz.f126821y1;
            Context context = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            fz.e(fzVar, context, intent, 0L, null, 0, 0, false, 0, 252, null);
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            Context context2 = s0Var.f20431e;
            kotlin.jvm.internal.o.f(context2, "getContext(...)");
            j0Var.Jd(context2, intent);
        } else {
            int i17 = fVar.f66521b;
            if (i17 == -4011) {
                return tw4.e1.i(s0Var.f20431e, R.string.cv_, 0);
            }
            if (i17 == -4033) {
                return tw4.e1.i(s0Var.f20431e, R.string.cwu, 0);
            }
        }
        return f0Var;
    }
}
