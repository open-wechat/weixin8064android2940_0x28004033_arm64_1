package com.tencent.mm.plugin.finder.nearby.live;

import bg2.c;
import bg2.t;
import bg2.u;
import bg2.v;
import bg2.w;
import bg2.x;
import c75.r;
import c75.s;
import cg2.a;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.convert.gp;
import com.tencent.mm.plugin.finder.convert.hp;
import com.tencent.mm.plugin.finder.convert.l2;
import com.tencent.mm.plugin.finder.convert.n7;
import com.tencent.mm.plugin.finder.convert.ti;
import com.tencent.mm.plugin.finder.convert.ug;
import com.tencent.mm.plugin.finder.convert.xi;
import com.tencent.mm.plugin.finder.nearby.newlivesquare.adapter.main.viewconvert.q2;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.z;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import dg2.e;
import dg2.k;
import java.util.ArrayList;
import kotlin.Metadata;
import kotlin.jvm.internal.o;

@Metadata(d1 = {"\u0000\\\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0007\n\u0002\b\u0010\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0013\u001a\u00020\u0012\u0012\f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u0015\u0012\u0006\u0010\u001a\u001a\u00020\u0019\u0012\u0006\u0010\u001c\u001a\u00020\u0019\u0012\u0006\u0010\u001d\u001a\u00020\u000e\u00a2\u0006\u0004\b-\u0010.J\b\u0010\u0003\u001a\u00020\u0002H\u0002J\b\u0010\u0005\u001a\u00020\u0004H\u0002J\b\u0010\u0007\u001a\u00020\u0006H\u0002J\b\u0010\t\u001a\u00020\bH\u0002J\b\u0010\u000b\u001a\u00020\nH\u0002J\b\u0010\r\u001a\u00020\fH\u0002J\u0014\u0010\u0011\u001a\u0006\u0012\u0002\b\u00030\u00102\u0006\u0010\u000f\u001a\u00020\u000eH\u0016R\u0014\u0010\u0013\u001a\u00020\u00128\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0013\u0010\u0014R\u001a\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00160\u00158\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u0017\u0010\u0018R\u0014\u0010\u001a\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001a\u0010\u001bR\u0014\u0010\u001c\u001a\u00020\u00198\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001c\u0010\u001bR\u0014\u0010\u001d\u001a\u00020\u000e8\u0002X\u0082\u0004\u00a2\u0006\u0006\n\u0004\b\u001d\u0010\u001eR\"\u0010 \u001a\u00020\u001f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010!\u001a\u0004\b\"\u0010#\"\u0004\b$\u0010%R\"\u0010&\u001a\u00020\u000e8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010\u001e\u001a\u0004\b'\u0010(\"\u0004\b)\u0010*R\u0014\u0010,\u001a\u00020\u000e8BX\u0082\u0004\u00a2\u0006\u0006\u001a\u0004\b+\u0010(\u00a8\u0006/"}, d2 = {"Lcom/tencent/mm/plugin/finder/nearby/live/NearbyLiveItemConvertFactory;", "Lc75/s;", "Lcom/tencent/mm/plugin/finder/nearby/newlivesquare/adapter/main/viewconvert/q2;", "createBigCardLiveConvert", "Lcom/tencent/mm/plugin/finder/convert/l2;", "createFinderEmptyConvert", "Lcom/tencent/mm/plugin/finder/convert/n7;", "createFinderFeedEmptyConvert", "Lcom/tencent/mm/plugin/finder/convert/ti;", "createFinderFeedSameCityLiveConvert", "Ldg2/k;", "createNearbyFinderSquareLiveFeedConvert", "Ldg2/e;", "createRelatedLiveFeedConvert", "", "type", "Lc75/r;", "getItemConvert", "Lcom/tencent/mm/ui/MMActivity;", "baseContext", "Lcom/tencent/mm/ui/MMActivity;", "Lbg2/c;", "Lsf2/j5;", "presenter", "Lbg2/c;", "", "isForceNightMode", "Z", "isLocalCityPage", "commentScene", "I", "", "aspectRatio", "F", "getAspectRatio", "()F", "setAspectRatio", "(F)V", "bottomExtraInfo", "getBottomExtraInfo", "()I", "setBottomExtraInfo", "(I)V", "getScreenWidth", "screenWidth", "<init>", "(Lcom/tencent/mm/ui/MMActivity;Lbg2/c;ZZI)V", "plugin-finder-nearby_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class NearbyLiveItemConvertFactory implements s {
    private float aspectRatio;
    private final MMActivity baseContext;
    private int bottomExtraInfo;
    private final int commentScene;
    private final boolean isForceNightMode;
    private final boolean isLocalCityPage;
    private final c presenter;

    public NearbyLiveItemConvertFactory(MMActivity baseContext, c presenter, boolean z16, boolean z17, int i16) {
        o.g(baseContext, "baseContext");
        o.g(presenter, "presenter");
        this.baseContext = baseContext;
        this.presenter = presenter;
        this.isForceNightMode = z16;
        this.isLocalCityPage = z17;
        this.commentScene = i16;
        this.aspectRatio = 1.7776f;
    }

    private final q2 createBigCardLiveConvert() {
        new ArrayList();
        return new q2(true, getScreenWidth() - (lk.a(a3.f181960a, 0) * 2), 1.0f, new t(this), new bg2.s(this));
    }

    private final l2 createFinderEmptyConvert() {
        String str = z.f182616a;
        m2.o("RecyclerViewAdapterEx", "type invalid", new Object[0]);
        return new l2();
    }

    private final n7 createFinderFeedEmptyConvert() {
        return new n7(new u(this), new v(this), null, this.isForceNightMode, 4, null);
    }

    private final ti createFinderFeedSameCityLiveConvert() {
        return new ti(new w(this));
    }

    private final k createNearbyFinderSquareLiveFeedConvert() {
        int i16 = this.commentScene;
        a aVar = a.f23645a;
        return new k(i16, 3 * a3.f181960a.getResources().getDimensionPixelSize(R.dimen.c9), this.isForceNightMode, this.isLocalCityPage, this.baseContext, this.aspectRatio, this.bottomExtraInfo);
    }

    private final e createRelatedLiveFeedConvert() {
        return new e(true, getScreenWidth(), this.aspectRatio, new x(this));
    }

    private final int getScreenWidth() {
        return nk.b(this.baseContext).x;
    }

    public final float getAspectRatio() {
        return this.aspectRatio;
    }

    public final int getBottomExtraInfo() {
        return this.bottomExtraInfo;
    }

    @Override // c75.s
    public r getItemConvert(int type) {
        return type != -10 ? type != -5 ? type != -3 ? type != -1 ? type != 4 ? type != 6 ? type != 9 ? type != 2021 ? type != 2022 ? createFinderEmptyConvert() : createBigCardLiveConvert() : createRelatedLiveFeedConvert() : createNearbyFinderSquareLiveFeedConvert() : new hp(this.isForceNightMode) : new gp(this.isForceNightMode) : createFinderFeedEmptyConvert() : new xi() : new ug() : createFinderFeedSameCityLiveConvert();
    }

    public final void setAspectRatio(float f16) {
        this.aspectRatio = f16;
    }

    public final void setBottomExtraInfo(int i16) {
        this.bottomExtraInfo = i16;
    }
}
