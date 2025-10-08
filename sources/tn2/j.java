package tn2;

import android.content.Context;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.FinderSwitchCommentRoleStruct;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.finder.view.FinderCommentDrawer;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import d05.z;
import fk2.f3;
import iw1.f0;
import kotlin.jvm.internal.o;
import kotlin.jvm.internal.q;

/* loaded from: classes2.dex */
public final class j extends q implements di5.a {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ n f366011d;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public j(n nVar) {
        super(0);
        this.f366011d = nVar;
    }

    @Override // di5.a
    public Object invoke() {
        FinderCommentDrawer finderCommentDrawerK = this.f366011d.k();
        FinderCommentFooter finderCommentFooter = finderCommentDrawerK.footer;
        int scene = finderCommentFooter != null ? finderCommentFooter.getScene() : 0;
        int i16 = finderCommentDrawerK.sceneForReply == 2 ? 1 : 2;
        finderCommentDrawerK.sceneForReply = i16;
        a20.f118939a.t1(i16);
        FinderItem finderItem = finderCommentDrawerK.feedObj;
        if (finderItem != null) {
            Context context = finderCommentDrawerK.getContext();
            o.f(context, "getContext(...)");
            jz jzVar = context instanceof MMFragmentActivity ? (jz) z.f207384a.a((AppCompatActivity) context).a(jz.class) : null;
            int i17 = jzVar != null ? jzVar.f126830m : 0;
            f3 f3Var = (f3) n0.c(f3.class);
            long id6 = finderItem.getId();
            if (f3Var.Ld(id6) != null) {
                FinderSwitchCommentRoleStruct finderSwitchCommentRoleStruct = new FinderSwitchCommentRoleStruct();
                String strYa = ((by1.g) ((f0) n0.c(f0.class))).ya();
                if (strYa == null) {
                    strYa = "";
                }
                finderSwitchCommentRoleStruct.f55043d = finderSwitchCommentRoleStruct.b("sessionid", strYa, true);
                finderSwitchCommentRoleStruct.f55044e = finderSwitchCommentRoleStruct.b("feedid", f3Var.sa(id6), true);
                finderSwitchCommentRoleStruct.f55046g = r3.getLikeCount();
                finderSwitchCommentRoleStruct.f55047h = r3.getCommentCount();
                finderSwitchCommentRoleStruct.f55048i = r3.getFriendLikeCount();
                finderSwitchCommentRoleStruct.f55045f = i17;
                finderSwitchCommentRoleStruct.f55049j = scene;
                finderSwitchCommentRoleStruct.k();
                f3Var.Dg(finderSwitchCommentRoleStruct);
            }
        }
        return oh5.f0.f319900a;
    }
}
