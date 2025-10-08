package com.tencent.mm.plugin.finder.feed.ui.commentimage;

import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.view.FinderCommentFooter;
import com.tencent.mm.plugin.finder.viewmodel.component.az;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.tools.q3;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import dz0.w6;
import java.util.ArrayList;
import java.util.List;
import pp2.f5;
import pp2.k9;
import wq4.k04;

/* loaded from: classes2.dex */
public final class k0 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ FinderCommentFooter f104097d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ FinderCommentImageFlowUI f104098e;

    public k0(FinderCommentFooter finderCommentFooter, FinderCommentImageFlowUI finderCommentImageFlowUI) {
        this.f104097d = finderCommentFooter;
        this.f104098e = finderCommentImageFlowUI;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        g42.d dVarR;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$openCommentInputFooter$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        FinderCommentFooter finderCommentFooter = this.f104097d;
        int commentTextLimit = (finderCommentFooter.getCommentTextLimit() / 2) - q3.g(finderCommentFooter.getEditText().getText().toString());
        FinderCommentImageFlowUI finderCommentImageFlowUI = this.f104098e;
        if (commentTextLimit < 0) {
            int i16 = c4.f198366n;
            b4 b4Var = new b4(finderCommentImageFlowUI);
            b4Var.f198353c = finderCommentImageFlowUI.getString(R.string.kby, Integer.valueOf(finderCommentFooter.getCommentTextLimit() / 2));
            b4Var.c();
            ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$openCommentInputFooter$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
            return;
        }
        int i17 = FinderCommentImageFlowUI.R;
        if (finderCommentImageFlowUI.U6().B3().isCommentClose()) {
            int i18 = c4.f198366n;
            b4 b4Var2 = new b4(finderCommentImageFlowUI);
            b4Var2.b(R.raw.icons_filled_info);
            b4Var2.f198353c = finderCommentImageFlowUI.getString(R.string.nfa);
            b4Var2.c();
        }
        b1 b1VarU6 = finderCommentImageFlowUI.U6();
        int scene = finderCommentFooter.getScene();
        List<k04> mentionContactList = finderCommentFooter.getMentionListWhenReply();
        b1VarU6.getClass();
        kotlin.jvm.internal.o.g(mentionContactList, "mentionContactList");
        String strU = j42.i0.u(b1VarU6.B3().getFeedObject(), scene);
        ((w6) ((f5) bv4.n0.c(f5.class))).getClass();
        az.f125793a.c(finderCommentImageFlowUI, strU, 1, new z0(b1VarU6, finderCommentImageFlowUI, finderCommentFooter, scene, mentionContactList, null));
        io2.d dVar = finderCommentFooter.f123180w1;
        dVar.f271713b.clear();
        dVar.f271712a.clear();
        jz jzVar = (jz) d05.z.f207384a.a(finderCommentImageFlowUI).a(jz.class);
        if (jzVar != null && (dVarR = k9.R(jzVar, 0, 1, null)) != null) {
            dVarR.a(new g42.a(24, finderCommentImageFlowUI.U6().B3().getId()));
        }
        finderCommentImageFlowUI.T6();
        ie0.a.h(this, "com/tencent/mm/plugin/finder/feed/ui/commentimage/FinderCommentImageFlowUI$openCommentInputFooter$replayListener$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
