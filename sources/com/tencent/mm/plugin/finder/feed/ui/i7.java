package com.tencent.mm.plugin.finder.feed.ui;

import android.content.res.Resources;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.protocal.protobuf.FinderContact;
import java.util.Iterator;
import org.json.JSONException;
import wq4.th1;
import wq4.w02;

/* loaded from: classes3.dex */
public final class i7 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d */
    public final /* synthetic */ FinderLiveAnchorCommentManagerUI f104393d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public i7(FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI) {
        super(1);
        this.f104393d = finderLiveAnchorCommentManagerUI;
    }

    @Override // di5.l
    public Object invoke(Object obj) throws JSONException, Resources.NotFoundException {
        Object next;
        String str = (String) obj;
        FinderLiveAnchorCommentManagerUI finderLiveAnchorCommentManagerUI = this.f104393d;
        Iterator it = finderLiveAnchorCommentManagerUI.f103519u.iterator();
        while (true) {
            if (!it.hasNext()) {
                next = null;
                break;
            }
            next = it.next();
            if (kotlin.jvm.internal.o.b(((w02) next).getString(0), str)) {
                break;
            }
        }
        w02 w02Var = (w02) next;
        th1 th1Var = w02Var != null ? (th1) w02Var.getCustom(2) : null;
        if (th1Var != null) {
            FinderContact finderContact = (FinderContact) th1Var.getCustom(0);
            if (finderContact != null) {
                finderContact.setUsername(str);
            }
            com.tencent.mm.plugin.finder.live.widget.zm zmVar = finderLiveAnchorCommentManagerUI.B;
            if (zmVar != null) {
                String strT = ah0.v.t(finderLiveAnchorCommentManagerUI.C);
                AppCompatActivity context = finderLiveAnchorCommentManagerUI.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                zmVar.g0(th1Var, (32 & 2) != 0 ? "" : strT, 4, (32 & 8) != 0 ? null : ((jz) ((pp2.k9) d05.z.f207384a.a(context).c(pp2.k9.class))).J3(), false, (32 & 32) != 0 ? "" : null);
            }
        }
        return oh5.f0.f319900a;
    }
}
