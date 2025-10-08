package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.base.preference.SelectPreference;

/* loaded from: classes9.dex */
public final class lm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d */
    public final /* synthetic */ OccupyFinderUI28 f104518d;

    public lm(OccupyFinderUI28 occupyFinderUI28) {
        this.f104518d = occupyFinderUI28;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        int i16;
        kotlin.jvm.internal.o.g(it, "it");
        int i17 = OccupyFinderUI28.f103863i;
        OccupyFinderUI28 occupyFinderUI28 = this.f104518d;
        occupyFinderUI28.getClass();
        Intent intent = new Intent();
        SelectPreference selectPreference = occupyFinderUI28.f103865f;
        if (selectPreference == null) {
            kotlin.jvm.internal.o.o("selectEveryBody");
            throw null;
        }
        if (selectPreference.N) {
            i16 = 2;
        } else {
            SelectPreference selectPreference2 = occupyFinderUI28.f103866g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            if (!selectPreference2.N) {
                SelectPreference selectPreference3 = occupyFinderUI28.f103867h;
                if (selectPreference3 == null) {
                    kotlin.jvm.internal.o.o("selectNobody");
                    throw null;
                }
                if (selectPreference3.N) {
                    i16 = 1;
                }
                return true;
            }
            i16 = 3;
        }
        vc5.g.c(occupyFinderUI28.f103864e, "output = " + i16);
        intent.putExtra("key_output_interact", i16);
        intent.putExtra("key_interact_scene", 1);
        occupyFinderUI28.setResult(-1, intent);
        occupyFinderUI28.finish();
        return true;
    }
}
