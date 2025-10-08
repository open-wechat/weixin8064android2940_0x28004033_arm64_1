package gq;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import android.widget.ImageView;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.h3;
import com.tencent.mm.R;
import com.tencent.mm.feature.emoji.api.p6;
import com.tencent.mm.feature.emoji.t3;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter;
import com.tencent.mm.plugin.sns.ui.SnsCommentFooter$$e;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.storage.y2;
import java.util.ArrayList;
import java.util.Collections;
import rg0.j1;

/* loaded from: classes10.dex */
public final class c1 extends h3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final ImageView f255181d;

    /* renamed from: e, reason: collision with root package name */
    public final ImageView f255182e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ e1 f255183f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public c1(e1 e1Var, View view) {
        super(view);
        kotlin.jvm.internal.o.g(view, "view");
        this.f255183f = e1Var;
        View viewFindViewById = view.findViewById(R.id.n0v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f255181d = (ImageView) viewFindViewById;
        View viewFindViewById2 = view.findViewById(R.id.n0u);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f255182e = (ImageView) viewFindViewById2;
        view.setOnClickListener(this);
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View v16) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(v16);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/emoji/panel/adapter/SmileyTabAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        kotlin.jvm.internal.o.g(v16, "v");
        b1 b1Var = this.f255183f.f255193f;
        if (b1Var != null) {
            int adapterPosition = getAdapterPosition();
            com.tencent.mm.view.manager.d dVar = ((com.tencent.mm.view.manager.f) b1Var).f200308a;
            dq.y0 y0VarV = dVar.f200290p.v(adapterPosition);
            if (y0VarV == null) {
                m2.s("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "tab is null. ignore click action.", null);
            } else {
                dq.r rVar = y0VarV.f215414a;
                int i16 = rVar.f215390a;
                if (i16 == 2) {
                    oq4.l.j(v16.getContext(), "emoji", ".ui.EmojiMineUI", new Intent(), null);
                } else {
                    if (i16 == 3) {
                        if ((x8.O(qy1.d.g().j("clicfg_emoji_search_switch", "1", false, true), 1) > 0) && a3.q()) {
                            dVar.j(v16.getContext(), dVar.G, null);
                        } else {
                            Context context = v16.getContext();
                            vj.z zVar = new vj.z();
                            zVar.f383101h = 17;
                            zVar.f383170a = 13;
                            if (!x8.K0(dVar.f200294t)) {
                                String str = dVar.f200294t;
                                kotlin.jvm.internal.o.g(str, "<set-?>");
                                zVar.f383102i = str;
                            }
                            p6 p6Var = (p6) bv4.n0.c(p6.class);
                            if (p6Var == null) {
                                m2.e("MicroMsg.emoji.SmileyPanel.SmileyPanelManager", "unable to get emoticon liteapp feature service", null);
                            } else {
                                ((t3) p6Var).aa(context, zVar);
                            }
                            com.tencent.mm.plugin.report.service.g0 g0Var = com.tencent.mm.plugin.report.service.g0.INSTANCE;
                            g0Var.c(11594, 2);
                            g0Var.c(12065, 8);
                        }
                    } else {
                        int i17 = y0VarV.f215415b;
                        String strC = rVar.c();
                        iq.h hVar = dVar.Q;
                        hVar.getClass();
                        com.tencent.mm.plugin.report.service.g0.INSTANCE.c(18231, Long.valueOf(hVar.f271887a), Integer.valueOf(hVar.f271888b), Integer.valueOf(hVar.f271889c), Long.valueOf(System.currentTimeMillis()), Integer.valueOf(i17 + 1), strC);
                        hVar.f271889c++;
                        dVar.i(i17, true);
                        RecyclerView recyclerView = dVar.f200280f;
                        ArrayList arrayList2 = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList2.add(Integer.valueOf(i17));
                        Collections.reverse(arrayList2);
                        ie0.a.d(recyclerView, arrayList2.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager$10", "onItemClick", "(ILandroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
                        recyclerView.Z0(((Integer) arrayList2.get(0)).intValue());
                        ie0.a.f(recyclerView, "com/tencent/mm/view/manager/SmileyPanelManager$10", "onItemClick", "(ILandroid/view/View;)V", "Undefined", "scrollToPosition", "(I)V");
                        hq.i iVar = dVar.f200283i;
                        if (iVar.f264328m != i17) {
                            m2.j("MicroMsg.CenterPagerSnapHelper", "updateSnapPosition from " + iVar.f264328m + " to " + i17, null);
                            iVar.f264328m = i17;
                        }
                        com.tencent.mm.pluginsdk.ui.j0 j0Var = dVar.K;
                        if (j0Var != null) {
                            String str2 = dVar.f200277c;
                            String str3 = SnsCommentFooter.A1;
                            SnsCommentFooter snsCommentFooter = ((SnsCommentFooter$$e) j0Var).f157376a;
                            snsCommentFooter.getClass();
                            SnsMethodCalculate.markStartTimeMs("lambda$setSmileyInitTab$9", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                            m2.j("MicroMsg.SnsCommentFooter", "smiley tab change productId: %s", str2);
                            snsCommentFooter.f157351q1 = str2;
                            SnsMethodCalculate.markEndTimeMs("lambda$setSmileyInitTab$9", "com.tencent.mm.plugin.sns.ui.SnsCommentFooter");
                        }
                        if (rVar.c().equals("capture") && dVar.f200291q.f215343g) {
                            if (((vg0.c) j1.p().a()).a()) {
                                j1.u().d().x(y2.USERINFO_EMOJI_CAPTURE_TAB_RED_DOT_BOOLEAN, Boolean.TRUE);
                            }
                            View viewFindViewById = v16.findViewById(R.id.n0u);
                            if (viewFindViewById != null) {
                                ArrayList arrayList3 = new ArrayList();
                                arrayList3.add(8);
                                Collections.reverse(arrayList3);
                                ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/mm/view/manager/SmileyPanelManager$10", "onItemClick", "(ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                                viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
                                ie0.a.f(viewFindViewById, "com/tencent/mm/view/manager/SmileyPanelManager$10", "onItemClick", "(ILandroid/view/View;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                            }
                        }
                    }
                }
            }
        }
        ie0.a.h(this, "com/tencent/mm/emoji/panel/adapter/SmileyTabAdapter$ViewHolder", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
