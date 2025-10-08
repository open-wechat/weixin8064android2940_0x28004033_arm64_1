package com.tencent.mm.ui.chatting.presenter;

import android.content.Context;
import com.tencent.mm.plugin.finder.ui.conv.FinderConvSearchFeedFragment;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.chatting.gallery.FinderFeedHistoryListUI;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

/* loaded from: classes7.dex */
public final class k0 implements ox4.a {

    /* renamed from: d, reason: collision with root package name */
    public final Context f189942d;

    /* renamed from: e, reason: collision with root package name */
    public final String f189943e;

    /* renamed from: f, reason: collision with root package name */
    public List f189944f;

    /* renamed from: g, reason: collision with root package name */
    public List f189945g;

    /* renamed from: h, reason: collision with root package name */
    public ox4.b f189946h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f189947i;

    public k0(Context context, String talker) {
        kotlin.jvm.internal.o.g(context, "context");
        kotlin.jvm.internal.o.g(talker, "talker");
        this.f189942d = context;
        this.f189943e = talker;
        this.f189947i = oh5.h.a(j0.f189936d);
    }

    public void a(boolean z16) {
        q00.e eVar;
        com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHistoryListPresenter", "loadData isFirst=" + z16, null);
        ox4.b bVar = this.f189946h;
        if (bVar != null && (eVar = ((FinderFeedHistoryListUI) bVar).f188592g) != null) {
            ((FinderConvSearchFeedFragment) eVar).e0();
        }
        rg0.j1.e().j(new i0(this, z16));
    }

    public final boolean c(String str, String str2) {
        if (x8.K0(str2)) {
            return false;
        }
        Matcher matcher = ((Pattern) ((oh5.n) this.f189947i).getValue()).matcher(str2);
        boolean z16 = false;
        while (matcher.find()) {
            String strGroup = matcher.group();
            kotlin.jvm.internal.o.d(strGroup);
            boolean zW = wk5.i0.w(strGroup, str, false);
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FeedHistoryListPresenter", "[isContains] search=" + str + " group=" + strGroup, null);
            if (zW) {
                return zW;
            }
            z16 = zW;
        }
        return z16;
    }
}
