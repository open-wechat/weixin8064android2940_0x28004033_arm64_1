package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.view.MenuItem;
import com.tencent.mm.ui.base.preference.SelectPreference;

/* loaded from: classes9.dex */
public final class nm implements MenuItem.OnMenuItemClickListener {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ OccupyFinderUI29 f104574d;

    public nm(OccupyFinderUI29 occupyFinderUI29) {
        this.f104574d = occupyFinderUI29;
    }

    @Override // android.view.MenuItem.OnMenuItemClickListener
    public final boolean onMenuItemClick(MenuItem it) {
        int i16;
        kotlin.jvm.internal.o.g(it, "it");
        int i17 = OccupyFinderUI29.f103868i;
        OccupyFinderUI29 occupyFinderUI29 = this.f104574d;
        occupyFinderUI29.getClass();
        Intent intent = new Intent();
        SelectPreference selectPreference = occupyFinderUI29.f103870f;
        if (selectPreference == null) {
            kotlin.jvm.internal.o.o("selectEveryBody");
            throw null;
        }
        if (selectPreference.N) {
            i16 = 2;
        } else {
            SelectPreference selectPreference2 = occupyFinderUI29.f103871g;
            if (selectPreference2 == null) {
                kotlin.jvm.internal.o.o("selectNeedFollow");
                throw null;
            }
            if (!selectPreference2.N) {
                SelectPreference selectPreference3 = occupyFinderUI29.f103872h;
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
        vc5.g.c(occupyFinderUI29.f103869e, "output = " + i16);
        intent.putExtra("key_output_interact", i16);
        intent.putExtra("key_interact_scene", 2);
        occupyFinderUI29.setResult(-1, intent);
        occupyFinderUI29.finish();
        return true;
    }
}
