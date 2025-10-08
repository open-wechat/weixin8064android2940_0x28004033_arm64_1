package com.tencent.mm.plugin.game.ui;

import android.content.Context;
import android.view.ViewGroup;
import android.widget.TextView;
import java.util.ArrayList;

/* loaded from: classes6.dex */
public class m2 implements com.tencent.mm.sdk.platformtools.d4 {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ GameDetailAutoScrollView f133030d;

    public m2(GameDetailAutoScrollView gameDetailAutoScrollView) {
        this.f133030d = gameDetailAutoScrollView;
    }

    @Override // com.tencent.mm.sdk.platformtools.d4
    public boolean onTimerExpired() {
        GameDetailAutoScrollView gameDetailAutoScrollView = this.f133030d;
        int i16 = gameDetailAutoScrollView.f132300e;
        ArrayList arrayList = gameDetailAutoScrollView.f132299d;
        if (i16 < (arrayList.size() / 2) - 1) {
            gameDetailAutoScrollView.f132300e++;
        } else {
            gameDetailAutoScrollView.f132300e = 0;
        }
        String str = (String) arrayList.get(gameDetailAutoScrollView.f132300e * 2);
        String str2 = (String) arrayList.get((gameDetailAutoScrollView.f132300e * 2) + 1);
        x90.x xVar = (x90.x) bv4.n0.c(x90.x.class);
        Context context = gameDetailAutoScrollView.getContext();
        float textSize = gameDetailAutoScrollView.f132305m.getTextSize();
        ((w90.e) xVar).getClass();
        gameDetailAutoScrollView.f132305m.setText(com.tencent.mm.pluginsdk.ui.span.a0.j(context, str, textSize));
        gameDetailAutoScrollView.f132306n.setText(str2);
        gameDetailAutoScrollView.f132301f.startAnimation(gameDetailAutoScrollView.f132308p);
        gameDetailAutoScrollView.f132301f.setVisibility(8);
        gameDetailAutoScrollView.f132304i.startAnimation(gameDetailAutoScrollView.f132307o);
        gameDetailAutoScrollView.f132304i.setVisibility(0);
        ViewGroup viewGroup = gameDetailAutoScrollView.f132301f;
        gameDetailAutoScrollView.f132301f = gameDetailAutoScrollView.f132304i;
        gameDetailAutoScrollView.f132304i = viewGroup;
        TextView textView = gameDetailAutoScrollView.f132302g;
        gameDetailAutoScrollView.f132302g = gameDetailAutoScrollView.f132305m;
        gameDetailAutoScrollView.f132305m = textView;
        TextView textView2 = gameDetailAutoScrollView.f132303h;
        gameDetailAutoScrollView.f132303h = gameDetailAutoScrollView.f132306n;
        gameDetailAutoScrollView.f132306n = textView2;
        return true;
    }
}
