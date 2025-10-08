package com.tencent.mm.plugin.finder.member.ui;

import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.os.Looper;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.ui.MMFinderUI;
import com.tencent.mm.pluginsdk.ui.seekbar.FinderHeroSeekBarView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.component.UIComponent;
import com.tencent.mm.ui.t0;
import com.tencent.thumbplayer.api.ITPPlayer;
import de5.c;
import ff2.b;
import java.util.HashSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import kotlinx.coroutines.l;
import kotlinx.coroutines.y0;
import mf2.a0;
import mf2.d0;
import mf2.u;
import mf2.v;
import mf2.y;
import mf2.z;
import org.json.JSONException;
import p55.d;
import ph5.n0;
import pp2.k4;
import pp2.ma;
import tw4.a;
import wq4.o04;

@a(3)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/finder/member/ui/FinderMemberQAVideoUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "Lpp2/ma;", "<init>", "()V", "mf2/u", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes12.dex */
public final class FinderMemberQAVideoUI extends MMFinderUI implements ma {
    public static final /* synthetic */ int C = 0;

    /* renamed from: q, reason: collision with root package name */
    public FrameLayout f114480q;

    /* renamed from: r, reason: collision with root package name */
    public long f114481r;

    /* renamed from: t, reason: collision with root package name */
    public FinderHeroSeekBarView f114483t;

    /* renamed from: u, reason: collision with root package name */
    public ImageView f114484u;

    /* renamed from: w, reason: collision with root package name */
    public k4 f114486w;

    /* renamed from: x, reason: collision with root package name */
    public o04 f114487x;

    /* renamed from: z, reason: collision with root package name */
    public boolean f114489z;

    /* renamed from: s, reason: collision with root package name */
    public String f114482s = "";

    /* renamed from: v, reason: collision with root package name */
    public final boolean f114485v = true;

    /* renamed from: y, reason: collision with root package name */
    public boolean f114488y = true;
    public final q3 A = new q3(Looper.getMainLooper());
    public final u B = new u(this);

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void F(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void H5(String str, String str2, Boolean bool) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void J(String str, String str2, int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void M(String str, String str2, String str3, int i16, int i17) {
    }

    @Override // pp2.ma
    public void b3(int i16, int i17) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void g2(String str, String str2, boolean z16) {
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dcd;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void h(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void i2(String str, String str2) {
    }

    @Override // com.tencent.mm.ui.component.glocom.GloUIComponentActivity, com.tencent.mm.ui.component.UIComponentActivity
    public Set importUIComponents() {
        Set<Class<? extends UIComponent>> setImportUIComponents = super.importUIComponents();
        HashSet hashSetO0 = setImportUIComponents != null ? n0.O0(setImportUIComponents) : null;
        if (hashSetO0 != null) {
            hashSetO0.add(b.class);
        }
        return hashSetO0;
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void k(String str, String str2) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void n(String str, String str2) {
        k4 k4Var = this.f114486w;
        long videoDurationMs = k4Var != null ? k4Var.getVideoDurationMs() : 0L;
        FinderHeroSeekBarView finderHeroSeekBarView = this.f114483t;
        if (finderHeroSeekBarView != null) {
            finderHeroSeekBarView.setTotalTimeMs(videoDurationMs);
        }
        int i16 = videoDurationMs > ((long) 16000) ? 0 : 8;
        FinderHeroSeekBarView finderHeroSeekBarView2 = this.f114483t;
        if (finderHeroSeekBarView2 == null || this.f114484u == null || !this.f114485v) {
            return;
        }
        finderHeroSeekBarView2.setVisibility(i16);
        ImageView imageView = this.f114484u;
        o.d(imageView);
        imageView.setVisibility(i16);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        byte[] byteArrayExtra;
        super.onCreate(bundle);
        this.f114481r = getIntent().getLongExtra("key_feed_id", 0L);
        String stringExtra = getIntent().getStringExtra("key_nonce_id");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f114482s = stringExtra;
        m2.j("Finder.FinderMemberQAVideoUI", "feedId %s nonceId %s", String.valueOf(this.f114481r), this.f114482s);
        if (this.f114481r == 0 && (byteArrayExtra = getIntent().getByteArrayExtra("key_local_media")) != null) {
            o04 o04Var = new o04();
            this.f114487x = o04Var;
            try {
                o04Var.parseFrom(byteArrayExtra);
            } catch (Exception e16) {
                m2.m("safeParser", "", e16);
            }
        }
        this.f114489z = this.f114487x != null;
        View viewFindViewById = findViewById(R.id.p0y);
        o.f(viewFindViewById, "findViewById(...)");
        this.f114480q = (FrameLayout) viewFindViewById;
        this.f114484u = (ImageView) findViewById(R.id.gzz);
        this.f114483t = (FinderHeroSeekBarView) findViewById(R.id.p08);
        if (this.f114489z) {
            FrameLayout frameLayout = this.f114480q;
            if (frameLayout == null) {
                o.o("videoContainer");
                throw null;
            }
            frameLayout.setOnClickListener(new v(this));
            addIconOptionMenu(0, R.string.f46338t0, R.raw.icons_outlined_delete, new y(this));
            setBackBtn(new z(this));
        } else {
            FrameLayout frameLayout2 = this.f114480q;
            if (frameLayout2 == null) {
                o.o("videoContainer");
                throw null;
            }
            frameLayout2.setOnClickListener(new a0(this));
            View decorView = getWindow().getDecorView();
            o.f(decorView, "getDecorView(...)");
            decorView.setSystemUiVisibility(1280);
            t0.a(this, false);
            getWindow().setFlags(201327616, 201327616);
            androidx.appcompat.app.b supportActionBar = getSupportActionBar();
            if (supportActionBar != null) {
                supportActionBar.w(new ColorDrawable(0));
                supportActionBar.o();
            }
        }
        l.d(y0.b(), null, null, new d0(this, null), 3, null);
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        super.onDestroy();
        FinderHeroSeekBarView finderHeroSeekBarView = this.f114483t;
        if (finderHeroSeekBarView != null) {
            finderHeroSeekBarView.f180695u = false;
            c cVar = finderHeroSeekBarView.f180693s;
            if (cVar != null) {
                cVar.cancel(false);
            }
        }
        k4 k4Var = this.f114486w;
        if (k4Var != null) {
            k4Var.c();
        }
        k4 k4Var2 = this.f114486w;
        if (k4Var2 != null) {
            k4Var2.b();
        }
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void onSeekComplete(ITPPlayer iTPPlayer) {
    }

    @Override // com.tencent.mm.pluginsdk.ui.h1
    public void r3(String str, String str2, int i16, int i17, int i18) {
    }
}
