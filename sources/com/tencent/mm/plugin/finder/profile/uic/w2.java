package com.tencent.mm.plugin.finder.profile.uic;

import android.content.Intent;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.plugin.mv.ui.MusicMvRouterUI;
import java.util.ArrayList;
import java.util.Collections;
import java.util.UUID;
import wq4.lh4;
import wq4.vh4;

/* loaded from: classes2.dex */
public final class w2 extends kotlin.jvm.internal.q implements di5.l {

    /* renamed from: d, reason: collision with root package name */
    public final /* synthetic */ h3 f117433d;

    /* renamed from: e, reason: collision with root package name */
    public final /* synthetic */ kotlin.jvm.internal.f0 f117434e;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public w2(h3 h3Var, kotlin.jvm.internal.f0 f0Var) {
        super(1);
        this.f117433d = h3Var;
        this.f117434e = f0Var;
    }

    @Override // di5.l
    public Object invoke(Object obj) {
        lh4 mvTrackData = (lh4) obj;
        kotlin.jvm.internal.o.g(mvTrackData, "mvTrackData");
        Intent intent = new Intent();
        intent.putExtra("key_track_data", mvTrackData.toByteArray());
        intent.putExtra("key_mv_from_scene", 1);
        intent.putExtra("key_mv_enter_maker_ui_from_scene", 2);
        z80.e eVar = (z80.e) bv4.n0.c(z80.e.class);
        h3 h3Var = this.f117433d;
        vh4 vh4Var = (vh4) ((y80.e) eVar).ga(h3Var.getActivity(), "MusicMvRouterUI", 7, vh4.class);
        if (vh4Var != null) {
            String string = UUID.randomUUID().toString();
            kotlin.jvm.internal.o.f(string, "toString(...)");
            vh4Var.f412525e = string;
            vh4Var.f412526f = 86;
        }
        int i16 = this.f117434e.f292775d;
        if (i16 == 2 || i16 == 1) {
            com.tencent.mm.plugin.finder.assist.j0 j0Var = (com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class);
            AppCompatActivity context = h3Var.getActivity();
            j0Var.getClass();
            kotlin.jvm.internal.o.g(context, "context");
            try {
                int i17 = MusicMvRouterUI.f142074h;
                intent.putExtra("KEY_MUSIC_ROUTER", 7);
                intent.setClass(context, MusicMvRouterUI.class);
                ArrayList arrayList = new ArrayList();
                arrayList.add(intent);
                Collections.reverse(arrayList);
                ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvPostUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                context.startActivity((Intent) arrayList.get(0));
                ie0.a.f(context, "com/tencent/mm/plugin/finder/assist/ActivityRouter", "enterMusicMvPostUI", "(Landroid/content/Context;Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
            } catch (ClassNotFoundException e16) {
                com.tencent.mm.sdk.platformtools.m2.e("Finder.ActivityRouter", "enterMusicMvPostUI : " + e16, null);
            }
        } else {
            ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).hg(h3Var.getActivity(), intent);
        }
        return oh5.f0.f319900a;
    }
}
