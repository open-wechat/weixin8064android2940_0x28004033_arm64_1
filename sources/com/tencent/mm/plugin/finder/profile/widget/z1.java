package com.tencent.mm.plugin.finder.profile.widget;

import android.content.res.Resources;
import android.view.View;
import android.widget.RelativeLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.ad0;
import java.util.LinkedList;
import pp2.ia;
import wq4.mj;
import wq4.nr0;

/* loaded from: classes2.dex */
public final class z1 {

    /* renamed from: a, reason: collision with root package name */
    public final AppCompatActivity f117959a;

    /* renamed from: b, reason: collision with root package name */
    public final oh5.g f117960b;

    /* renamed from: c, reason: collision with root package name */
    public final oh5.g f117961c;

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f117962d;

    public z1(View header, AppCompatActivity activity) {
        kotlin.jvm.internal.o.g(header, "header");
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f117959a = activity;
        this.f117960b = oh5.h.a(new y1(header));
        this.f117961c = oh5.h.a(new u1(this));
        this.f117962d = oh5.h.a(new v1(this));
    }

    public final void a(String username, b32.s1 s1Var) throws Resources.NotFoundException {
        mj mjVar;
        String string;
        kotlin.jvm.internal.o.g(username, "username");
        com.tencent.mm.plugin.finder.profile.uic.j2 j2Var = (com.tencent.mm.plugin.finder.profile.uic.j2) com.tencent.mm.plugin.finder.profile.uic.n2.f117144s.get(username);
        if (j2Var == null) {
            j2Var = new com.tencent.mm.plugin.finder.profile.uic.j2(0, 0, 0, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, false, false, null, 0, null, null, null, null, null, Integer.MAX_VALUE, null);
        }
        boolean zIsTeenMode = ((ad0) ((ia) bv4.n0.c(ia.class))).isTeenMode();
        nr0 nr0Var = j2Var.f116964g;
        oh5.g gVar = this.f117961c;
        oh5.f0 f0Var = null;
        if (nr0Var != null) {
            LinkedList list = nr0Var.getList(0);
            if (list != null) {
                if (!((list.isEmpty() ^ true) && !zIsTeenMode)) {
                    list = null;
                }
                if (list != null) {
                    String string2 = ((mj) list.get(0)).getString(0);
                    if (!(!(string2 == null || string2.length() == 0))) {
                        list = null;
                    }
                    if (list != null && (mjVar = (mj) list.get(0)) != null) {
                        RelativeLayout relativeLayout = (RelativeLayout) ((oh5.n) gVar).getValue();
                        kotlin.jvm.internal.o.f(relativeLayout, "<get-finderMediaEntrance>(...)");
                        s65.a1.h(relativeLayout, new w1(s1Var, mjVar, this));
                        ((RelativeLayout) ((oh5.n) gVar).getValue()).setVisibility(0);
                        TextView textView = (TextView) ((oh5.n) this.f117962d).getValue();
                        String string3 = mjVar.getString(6);
                        if (string3 == null || string3.length() == 0) {
                            string = this.f117959a.getResources().getString(R.string.ey_, mjVar.getString(1));
                        } else {
                            string = mjVar.getString(6) + ": " + mjVar.getString(1);
                        }
                        textView.setText(string);
                        ((RelativeLayout) ((oh5.n) gVar).getValue()).setOnClickListener(new x1(s1Var, mjVar, this));
                        f0Var = oh5.f0.f319900a;
                    }
                }
            }
        }
        if (f0Var == null) {
            ((RelativeLayout) ((oh5.n) gVar).getValue()).setVisibility(8);
        }
    }
}
