package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.model.BaseFinderFeed;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.LinkedList;
import wq4.q04;

/* loaded from: classes2.dex */
public final class fp {

    /* renamed from: a, reason: collision with root package name */
    public static final fp f126389a = new fp();

    public final void a(Context context, BaseFinderFeed baseFinderFeed, FinderMediaLayout mediaLayout) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(baseFinderFeed, "baseFinderFeed");
        kotlin.jvm.internal.o.g(mediaLayout, "mediaLayout");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar == null) {
            return;
        }
        fk2.o0 o0VarN3 = jzVar.N3(-1);
        fk2.q3 q3Var = (fk2.q3) jzVar.M3(-1);
        if (q3Var == null) {
            return;
        }
        if (o0VarN3 instanceof fk2.a4) {
            h42.v vVar = new h42.v(6);
            vVar.f258966e = 0;
            vVar.f258967f = 0;
            vVar.f258968g = 0;
            vVar.f258969h = 0;
            vVar.f258970i = 1;
            vVar.f258971j = 6;
            vVar.f258972k = baseFinderFeed.getItemId();
            vVar.f258973l = 0;
            q04 q04Var = (q04) ph5.n0.Y(baseFinderFeed.getFeedObject().getMediaList(), mediaLayout.c().getFocusPosition());
            String string = q04Var != null ? q04Var.getString(9) : null;
            if (string == null) {
                string = "";
            }
            vVar.f258974m = string;
            vVar.f258975n = FeedData.Companion.a(baseFinderFeed);
            vVar.f258979o = q3Var.f230568s;
            vVar.f258980p = q3Var.f258940d;
            vVar.f258981q = q3Var.f258941e;
            h42.q qVar = new h42.q(baseFinderFeed, 0, null, 4, null);
            LinkedList linkedList = new LinkedList();
            linkedList.add(qVar);
            vVar.f258982r = linkedList;
            LinkedList linkedList2 = new LinkedList();
            linkedList2.add(qVar);
            vVar.f258983s = linkedList2;
            q3Var.f230568s = vVar.f258972k;
            q3Var.f258940d = vVar.f258967f;
            q3Var.f258941e = vVar.f258969h;
            ((fk2.a4) o0VarN3).n0(vVar);
        }
        bv4.m mVarC = bv4.n0.c(fk2.f3.class);
        kotlin.jvm.internal.o.f(mVarC, "getService(...)");
        ((fk2.f3) mVarC).se(baseFinderFeed.getFeedObject().getFeedObject(), ((MMFinderUI) context).getA(), null);
        jz jzVar2 = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
        if (jzVar2 != null) {
            long id6 = baseFinderFeed.getFeedObject().getFeedObject().getId();
            FinderContact contact = baseFinderFeed.getFeedObject().getFeedObject().getContact();
            jzVar2.f4(id6, contact != null ? contact.getUsername() : null);
        }
    }
}
