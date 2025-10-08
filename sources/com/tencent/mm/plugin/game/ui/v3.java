package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.content.Intent;
import android.view.View;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class v3 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ int f133345d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ GameIndexSearchView f133346e;

    public v3(GameIndexSearchView gameIndexSearchView, int i16) {
        this.f133346e = gameIndexSearchView;
        this.f133345d = i16;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int iV;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameIndexSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        Object tag = view.getTag();
        GameIndexSearchView gameIndexSearchView = this.f133346e;
        if (tag == null || !(view.getTag() instanceof String)) {
            Intent intent = new Intent(gameIndexSearchView.f132436d, (Class<?>) GameSearchUI.class);
            intent.putExtra("game_report_from_scene", 1001);
            Context context = gameIndexSearchView.f132436d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(context, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameIndexSearchView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            context.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(context, "com/tencent/mm/plugin/game/ui/GameIndexSearchView$1", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            iV = 6;
        } else {
            iV = aw2.f.v(gameIndexSearchView.f132436d, (String) view.getTag(), "game_center_msgcenter", null);
        }
        com.tencent.mm.game.report.l.d(gameIndexSearchView.f132436d, 14, 1401, 1, iV, 0, null, this.f133345d, 0, null, null, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameIndexSearchView$1", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
