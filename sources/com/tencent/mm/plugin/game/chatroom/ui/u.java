package com.tencent.mm.plugin.game.chatroom.ui;

import android.view.View;
import com.tencent.mm.plugin.game.chatroom.view.GameChatCommentFooter;
import com.tencent.mm.plugin.game.chatroom.view.g2;
import com.tencent.mm.ui.widget.dialog.o3;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class u implements View.OnClickListener {

    /* renamed from: d */
    public final /* synthetic */ fu2.c f130462d;

    /* renamed from: e */
    public final /* synthetic */ v f130463e;

    /* renamed from: f */
    public final /* synthetic */ s f130464f;

    public u(fu2.c cVar, v vVar, s sVar) {
        this.f130462d = cVar;
        this.f130463e = vVar;
        this.f130464f = sVar;
    }

    @Override // android.view.View.OnClickListener
    public final void onClick(View view) {
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/chatroom/ui/MentionUserViewHolder$setData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        com.tencent.mm.game.report.f fVar = com.tencent.mm.game.report.g.f64197a;
        fu2.c cVar = this.f130462d;
        long j16 = cVar.f233649d;
        v vVar = this.f130463e;
        fVar.e(j16, 2L, vVar.f130467f, vVar.f130468g, cVar.f233647b.f233652a);
        s sVar = this.f130464f;
        if (sVar != null) {
            fu2.e eVar = cVar.f233647b;
            String str = eVar.f233652a;
            String str2 = eVar.f233653b;
            GameChatCommentFooter gameChatCommentFooter = ((g2) sVar).f130724a;
            o3 o3Var = gameChatCommentFooter.K;
            if (o3Var != null) {
                o3Var.z();
            }
            gameChatCommentFooter.d(str, str2, false);
        }
        ie0.a.h(this, "com/tencent/mm/plugin/game/chatroom/ui/MentionUserViewHolder$setData$2", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
