package com.tencent.mm.plugin.finder.ui;

import android.os.Bundle;
import android.view.ViewGroup;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.FeedData;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.video.FinderLongVideoPlayerSeekBar;
import com.tencent.mm.plugin.finder.video.FinderVideoLayout;
import com.tencent.mm.plugin.finder.view.FinderMediaLayout;
import com.tencent.mm.plugin.finder.view.fq;
import com.tencent.mm.view.HardTouchableLayout;
import com.tencent.rtmp.TXLiveConstants;
import java.util.LinkedList;
import kotlin.Metadata;
import org.json.JSONException;

@tw4.a(35)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/ui/FinderMediaPreviewUI;", "Lcom/tencent/mm/plugin/finder/ui/MMFinderUI;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes2.dex */
public final class FinderMediaPreviewUI extends MMFinderUI {
    public static final /* synthetic */ int A = 0;

    /* renamed from: t, reason: collision with root package name */
    public ViewGroup f120958t;

    /* renamed from: y, reason: collision with root package name */
    public boolean f120963y;

    /* renamed from: z, reason: collision with root package name */
    public h42.c f120964z;

    /* renamed from: q, reason: collision with root package name */
    public final oh5.g f120955q = oh5.h.a(new m9(this));

    /* renamed from: r, reason: collision with root package name */
    public final oh5.g f120956r = oh5.h.a(new f9(this));

    /* renamed from: s, reason: collision with root package name */
    public final oh5.g f120957s = oh5.h.a(new g9(this));

    /* renamed from: u, reason: collision with root package name */
    public final oh5.g f120959u = oh5.h.a(new n9(this));

    /* renamed from: v, reason: collision with root package name */
    public final xm2.j7 f120960v = new xm2.j7(0, 1, null);

    /* renamed from: w, reason: collision with root package name */
    public final LinkedList f120961w = new LinkedList();

    /* renamed from: x, reason: collision with root package name */
    public boolean f120962x = true;

    public final FinderMediaLayout T6() {
        Object value = ((oh5.n) this.f120955q).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderMediaLayout) value;
    }

    public final FinderLongVideoPlayerSeekBar U6() {
        Object value = ((oh5.n) this.f120959u).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        return (FinderLongVideoPlayerSeekBar) value;
    }

    public final boolean V6(boolean z16) {
        xm2.o9 videoView;
        FinderVideoLayout mediaView = T6().getVideoBanner().getMediaView();
        if (mediaView == null || (videoView = mediaView.getVideoView()) == null) {
            return false;
        }
        boolean zIsPlaying = videoView.isPlaying();
        if (zIsPlaying || z16) {
            videoView.pause();
        } else {
            videoView.play();
        }
        return !zIsPlaying;
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.b2i;
    }

    /* JADX WARN: Removed duplicated region for block: B:79:0x021f  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1100
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.finder.ui.FinderMediaPreviewUI.initView():void");
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        finish();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setFlags(201326592, 201326592);
        setLightNavigationbarIcon();
        com.tencent.mm.ui.oj.f0(getWindow(), false);
        this.f120963y = getIntent().getBooleanExtra("long_video_preview", false);
        initView();
    }

    @Override // com.tencent.mm.plugin.finder.ui.MMFinderUI, com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() throws JSONException {
        h42.c cVar = this.f120964z;
        if (cVar != null) {
            cVar.c();
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity, android.view.Window.Callback
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        if (z16 && this.f120962x) {
            this.f120962x = false;
            if (T6().getMediaType() == fq.f124216e) {
                this.f120960v.V();
                return;
            }
            FinderVideoLayout mediaView = T6().getVideoBanner().getMediaView();
            if (mediaView != null) {
                mediaView.getVideoCore().V();
                FinderItem finderItem = new FinderItem();
                finderItem.setMediaExtList(new LinkedList<>());
                finderItem.getMediaExtList().addAll(this.f120961w);
                if (mediaView.isLongVideo) {
                    e9 e9Var = new e9(this);
                    Object value = ((oh5.n) this.f120956r).getValue();
                    kotlin.jvm.internal.o.f(value, "getValue(...)");
                    ((HardTouchableLayout) value).setOnSingleClickListener(new d9(e9Var));
                }
                FinderVideoLayout.v(mediaView, 0, FeedData.Companion.b(finderItem), null, 0, false, null, null, false, false, null, TXLiveConstants.PUSH_EVT_ROOM_USERLIST, null);
                xm2.h9.d(mediaView, 0, null, null, 7, null);
            }
        }
    }
}
