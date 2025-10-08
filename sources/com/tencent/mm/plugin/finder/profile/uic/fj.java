package com.tencent.mm.plugin.finder.profile.uic;

import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderProfileUI;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import com.tencent.mm.ui.MMFragmentActivity;
import java.util.Map;
import wq4.al2;

/* loaded from: classes.dex */
public final class fj implements tq1.a {

    /* renamed from: a */
    public final /* synthetic */ FinderProfileTingAudioWithCollectionUIC f116777a;

    public fj(FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC) {
        this.f116777a = finderProfileTingAudioWithCollectionUIC;
    }

    @Override // tq1.a
    public final Map b(String str) {
        String string;
        String string2;
        FinderProfileTingAudioWithCollectionUIC finderProfileTingAudioWithCollectionUIC = this.f116777a;
        AppCompatActivity context = finderProfileTingAudioWithCollectionUIC.getActivity();
        kotlin.jvm.internal.o.g(context, "context");
        jz jzVar = context instanceof MMFragmentActivity ? (jz) d05.z.f207384a.a(context).a(jz.class) : null;
        al2 al2VarJ3 = jzVar != null ? jzVar.J3() : null;
        oh5.l[] lVarArr = new oh5.l[6];
        String str2 = "";
        if (al2VarJ3 == null || (string = al2VarJ3.getString(2)) == null) {
            string = "";
        }
        oh5.l lVar = new oh5.l("finder_tab_context_id", string);
        int integer = 0;
        lVarArr[0] = lVar;
        if (al2VarJ3 != null && (string2 = al2VarJ3.getString(1)) != null) {
            str2 = string2;
        }
        lVarArr[1] = new oh5.l("finder_context_id", str2);
        AppCompatActivity activity = finderProfileTingAudioWithCollectionUIC.getActivity();
        FinderProfileUI finderProfileUI = activity instanceof FinderProfileUI ? (FinderProfileUI) activity : null;
        if (finderProfileUI != null) {
            integer = finderProfileUI.getA();
        } else if (al2VarJ3 != null) {
            integer = al2VarJ3.getInteger(5);
        }
        lVarArr[2] = new oh5.l("comment_scene", Integer.valueOf(integer));
        lVarArr[3] = new oh5.l("profile_tab_name", finderProfileTingAudioWithCollectionUIC.getContext().getResources().getString(R.string.f0d));
        lVarArr[4] = new oh5.l("profile_tab_type", 3);
        lVarArr[5] = new oh5.l("profile_whole_tab", 1);
        return ph5.c1.j(lVarArr);
    }
}
