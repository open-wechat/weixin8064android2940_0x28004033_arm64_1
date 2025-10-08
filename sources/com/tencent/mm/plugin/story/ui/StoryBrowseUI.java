package com.tencent.mm.plugin.story.ui;

import android.os.Bundle;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import bv4.n0;
import com.tencent.mm.autogen.mmdata.rpt.StoryPreviewReportStruct;
import com.tencent.mm.plugin.story.ui.view.gallery.StoryGalleryView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.w4;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.MMActivity;
import d24.b;
import d24.c;
import d24.d;
import e50.i;
import f50.l;
import gl.d4;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import kotlin.Metadata;
import kotlin.jvm.internal.h0;
import q14.h;
import q14.k;
import s.e;
import tw4.a;
import v14.w;

@a(3)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/story/ui/StoryBrowseUI;", "Lcom/tencent/mm/ui/MMActivity;", "Lq14/h;", "<init>", "()V", "plugin-story_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes4.dex */
public final class StoryBrowseUI extends MMActivity implements h {

    /* renamed from: i, reason: collision with root package name */
    public static final /* synthetic */ int f161974i = 0;

    /* renamed from: e, reason: collision with root package name */
    public int f161975e;

    /* renamed from: f, reason: collision with root package name */
    public int f161976f;

    /* renamed from: g, reason: collision with root package name */
    public StoryGalleryView f161977g;

    /* renamed from: h, reason: collision with root package name */
    public ImageView f161978h;

    public final void K6(int i16) {
        d dVar = d.f207627a;
        d.f207630d.f57997d = w4.d(getContext());
        d.f207630d.f58004k = System.currentTimeMillis();
        dVar.c();
        c cVar = c.f207616a;
        if (c.f207619d > 0) {
            cVar.a();
        }
        setResult(i16);
        finish();
    }

    @Override // q14.h
    public void X1() {
        K6(-1);
    }

    @Override // q14.h
    public void Y0() {
        K6(-1);
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getForceOrientation() {
        return 1;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        StoryGalleryView storyGalleryView = this.f161977g;
        boolean z16 = false;
        if (storyGalleryView != null && storyGalleryView.c()) {
            z16 = true;
        }
        if (z16) {
            return;
        }
        K6(-1);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        RelativeLayout relativeLayout;
        m2.j("MicroMsg.StoryBrowseUI", "StoryBrowseUI create " + this, null);
        supportRequestWindowFeature(1);
        customfixStatusbar(true);
        super.onCreate(bundle);
        boolean z16 = x8.f182599a;
        c.f207619d = System.currentTimeMillis();
        b bVar = b.f207609a;
        b.f207612d = System.currentTimeMillis();
        setSelfNavigationBarVisible(8);
        getWindow().addFlags(2097280);
        getWindow().setFlags(201327616, 201327616);
        ((i) ((l) n0.c(l.class))).getClass();
        s63.d.f352260a = true;
        RelativeLayout relativeLayout2 = new RelativeLayout(getContext());
        relativeLayout2.setBackgroundColor(0);
        ImageView imageView = new ImageView(getContext());
        imageView.setBackgroundColor(-16777216);
        this.f161978h = imageView;
        this.f161976f = getIntent().getIntExtra("h_position", 0);
        this.f161975e = getIntent().getIntExtra("v_position", 0);
        String stringExtra = getIntent().getStringExtra(d4.COL_USERNAME);
        h0 h0Var = new h0();
        h0Var.f292782d = getIntent().getStringArrayListExtra("user_list");
        ArrayList<String> stringArrayListExtra = getIntent().getStringArrayListExtra("user_date_list");
        boolean booleanExtra = getIntent().getBooleanExtra("delete_when_first_empty", false);
        long longExtra = getIntent().getLongExtra("data_seed_key", 0L);
        d dVar = d.f207627a;
        String str = d.f207630d.f58013t;
        getIntent().getBooleanExtra("gallery_story_need_action", false);
        m2.j("MicroMsg.StoryBrowseUI", "vPosition " + this.f161975e, null);
        dVar.g();
        d.f207630d.f57997d = (long) w4.d(getContext());
        StoryPreviewReportStruct storyPreviewReportStruct = d.f207630d;
        storyPreviewReportStruct.f58005l = 0L;
        storyPreviewReportStruct.f58007n = 0L;
        h0 h0Var2 = new h0();
        if (q14.l.f332315b == null) {
            q14.l.f332315b = new q14.l();
        }
        e.a(((HashMap) q14.l.f332315b.f332316a).remove(Long.valueOf(longExtra)));
        h0Var2.f292782d = null;
        if (x8.K0(stringExtra) || !x8.D0(stringExtra, w.f377876t.e())) {
            relativeLayout = relativeLayout2;
            if (!x8.K0(stringExtra) && !x8.D0(stringExtra, w.f377876t.e())) {
                this.f161977g = new StoryGalleryView(this, k.SingleGallery, 0, false, null, 28, null);
                h0Var2.f292782d = stringExtra;
            } else if (h0Var.f292782d != null) {
                this.f161977g = new StoryGalleryView(this, k.MultiUserGallery, 0, false, null, 28, null);
                h0Var2.f292782d = new ArrayList((Collection) h0Var.f292782d);
            }
        } else if (stringArrayListExtra == null || stringArrayListExtra.isEmpty()) {
            relativeLayout = relativeLayout2;
            this.f161977g = new StoryGalleryView(this, k.SelfGallery, 0, false, null, 28, null);
            h0Var2.f292782d = stringExtra;
        } else {
            relativeLayout = relativeLayout2;
            this.f161977g = new StoryGalleryView(this, k.HistoryGallery, 0, false, null, 28, null);
            h0Var2.f292782d = stringArrayListExtra;
        }
        StoryGalleryView storyGalleryView = this.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.w();
        }
        StoryGalleryView storyGalleryView2 = this.f161977g;
        if (storyGalleryView2 != null) {
            storyGalleryView2.setDeleteWhenFirstEmpty(booleanExtra);
        }
        StoryGalleryView storyGalleryView3 = this.f161977g;
        if (storyGalleryView3 != null) {
            storyGalleryView3.setSessionId(str);
        }
        StoryGalleryView storyGalleryView4 = this.f161977g;
        if (storyGalleryView4 != null) {
            storyGalleryView4.setDataSeed(h0Var2.f292782d);
        }
        StoryGalleryView storyGalleryView5 = this.f161977g;
        if (storyGalleryView5 != null) {
            storyGalleryView5.setStoryBrowseUIListener(this);
        }
        StoryGalleryView storyGalleryView6 = this.f161977g;
        if (storyGalleryView6 != null) {
            storyGalleryView6.setCurrentVItem(this.f161975e);
        }
        StoryGalleryView storyGalleryView7 = this.f161977g;
        if (storyGalleryView7 != null) {
            storyGalleryView7.setCanDragScale(true);
        }
        StoryGalleryView storyGalleryView8 = this.f161977g;
        if (storyGalleryView8 != null) {
            storyGalleryView8.setGalleryScaleListener(new f24.c(this));
        }
        RelativeLayout relativeLayout3 = relativeLayout;
        relativeLayout3.addView(this.f161978h, new RelativeLayout.LayoutParams(-1, -1));
        StoryGalleryView storyGalleryView9 = this.f161977g;
        if (storyGalleryView9 != null) {
            relativeLayout3.addView(storyGalleryView9, new RelativeLayout.LayoutParams(-1, -1));
        }
        setContentView(relativeLayout3);
        StoryGalleryView storyGalleryView10 = this.f161977g;
        if (storyGalleryView10 != null) {
            storyGalleryView10.post(new f24.d(this, h0Var, stringExtra, h0Var2));
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j("MicroMsg.StoryBrowseUI", "onDestroy " + this, null);
        super.onDestroy();
        StoryGalleryView storyGalleryView = this.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.e();
        }
        c cVar = c.f207616a;
        if (c.f207619d <= 0) {
            return;
        }
        cVar.a();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        m2.j("MicroMsg.StoryBrowseUI", "onPause " + this, null);
        super.onPause();
        StoryGalleryView storyGalleryView = this.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.h();
        }
        ji1.h0.b();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        m2.j("MicroMsg.StoryBrowseUI", "onResume " + this, null);
        super.onResume();
        StoryGalleryView storyGalleryView = this.f161977g;
        if (storyGalleryView != null) {
            storyGalleryView.k();
        }
        StoryGalleryView storyGalleryView2 = this.f161977g;
        if (storyGalleryView2 != null) {
            storyGalleryView2.j();
        }
        ji1.h0.a(true, true, true);
    }

    @Override // q14.h
    public void z2() {
    }
}
