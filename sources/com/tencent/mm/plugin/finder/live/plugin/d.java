package com.tencent.mm.plugin.finder.live.plugin;

import android.graphics.Color;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.rfx.RfxPagFile;
import java.util.Collection;
import java.util.HashMap;
import org.libpag.PAGFile;
import wq4.pg1;

/* loaded from: classes3.dex */
public abstract class d extends i {

    /* renamed from: p, reason: collision with root package name */
    public final HashMap f106297p;

    /* renamed from: q, reason: collision with root package name */
    public final HashMap f106298q;

    /* renamed from: r, reason: collision with root package name */
    public int f106299r;

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f106300s;

    /* renamed from: t, reason: collision with root package name */
    public final oh5.g f106301t;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public d(ViewGroup vg6, aj0.c liveStatus) {
        super(vg6, liveStatus, null);
        kotlin.jvm.internal.o.g(vg6, "vg");
        kotlin.jvm.internal.o.g(liveStatus, "liveStatus");
        this.f106297p = ph5.c1.h(new oh5.l(16, Integer.valueOf(R.raw.icons_filled_shop)), new oh5.l(10, Integer.valueOf(R.raw.finder_icons_filled_link_mic)), new oh5.l(12, Integer.valueOf(R.raw.icons_filled_perspective)), new oh5.l(11, Integer.valueOf(R.raw.icons_filled_game_add)), new oh5.l(6, Integer.valueOf(R.raw.icons_filled_reward_new)), new oh5.l(2, Integer.valueOf(R.raw.icons_outlined_live_vote)), new oh5.l(7, Integer.valueOf(R.raw.icon_finder_post_lucky_money)), new oh5.l(3, Integer.valueOf(R.raw.icons_filled_live_screencast)), new oh5.l(5, Integer.valueOf(R.raw.finder_live_view_setting_icon)), new oh5.l(4, Integer.valueOf(R.raw.finder_icons_filled_link_mic)), new oh5.l(1, Integer.valueOf(R.raw.icons_filled_tool)), new oh5.l(8, Integer.valueOf(R.raw.icons_filled_live_music)));
        this.f106298q = ph5.c1.h(new oh5.l(16, Integer.valueOf(R.raw.icons_filled_shop)), new oh5.l(10, Integer.valueOf(R.raw.finder_icons_filled_link_mic)), new oh5.l(12, Integer.valueOf(R.raw.icons_filled_perspective)), new oh5.l(11, Integer.valueOf(R.raw.icons_filled_game_add)), new oh5.l(17, Integer.valueOf(R.raw.icons_filled_vr)), new oh5.l(6, Integer.valueOf(R.raw.icons_filled_reward_new)), new oh5.l(2, Integer.valueOf(R.raw.icons_outlined_live_vote)), new oh5.l(15, Integer.valueOf(R.raw.finder_icons_filled_gift)));
        this.f106299r = Color.parseColor("#66404040");
        this.f106300s = oh5.h.a(new b(this));
        this.f106301t = oh5.h.a(new c(this));
    }

    public final zk2.l s1(int i16) {
        Object obj = t1().get(Integer.valueOf(i16));
        if (obj instanceof zk2.l) {
            return (zk2.l) obj;
        }
        return null;
    }

    public final HashMap t1() {
        return (HashMap) ((oh5.n) this.f106300s).getValue();
    }

    public abstract HashMap u1();

    public final String v1(int i16) {
        Object obj = t1().get(Integer.valueOf(i16));
        zk2.l lVar = obj instanceof zk2.l ? (zk2.l) obj : null;
        if (lVar == null || lVar.m().getVisibility() != 0) {
            return null;
        }
        return lVar.f445633h;
    }

    public final boolean w1() {
        if (((zd2.v0) P0(zd2.v0.class)).N4()) {
            return this.f3734d.getContext().getResources().getConfiguration().orientation == 1;
        }
        return false;
    }

    public final boolean x1() {
        l92.c cVar = (l92.c) ((zd2.d4) P0(zd2.d4.class)).B.getValue();
        if (cVar != null) {
            return (this.f3734d.getContext().getResources().getConfiguration().orientation == 1) && cVar.f296817a.size() > 1 && cVar.f296818b.height() < ((Number) ((oh5.n) this.f106301t).getValue()).intValue();
        }
        return false;
    }

    @Override // com.tencent.mm.plugin.finder.live.plugin.i, aj0.a
    public void y0() {
        super.y0();
        Collection<zk2.r6> collectionValues = t1().values();
        kotlin.jvm.internal.o.f(collectionValues, "<get-values>(...)");
        for (zk2.r6 r6Var : collectionValues) {
            zk2.l lVar = r6Var instanceof zk2.l ? (zk2.l) r6Var : null;
            if (lVar != null) {
                lVar.q();
            }
        }
    }

    public final void y1(pg1 data, Object file, boolean z16) {
        kotlin.jvm.internal.o.g(data, "data");
        kotlin.jvm.internal.o.g(file, "file");
        if (data.getInteger(1) == 1) {
            String strPath = file instanceof PAGFile ? ((PAGFile) file).path() : file instanceof RfxPagFile ? ((RfxPagFile) file).path() : "";
            zk2.l lVarS1 = s1(data.getInteger(0));
            if (lVarS1 != null) {
                String string = data.getString(2);
                lVarS1.f445632g = strPath;
                lVarS1.f445633h = string;
            }
            if (z16) {
                ((zd2.v0) P0(zd2.v0.class)).f444125b4.put(Integer.valueOf(data.getInteger(0)), new oh5.l(data, file));
            }
        }
    }

    public final String z1(String rgba) {
        kotlin.jvm.internal.o.g(rgba, "rgba");
        char cCharAt = rgba.charAt(0);
        String strSubstring = rgba.substring(1, 3);
        kotlin.jvm.internal.o.f(strSubstring, "substring(...)");
        String strSubstring2 = rgba.substring(3, 5);
        kotlin.jvm.internal.o.f(strSubstring2, "substring(...)");
        String strSubstring3 = rgba.substring(5, 7);
        kotlin.jvm.internal.o.f(strSubstring3, "substring(...)");
        String strSubstring4 = rgba.substring(7, 9);
        kotlin.jvm.internal.o.f(strSubstring4, "substring(...)");
        return cCharAt + strSubstring4 + strSubstring + strSubstring2 + strSubstring3;
    }
}
