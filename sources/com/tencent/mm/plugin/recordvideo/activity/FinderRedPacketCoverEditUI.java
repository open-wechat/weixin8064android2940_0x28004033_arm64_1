package com.tencent.mm.plugin.recordvideo.activity;

import android.os.Bundle;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.f40;
import com.tencent.mm.plugin.mmplayer.player.view.MMVideoFrameLayout;
import com.tencent.mm.plugin.mmsight.segment.FinderSliderSeekBar;
import com.tencent.mm.plugin.mmsight.segment.FinderTouchEventLayout;
import com.tencent.mm.plugin.mmsight.segment.RecyclerThumbSeekBarExtend;
import com.tencent.mm.plugin.mmsight.segment.f0;
import com.tencent.mm.plugin.mmsight.segment.g0;
import com.tencent.mm.plugin.mvvmbase.BaseMvvmActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.sdk.platformtools.z2;
import com.tencent.mm.ui.sj;
import com.tencent.mm.ui.widget.dialog.b4;
import com.tencent.mm.ui.widget.dialog.c4;
import com.tencent.mm.ui.widget.dialog.r3;
import com.tencent.mm.vfs.w6;
import dm.j;
import dm.l;
import gj0.c;
import j63.q;
import java.io.ByteArrayOutputStream;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import l65.k;
import oa0.s;
import oe2.o1;
import oe2.p1;
import oe2.z3;
import oh5.g;
import oh5.h;
import oh5.n;
import p55.d;
import pp2.f5;
import s91.e;
import uh3.a;
import uh3.b;
import uh3.i;
import uh3.m;
import uh3.p;
import uh3.t;
import uh3.v;
import uh3.w;
import uh3.x;
import wq4.n14;
import xv.z;

@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u00002\u00020\u00012\u00020\u0002:\u0001\u0005B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0006"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/activity/FinderRedPacketCoverEditUI;", "Lcom/tencent/mm/plugin/mvvmbase/BaseMvvmActivity;", "Ldm/j;", "<init>", "()V", "uh3/a", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
@d(0)
/* loaded from: classes13.dex */
public final class FinderRedPacketCoverEditUI extends BaseMvvmActivity implements j {

    /* renamed from: u, reason: collision with root package name */
    public static final /* synthetic */ int f146399u = 0;

    /* renamed from: f, reason: collision with root package name */
    public long f146401f;

    /* renamed from: g, reason: collision with root package name */
    public int f146402g;

    /* renamed from: h, reason: collision with root package name */
    public int f146403h;

    /* renamed from: n, reason: collision with root package name */
    public a f146406n;

    /* renamed from: p, reason: collision with root package name */
    public k f146408p;

    /* renamed from: q, reason: collision with root package name */
    public long f146409q;

    /* renamed from: r, reason: collision with root package name */
    public long f146410r;

    /* renamed from: s, reason: collision with root package name */
    public String f146411s;

    /* renamed from: t, reason: collision with root package name */
    public r3 f146412t;

    /* renamed from: e, reason: collision with root package name */
    public String f146400e = "";

    /* renamed from: i, reason: collision with root package name */
    public final g f146404i = h.a(new x(this));

    /* renamed from: m, reason: collision with root package name */
    public final g f146405m = h.a(new w(this));

    /* renamed from: o, reason: collision with root package name */
    public final g f146407o = h.a(new t(this));

    public static final void L6(FinderRedPacketCoverEditUI finderRedPacketCoverEditUI, String str) {
        finderRedPacketCoverEditUI.getClass();
        boolean zK = w6.k(str);
        long jL = w6.l(str);
        m2.j("FinderRedPacketCoverEditUI", "[onThumbFetchEnd] isFileExist:" + zK + " fileSize:" + jL + " thumbPath:" + str, null);
        if (!zK || jL <= 0) {
            finderRedPacketCoverEditUI.O6();
            return;
        }
        finderRedPacketCoverEditUI.runOnUiThread(new v(finderRedPacketCoverEditUI));
        StringBuilder sb6 = new StringBuilder("upload_");
        char[] cArr = z2.f182641a;
        sb6.append(z2.b(str.getBytes()));
        String string = sb6.toString();
        finderRedPacketCoverEditUI.f146411s = string;
        l lVar = new l();
        lVar.f214947d = "task_FinderUploadTask_2";
        lVar.f214949f = finderRedPacketCoverEditUI;
        lVar.field_mediaId = string;
        lVar.field_fullpath = str;
        lVar.field_thumbpath = str;
        lVar.field_talker = "";
        lVar.field_needStorage = true;
        m2.j("FinderRedPacketCoverEditUI", "upload thumb, file length " + w6.l(str), null);
        lVar.field_fileType = 20304;
        lVar.field_appType = 251;
        lVar.field_bzScene = 2;
        lVar.A = 120;
        lVar.B = 300;
        lVar.field_priority = 2;
        ((wv.l) ((z) n0.c(z.class))).fa(lVar);
    }

    public final RecyclerThumbSeekBarExtend M6() {
        return (RecyclerThumbSeekBarExtend) ((n) this.f146407o).getValue();
    }

    @Override // dm.j
    public void N(String str, ByteArrayOutputStream byteArrayOutputStream) {
    }

    /* JADX WARN: Removed duplicated region for block: B:18:0x004a  */
    @Override // dm.j
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public int N5(java.lang.String r3, int r4, dm.f r5, dm.g r6, boolean r7) {
        /*
            r2 = this;
            java.lang.StringBuilder r5 = new java.lang.StringBuilder
            java.lang.String r7 = "[callback] mediaId:"
            r5.<init>(r7)
            r5.append(r3)
            java.lang.String r7 = " startRet:"
            r5.append(r7)
            r5.append(r4)
            java.lang.String r7 = " sceneResult:"
            r5.append(r7)
            r5.append(r6)
            java.lang.String r5 = r5.toString()
            r7 = 0
            java.lang.String r0 = "FinderRedPacketCoverEditUI"
            com.tencent.mm.sdk.platformtools.m2.j(r0, r5, r7)
            r5 = 0
            if (r6 == 0) goto L2a
            int r7 = r6.field_retCode
            goto L2b
        L2a:
            r7 = r5
        L2b:
            java.lang.String r0 = ""
            if (r4 == 0) goto L33
            r1 = -21005(0xffffffffffffadf3, float:NaN)
            if (r4 != r1) goto L35
        L33:
            if (r7 == 0) goto L3e
        L35:
            uh3.g r3 = new uh3.g
            r3.<init>(r2, r0)
            r2.runOnUiThread(r3)
            return r5
        L3e:
            java.lang.String r4 = r2.f146411s
            if (r4 == 0) goto L4a
            boolean r3 = r4.equals(r3)
            r4 = 1
            if (r3 != r4) goto L4a
            goto L4b
        L4a:
            r4 = r5
        L4b:
            if (r4 == 0) goto L5d
            if (r6 == 0) goto L5d
            java.lang.String r3 = r6.field_fileUrl
            if (r3 != 0) goto L54
            goto L55
        L54:
            r0 = r3
        L55:
            uh3.g r3 = new uh3.g
            r3.<init>(r2, r0)
            r2.runOnUiThread(r3)
        L5d:
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.activity.FinderRedPacketCoverEditUI.N5(java.lang.String, int, dm.f, dm.g, boolean):int");
    }

    public final int N6() {
        return ((Number) ((n) this.f146404i).getValue()).intValue();
    }

    public final void O6() {
        String string = getResources().getString(R.string.f48592m23);
        o.f(string, "getString(...)");
        AppCompatActivity context = getContext();
        int i16 = c4.f198366n;
        b4 b4Var = new b4(context);
        b4Var.f198353c = string;
        b4Var.b(R.raw.icons_filled_info);
        b4Var.c();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.dlq;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        super.onBackPressed();
        m2.j("FinderRedPacketCoverEditUI", "onBackPressed", null);
        ((dz0.w6) ((f5) n0.c(f5.class))).Af(new n14());
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        setTheme(R.style.f49921m2);
        requestWindowFeature(1);
        super.onCreate(bundle);
        getWindow().setStatusBarColor(getResources().getColor(R.color.f35332c));
        String stringExtra = getIntent().getStringExtra("key_feed_video_path");
        if (stringExtra == null) {
            stringExtra = "";
        }
        this.f146400e = stringExtra;
        this.f146401f = getIntent().getLongExtra("key_feed_video_duration_ms", 0L);
        this.f146402g = getIntent().getIntExtra("key_duration_min_limit", 1) * 1000;
        this.f146403h = getIntent().getIntExtra("key_duration_max_limit", 3) * 1000;
        m2.j("FinderRedPacketCoverEditUI", "[initData] videoPath:" + this.f146400e + " videoDuration:" + this.f146401f + " durationMinLimit:" + this.f146402g + " durationMaxLimit:" + this.f146403h, null);
        View viewFindViewById = findViewById(R.id.qsj);
        if (viewFindViewById != null) {
            viewFindViewById.setOnClickListener(new i(this));
        }
        TextView textView = (TextView) findViewById(R.id.qsm);
        if (textView != null) {
            sj.a(textView);
        }
        FinderTouchEventLayout finderTouchEventLayout = (FinderTouchEventLayout) findViewById(R.id.qsn);
        int iN6 = (N6() * 1584) / 957;
        m2.j("FinderRedPacketCoverEditUI", "[initViews] with:" + N6() + " height:" + iN6, null);
        if (finderTouchEventLayout != null) {
            ViewGroup.LayoutParams layoutParams = finderTouchEventLayout.getLayoutParams();
            layoutParams.width = N6();
            layoutParams.height = iN6;
            finderTouchEventLayout.setLayoutParams(layoutParams);
        }
        finderTouchEventLayout.setEnableTouch(true);
        finderTouchEventLayout.setEnableScale(false);
        finderTouchEventLayout.setEnableOverScroll(false);
        finderTouchEventLayout.setOnScrollListener(new uh3.j(this));
        finderTouchEventLayout.setOutlineProvider(new uh3.k(this));
        finderTouchEventLayout.setClipToOutline(true);
        View viewFindViewById2 = findViewById(R.id.qsk);
        if (viewFindViewById2 != null) {
            viewFindViewById2.setOnClickListener(new uh3.l(this));
        }
        String path = this.f146400e;
        AppCompatActivity context = getContext();
        o.f(context, "getContext(...)");
        a aVar = new a(context);
        this.f146406n = aVar;
        aVar.setOnVideoSizeChange(m.f373019d);
        a aVar2 = this.f146406n;
        if (aVar2 != null) {
            aVar2.setOnProgressChange(new uh3.n(this));
        }
        a aVar3 = this.f146406n;
        if (aVar3 != null) {
            aVar3.setOnPreparedListener(new p(this, path));
        }
        FrameLayout.LayoutParams layoutParams2 = new FrameLayout.LayoutParams(N6(), (N6() * e.CTRL_INDEX) / 957);
        g gVar = this.f146405m;
        ((FrameLayout) ((n) gVar).getValue()).addView(this.f146406n, layoutParams2);
        ((FrameLayout) ((n) gVar).getValue()).requestLayout();
        a aVar4 = this.f146406n;
        if (aVar4 != null) {
            o.g(path, "path");
            q qVar = new q();
            char[] cArr = z2.f182641a;
            String strB = z2.b(path.getBytes());
            o.d(strB);
            o63.a aVar5 = new o63.a(strB, path);
            qVar.d(aVar5, ((na0.z) ((s) n0.c(s.class))).fa(qVar, aVar5, strB, strB));
            aVar4.a(qVar, aVar5);
            MMVideoFrameLayout.p(aVar4, true, 0, 0, 0, 0, null, 62, null);
            MMVideoFrameLayout.r(aVar4, null, 0L, 3, null);
        }
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_CENTER);
        FrameLayout.LayoutParams layoutParams3 = new FrameLayout.LayoutParams(N6(), ((N6() * com.tencent.mm.plugin.appbrand.jsapi.appdownload.q.CTRL_INDEX) / 957) + 1);
        layoutParams3.gravity = 80;
        ((FrameLayout) ((n) gVar).getValue()).addView(imageView, layoutParams3);
        p1 p1Var = p1.f319052a;
        fj0.d dVarE = p1Var.e();
        ((f5) n0.c(f5.class)).getClass();
        c cVarB = dVarE.b(new z3("https://res.wx.qq.com/t/fed_upload/def05e11-0a81-44c1-ac59-bc77ca3437d8/hb_bottom_opengray.png", f40.f119621e), p1Var.h(o1.f319037s));
        b bVar = b.f373001a;
        cVarB.getClass();
        cVarB.f247285d = bVar;
        cVarB.f247291j = uh3.c.f373003a;
        cVarB.f247290i = uh3.d.f373004a;
        cVarB.c(imageView);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        g0 g0Var;
        super.onDestroy();
        a aVar = this.f146406n;
        if (aVar != null) {
            aVar.t();
        }
        a aVar2 = this.f146406n;
        if (aVar2 != null) {
            aVar2.t();
            aVar2.getPlayer().release();
        }
        RecyclerThumbSeekBarExtend recyclerThumbSeekBarExtendM6 = M6();
        if (recyclerThumbSeekBarExtendM6 != null) {
            recyclerThumbSeekBarExtendM6.f140086e = -1;
            recyclerThumbSeekBarExtendM6.f140085d = null;
            recyclerThumbSeekBarExtendM6.f140099u.b();
            f0 f0Var = recyclerThumbSeekBarExtendM6.f140091m;
            if (f0Var != null && (g0Var = f0Var.f140210e) != null) {
                q3[] q3VarArr = g0Var.f140220c;
                if (!(q3VarArr.length == 0)) {
                    int length = q3VarArr.length;
                    for (int i16 = 0; i16 < length; i16++) {
                        q3 q3Var = q3VarArr[i16];
                        if (q3Var != null) {
                            q3Var.getSerial().f220771b.g();
                            q3VarArr[i16] = null;
                        }
                    }
                }
                f0 f0Var2 = recyclerThumbSeekBarExtendM6.f140091m;
                if (f0Var2 != null) {
                    f0Var2.f140210e = null;
                }
                recyclerThumbSeekBarExtendM6.f140091m = null;
            }
            FinderSliderSeekBar finderSliderSeekBar = recyclerThumbSeekBarExtendM6.f140095q;
            if (finderSliderSeekBar == null) {
                o.o("innerSeekBar");
                throw null;
            }
            finderSliderSeekBar.d();
        }
        k kVar = this.f146408p;
        if (kVar != null) {
            kVar.destroy();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        super.onPause();
        a aVar = this.f146406n;
        if (aVar != null) {
            aVar.q();
        }
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        a aVar = this.f146406n;
        if (aVar != null) {
            MMVideoFrameLayout.r(aVar, null, 0L, 3, null);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, y45.u2
    public void onSwipeBack() {
        super.onSwipeBack();
        m2.j("FinderRedPacketCoverEditUI", "onSwipeBack", null);
        ((dz0.w6) ((f5) n0.c(f5.class))).Af(new n14());
    }

    @Override // dm.j
    public byte[] w(String str, byte[] bArr) {
        return null;
    }
}
