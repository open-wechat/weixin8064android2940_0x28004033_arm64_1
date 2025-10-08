package com.tencent.mm.plugin.finder.viewmodel.component;

import android.content.Intent;
import android.os.Bundle;
import android.os.Parcelable;
import androidx.appcompat.app.AppCompatActivity;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.feed.ui.FinderPoiRelateListUI;
import com.tencent.mm.pluginsdk.location.LocationIntent;
import com.tencent.mm.ui.component.UIComponent;
import java.util.ArrayList;

/* loaded from: classes9.dex */
public final class av extends UIComponent {

    /* renamed from: d, reason: collision with root package name */
    public final oh5.g f125785d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f125786e;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f125787f;

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f125788g;

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f125789h;

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f125790i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public av(AppCompatActivity activity) {
        super(activity);
        kotlin.jvm.internal.o.g(activity, "activity");
        this.f125785d = oh5.h.a(new wu(this));
        this.f125786e = oh5.h.a(new tu(this));
        this.f125787f = oh5.h.a(new xu(this));
        this.f125788g = oh5.h.a(new zu(this));
        this.f125789h = oh5.h.a(new su(this));
        this.f125790i = oh5.h.a(new yu(this));
    }

    public static final FinderPoiRelateListUI B3(av avVar) {
        return (FinderPoiRelateListUI) ((oh5.n) avVar.f125785d).getValue();
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public int getLayoutId() {
        return R.layout.b5_;
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 16666) {
            if (i17 != -1) {
                com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelativeListUIC", "map search result : cancel", null);
                return;
            }
            Parcelable parcelableExtra = intent != null ? intent.getParcelableExtra("KLocationIntent") : null;
            kotlin.jvm.internal.o.e(parcelableExtra, "null cannot be cast to non-null type com.tencent.mm.pluginsdk.location.LocationIntent");
            LocationIntent locationIntent = (LocationIntent) parcelableExtra;
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelativeListUIC", "locationIntent: " + locationIntent.a(), null);
            ArrayList arrayList = new ArrayList();
            arrayList.add(locationIntent.f178531p);
            Intent intent2 = new Intent();
            intent2.putExtra("extra_poi_list", arrayList);
            if (((Boolean) ((oh5.n) this.f125786e).getValue()).booleanValue()) {
                ((com.tencent.mm.plugin.finder.assist.j0) bv4.n0.c(com.tencent.mm.plugin.finder.assist.j0.class)).vg(getContext(), intent2);
            } else {
                getContext().setResult(-1, intent2);
            }
            getContext().finish();
        }
    }

    @Override // com.tencent.mm.ui.component.UIComponent
    public void onCreate(Bundle bundle) {
        oh5.g gVar = this.f125788g;
        com.tencent.mm.plugin.finder.feed.an anVar = (com.tencent.mm.plugin.finder.feed.an) ((oh5.n) gVar).getValue();
        oh5.g gVar2 = this.f125787f;
        anVar.N((com.tencent.mm.plugin.finder.feed.rm) ((oh5.n) gVar2).getValue());
        ((com.tencent.mm.plugin.finder.feed.rm) ((oh5.n) gVar2).getValue()).n((com.tencent.mm.plugin.finder.feed.an) ((oh5.n) gVar).getValue());
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onDestroy() {
        ((com.tencent.mm.plugin.finder.feed.rm) ((oh5.n) this.f125787f).getValue()).onDetach();
    }

    @Override // com.tencent.mm.ui.component.UIComponent, d05.g
    public void onRequestPermissionsResult(int i16, String[] permissions, int[] grantResults) {
        kotlin.jvm.internal.o.g(permissions, "permissions");
        kotlin.jvm.internal.o.g(grantResults, "grantResults");
        super.onRequestPermissionsResult(i16, permissions, grantResults);
        if (grantResults.length == 0) {
            com.tencent.mm.sdk.platformtools.m2.j("Finder.FinderPoiRelativeListUIC", "onRequestPermissionsResult grantResults length 0", null);
        } else if (i16 == 64) {
            if (grantResults[0] == 0) {
                ((com.tencent.mm.plugin.finder.feed.an) ((oh5.n) this.f125788g).getValue()).R();
            } else {
                tw4.e1.B(getActivity(), getString(R.string.hhm), getString(R.string.hht), getString(R.string.g6z), getString(R.string.apj), false, new uu(this), vu.f128134d);
            }
        }
    }
}
