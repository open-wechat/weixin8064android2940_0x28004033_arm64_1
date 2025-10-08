package com.tencent.mm.plugin.cast.ui;

import android.content.res.Resources;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import com.tencent.mm.R;
import com.tencent.mm.feature_api.recordvideo.INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo;
import com.tencent.mm.plugin.recordvideo.model.audio.AudioCacheInfo;
import com.tencent.mm.plugin.recordvideo.ui.editor.contract.IAudioPanelView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import java.util.ArrayList;
import jn1.b;
import jn1.c;
import jn1.e;
import jn1.f;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import oh5.h;
import oh5.i;
import p55.d;
import ph5.b0;
import qo4.l1;
import tw4.a;
import wk5.h0;
import wq4.u54;

@a(3)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/cast/ui/CastUIC;", "Lcom/tencent/mm/ui/MMActivity;", "<init>", "()V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes12.dex */
public final class CastUIC extends MMActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f90099n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final g f90100e;

    /* renamed from: f, reason: collision with root package name */
    public final g f90101f;

    /* renamed from: g, reason: collision with root package name */
    public final g f90102g;

    /* renamed from: h, reason: collision with root package name */
    public final g f90103h;

    /* renamed from: i, reason: collision with root package name */
    public final g f90104i;

    /* renamed from: m, reason: collision with root package name */
    public final f f90105m;

    public CastUIC() {
        i iVar = i.f319905f;
        this.f90100e = h.b(iVar, new c(this));
        this.f90101f = h.b(iVar, new jn1.d(this));
        this.f90102g = h.b(iVar, new b(this));
        this.f90103h = h.b(iVar, new jn1.g(this));
        this.f90104i = h.b(iVar, new jn1.a(this));
        this.f90105m = new f(this);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public View getLayoutView() {
        return new FrameLayout(this);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws Resources.NotFoundException {
        setTheme(R.style.f49916lx);
        l1.f(this);
        overridePendingTransition(0, 0);
        super.onCreate(bundle);
        m2.j((String) this.f90104i.getValue(), "onCreate", null);
        View decorView = getWindow().getDecorView();
        o.f(decorView, "getDecorView(...)");
        decorView.setSystemUiVisibility(1792);
        getWindow().setNavigationBarColor(0);
        getWindow().setStatusBarColor(0);
        hideTitleView();
        setLightNavigationbarIcon();
        nj3.i iVar = (nj3.i) this.f90100e.getValue();
        iVar.setCallback(this.f90105m);
        g gVar = this.f90103h;
        if (((INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo) gVar.getValue()) != null) {
            INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo = (INewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo) gVar.getValue();
            o.d(iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo);
            AudioCacheInfo audioCacheInfo = new AudioCacheInfo();
            audioCacheInfo.f146503o = 1;
            String str = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63892d;
            Integer numG = h0.g(str);
            audioCacheInfo.f146496e = numG != null ? numG.intValue() : 0;
            int i16 = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63898m;
            if (i16 == 1) {
                u54 u54Var = new u54();
                audioCacheInfo.A = u54Var;
                u54Var.f411343d = str;
            }
            String str2 = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63894f;
            o.g(str2, "<set-?>");
            audioCacheInfo.f146508t = str2;
            audioCacheInfo.f146499h = new ArrayList(iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63895g);
            audioCacheInfo.f146497f = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63893e;
            audioCacheInfo.f146505q = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63897i;
            String str3 = iNewLifeMusicPanelFeatureApi$NewLifeSelectedMusicInfo.f63896h;
            o.g(str3, "<set-?>");
            audioCacheInfo.f146510v = str3;
            audioCacheInfo.G = i16;
            audioCacheInfo.f146502n = false;
            audioCacheInfo.f146501m = false;
            audioCacheInfo.f146506r = false;
            iVar.setLocalAudioList(b0.c(audioCacheInfo));
        }
        IAudioPanelView.setup$default(iVar, "", (ArrayList) this.f90101f.getValue(), 0L, 30L, true, null, false, 96, null);
        iVar.f311875i = new e(this);
        iVar.setShow(true);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j((String) this.f90104i.getValue(), "onDestroy", null);
        super.onDestroy();
        ((nj3.i) this.f90100e.getValue()).destroy();
    }
}
