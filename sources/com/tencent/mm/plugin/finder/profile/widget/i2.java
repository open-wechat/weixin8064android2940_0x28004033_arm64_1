package com.tencent.mm.plugin.finder.profile.widget;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import com.tencent.mm.plugin.finder.viewmodel.component.jz;
import java.util.LinkedList;
import pp2.ia;
import wq4.c92;
import wq4.nr0;

/* loaded from: classes2.dex */
public final class i2 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117723a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f117724b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117725c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f117726d;

    public i2(View header, AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117723a = activity;
        this.f117724b = oh5.h.a(new h2(header));
        this.f117725c = oh5.h.a(new e2(this));
        this.f117726d = oh5.h.a(new f2(this));
    }

    public final void a(String source, String username, b32.s1 s1Var) {
        nr0 nr0Var;
        kotlin.jvm.internal.o.g(source, "source");
        kotlin.jvm.internal.o.g(username, "username");
        oh5.f0 f0Var = null;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderProfileHeaderUIC", "[handleMIniProgramList] source:".concat(source), null);
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) com.tencent.mm.plugin.finder.profile.uic.n2.f117144s.get(username);
        LinkedList list = (j2Var == null || (nr0Var = j2Var.f116964g) == null) ? null : nr0Var.getList(1);
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        oh5.g gVar = this.f117725c;
        ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        LinkedList linkedList = ((list == null || list.isEmpty()) || zIsTeenMode) ? false : true ? list : null;
        if (linkedList != null) {
            boolean zB = kotlin.jvm.internal.o.b("onSceneEnd:[NetSceneFinderUserPage]", source);
            AppCompatActivity activity = this.f117723a;
            if (zB) {
                fk2.f3 f3Var = (fk2.f3) bv4.n0.c(fk2.f3.class);
                String string = ((c92) linkedList.get(0)).getString(0);
                if (string == null) {
                    string = "";
                }
                kotlin.jvm.internal.o.g(activity, "activity");
                f3Var.Oe(5, username, "", string, ((jz) d05.z.f207384a.a(activity).a(jz.class)).J3());
            }
            ((TextView) ((oh5.n) this.f117726d).getValue()).setText(activity.getResources().getString(R.string.ez9, ((c92) linkedList.get(0)).getString(2)));
            ((LinearLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new g2(username, linkedList, this, s1Var));
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
            f0Var = oh5.f0.f319900a;
        }
        if (f0Var == null) {
            ((LinearLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        }
    }
}
