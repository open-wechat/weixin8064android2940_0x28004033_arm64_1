package com.tencent.mm.plugin.game.ui;

import android.content.Intent;
import android.view.View;
import com.tencent.mm.R;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes3.dex */
public class k4 implements View.OnClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameLibraryUI f133007d;

    public k4(GameLibraryUI gameLibraryUI) {
        this.f133007d = gameLibraryUI;
    }

    @Override // android.view.View.OnClickListener
    public void onClick(View view) {
        int i16;
        ArrayList arrayList = new ArrayList();
        arrayList.add(view);
        Object[] array = arrayList.toArray();
        arrayList.clear();
        ie0.a.b("com/tencent/mm/plugin/game/ui/GameLibraryUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V", this, array);
        boolean z16 = view.getTag() instanceof String;
        GameLibraryUI gameLibraryUI = this.f133007d;
        if (z16) {
            aw2.f.I(view, gameLibraryUI);
            i16 = 7;
        } else {
            Intent intent = new Intent(gameLibraryUI, (Class<?>) GameCategoryUI.class);
            intent.putExtra("extra_type", 2);
            intent.putExtra("extra_category_name", gameLibraryUI.getString(R.string.fmt));
            intent.putExtra("game_report_from_scene", 1113);
            GameLibraryUI gameLibraryUI2 = this.f133007d;
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(intent);
            Collections.reverse(arrayList2);
            ie0.a.d(gameLibraryUI2, arrayList2.toArray(), "com/tencent/mm/plugin/game/ui/GameLibraryUI$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            gameLibraryUI2.startActivity((Intent) arrayList2.get(0));
            ie0.a.f(gameLibraryUI2, "com/tencent/mm/plugin/game/ui/GameLibraryUI$6", "onClick", "(Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            i16 = 6;
        }
        GameLibraryUI gameLibraryUI3 = this.f133007d;
        com.tencent.mm.game.report.l.c(gameLibraryUI3, 11, 1113, 1, i16, gameLibraryUI3.B, null);
        ie0.a.h(this, "com/tencent/mm/plugin/game/ui/GameLibraryUI$6", "android/view/View$OnClickListener", "onClick", "(Landroid/view/View;)V");
    }
}
