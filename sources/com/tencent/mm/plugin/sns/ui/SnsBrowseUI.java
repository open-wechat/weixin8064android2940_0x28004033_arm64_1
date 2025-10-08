package com.tencent.mm.plugin.sns.ui;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewStub;
import android.widget.ImageView;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.GalleryPhotoInfoEvent;
import com.tencent.mm.plugin.scanner.MultiCodeMaskView;
import com.tencent.mm.plugin.sns.storage.SnsInfo;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.base.MMViewPager;
import java.util.ArrayList;
import java.util.Collections;

@tw4.a(3)
@p55.d(0)
/* loaded from: classes4.dex */
public class SnsBrowseUI extends SnsBaseGalleryUI {
    public static final /* synthetic */ int J1 = 0;
    public String S;
    public String T;

    /* renamed from: p0 */
    public com.tencent.mm.pluginsdk.model.n3 f157076p0;

    /* renamed from: q1 */
    public ImageView f157078q1;

    /* renamed from: r1 */
    public Rect f157079r1;

    /* renamed from: s1 */
    public View f157080s1;

    /* renamed from: t1 */
    public com.tencent.mm.ui.tools.n3 f157081t1;

    /* renamed from: w1 */
    public Bundle f157084w1;

    /* renamed from: x0 */
    public int f157085x0;

    /* renamed from: y0 */
    public int f157087y0;

    /* renamed from: z1 */
    public Intent f157089z1;
    public int U = 0;
    public int V = 0;
    public boolean W = false;
    public boolean X = false;
    public boolean Y = false;
    public boolean Z = false;

    /* renamed from: l1 */
    public int f157075l1 = 0;

    /* renamed from: p1 */
    public int f157077p1 = 0;

    /* renamed from: u1 */
    public final com.tencent.mm.sdk.platformtools.q3 f157082u1 = new com.tencent.mm.sdk.platformtools.q3();

    /* renamed from: v1 */
    public int f157083v1 = 0;

    /* renamed from: x1 */
    public int f157086x1 = 0;

    /* renamed from: y1 */
    public boolean f157088y1 = false;
    public boolean A1 = false;
    public long B1 = 0;
    public boolean C1 = false;
    public boolean D1 = false;
    public float E1 = 1.0f;
    public int F1 = 0;
    public int G1 = 0;
    public boolean H1 = false;
    public final com.tencent.mm.modelbase.u0 I1 = new ze(this);

    public static /* synthetic */ float g7(SnsBrowseUI snsBrowseUI) {
        SnsMethodCalculate.markStartTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        float f16 = snsBrowseUI.E1;
        SnsMethodCalculate.markEndTimeMs("access$1600", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return f16;
    }

    public static /* synthetic */ int h7(SnsBrowseUI snsBrowseUI) {
        SnsMethodCalculate.markStartTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        int i16 = snsBrowseUI.f157077p1;
        SnsMethodCalculate.markEndTimeMs("access$200", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return i16;
    }

    public static void l7(Context context, Intent intent, View view) {
        SnsMethodCalculate.markStartTimeMs("startActivity", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markStartTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        intent.setClass(context, SnsBrowseUI.class);
        SnsMethodCalculate.markEndTimeMs("prepare", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        ArrayList arrayList = new ArrayList();
        arrayList.add(intent);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsBrowseUI", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "com/tencent/mm/plugin/sns/ui/SnsBrowseUI", "startActivity", "(Landroid/content/Context;Landroid/content/Intent;Landroid/view/View;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        if (context instanceof Activity) {
            ((Activity) context).overridePendingTransition(0, 0);
        }
        SnsMethodCalculate.markEndTimeMs("startActivity", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void A1(String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        this.U = i16;
        this.F1 = 0;
        this.G1 = 0;
        if (this.f157086x1 == 2) {
            SnsInfo snsInfoB = com.tencent.mm.plugin.sns.storage.g1.b(str);
            com.tencent.mm.plugin.sns.statistics.l0 l0Var = com.tencent.mm.plugin.sns.statistics.l0.f155111l0;
            l0Var.b(snsInfoB, i16);
            l0Var.t(snsInfoB, i16);
        }
        SnsMethodCalculate.markEndTimeMs("onSelectedId", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void B0() {
        SnsMethodCalculate.markStartTimeMs("toggleTitleBar", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("toggleTitleBar", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public int V6() {
        SnsMethodCalculate.markStartTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("getImageOCRScene", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return 3;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public int W6() {
        SnsMethodCalculate.markStartTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("getTranslationScene", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return 3;
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI
    public boolean Y6() {
        SnsMethodCalculate.markStartTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("isTranslationImgEnable", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent keyEvent) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (keyEvent.getKeyCode() != 4 || keyEvent.getAction() != 0) {
            boolean zDispatchKeyEvent = super.dispatchKeyEvent(keyEvent);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            return zDispatchKeyEvent;
        }
        MultiCodeMaskView multiCodeMaskView = this.f157066u;
        if (multiCodeMaskView != null && multiCodeMaskView.getVisibility() == 0) {
            SnsInfoFlip snsInfoFlip = this.f157061p;
            this.f157066u.d(snsInfoFlip != null ? snsInfoFlip.H.longValue() : 0L, false);
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
            return true;
        }
        this.f157089z1 = new Intent();
        O6();
        k7();
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        SnsMethodCalculate.markStartTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (this.B1 != 0 && !this.C1) {
            if (this.f157089z1 == null) {
                this.f157089z1 = new Intent();
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "finish: set access back", null);
            this.f157089z1.putExtra("result_forbid_access", this.A1);
            this.f157089z1.putExtra("result_access_sns_id", this.B1);
        }
        Intent intent = this.f157089z1;
        if (intent != null) {
            setResult(-1, intent);
        }
        super.finish();
        SnsMethodCalculate.markEndTimeMs("finish", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        return R.layout.cqv;
    }

    public final void i7() {
        ViewStub viewStub;
        SnsMethodCalculate.markStartTimeMs("checkShowForbidAccessLayout", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (this.A1 && (viewStub = (ViewStub) findViewById(R.id.gce)) != null) {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "checkShowForbidAccessLayout: show Not Access Layout!", null);
            viewStub.inflate();
            this.A1 = true;
        }
        SnsMethodCalculate.markEndTimeMs("checkShowForbidAccessLayout", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:265:0x02ec  */
    /* JADX WARN: Removed duplicated region for block: B:266:0x02fb  */
    /* JADX WARN: Removed duplicated region for block: B:269:0x030f  */
    /* JADX WARN: Removed duplicated region for block: B:277:0x0342  */
    /* JADX WARN: Removed duplicated region for block: B:278:0x0346  */
    /* JADX WARN: Removed duplicated region for block: B:289:0x03ae  */
    /* JADX WARN: Removed duplicated region for block: B:291:0x03d7  */
    @Override // com.tencent.mm.ui.MMActivity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void initView() {
        /*
            Method dump skipped, instructions count: 1316
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsBrowseUI.initView():void");
    }

    public final void j7(int i16) {
        SnsMethodCalculate.markStartTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        GalleryPhotoInfoEvent galleryPhotoInfoEvent = new GalleryPhotoInfoEvent();
        int currentItem = this.f157061p.getGallery().getCurrentItem();
        dl.he heVar = galleryPhotoInfoEvent.f51700g;
        heVar.f213027b = currentItem;
        heVar.f213026a = this.V;
        heVar.f213030e = i16;
        galleryPhotoInfoEvent.e();
        SnsMethodCalculate.markEndTimeMs("publishExitStatus", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public void k7() {
        BitmapFactory.Options optionsJ0;
        SnsMethodCalculate.markStartTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (this.f157079r1 == null) {
            this.f157079r1 = new Rect();
        }
        View view = this.f157080s1;
        if (view != null && view.getVisibility() == 0) {
            View view2 = this.f157080s1;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view2, arrayList.toArray(), "com/tencent/mm/plugin/sns/ui/SnsBrowseUI", "runExitAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view2.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view2, "com/tencent/mm/plugin/sns/ui/SnsBrowseUI", "runExitAnimation", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (!this.X && !TextUtils.isEmpty(this.S)) {
            GalleryPhotoInfoEvent galleryPhotoInfoEvent = new GalleryPhotoInfoEvent();
            int currentItem = this.f157061p.getGallery().getCurrentItem();
            dl.he heVar = galleryPhotoInfoEvent.f51700g;
            heVar.f213027b = currentItem;
            heVar.f213026a = this.V;
            heVar.f213029d = this.S;
            galleryPhotoInfoEvent.e();
            Rect rect = this.f157079r1;
            dl.ie ieVar = galleryPhotoInfoEvent.f51701h;
            int i16 = ieVar.f213147a;
            rect.left = i16;
            int i17 = ieVar.f213148b;
            rect.top = i17;
            rect.right = ieVar.f213149c + i16;
            rect.bottom = ieVar.f213150d + i17;
        }
        this.f157085x0 = this.f157061p.getWidth();
        this.f157087y0 = this.f157061p.getHeight();
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.Q();
        }
        String strL = com.tencent.mm.plugin.sns.model.i1.l(this.f157061p.getCntMedia());
        if (strL != null && (optionsJ0 = com.tencent.mm.sdk.platformtools.x.j0(strL)) != null) {
            int i18 = (int) ((this.f157085x0 / optionsJ0.outWidth) * optionsJ0.outHeight);
            this.f157087y0 = i18;
            if (i18 > this.f157061p.getHeight()) {
                if (this.f157087y0 < this.f157061p.getHeight() * 2.5d) {
                    this.f157083v1 = this.f157087y0 - this.f157061p.getHeight();
                    if (this.f157061p.getCount() == 1) {
                        int height = (this.f157061p.getHeight() * this.f157079r1.height()) / this.f157087y0;
                        Rect rect2 = this.f157079r1;
                        rect2.bottom = rect2.top + height;
                        this.f157083v1 = 0;
                    }
                }
                this.f157087y0 = this.f157061p.getHeight();
            }
        }
        com.tencent.mm.ui.tools.n3 n3Var = this.f157081t1;
        int i19 = this.f157085x0;
        int i26 = this.f157087y0;
        n3Var.f197277f = i19;
        n3Var.f197278g = i26;
        Rect rect3 = this.f157079r1;
        n3Var.e(rect3.left, rect3.top, rect3.width(), this.f157079r1.height());
        View currentImageView = this.f157061p.getCurrentImageView();
        MMViewPager gallery = this.f157061p.getGallery();
        View selectedView = gallery.getSelectedView();
        float fWidth = (this.f157079r1.width() * 1.0f) / gallery.getWidth();
        float f16 = 1.0f - fWidth;
        int height2 = (int) ((this.f157079r1.top - ((gallery.getHeight() * f16) / 2.0f)) - (((gallery.getHeight() - gallery.getWidth()) * fWidth) / 2.0f));
        int width = (int) (this.f157079r1.left - ((gallery.getWidth() * f16) / 2.0f));
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "runExitAnimation useFixAnimation:%b zoomScale:%f rect:%s gallery width:%d height:%d topOffset:%d  leftOffset:%d", Boolean.valueOf(this.D1), Float.valueOf(fWidth), this.f157079r1, Integer.valueOf(gallery.getWidth()), Integer.valueOf(gallery.getHeight()), Integer.valueOf(height2), Integer.valueOf(width));
        if (this.D1 && (currentImageView instanceof tw4.f0)) {
            ((tw4.f0) currentImageView).setAnimationScale(fWidth);
        } else {
            float f17 = this.E1;
            if (f17 != 1.0d) {
                this.f157081t1.f197285n = 1.0f / f17;
                if (this.F1 != 0 || this.G1 != 0) {
                    int width2 = ((int) ((this.f157061p.getWidth() / 2) * (1.0f - this.E1))) + this.F1;
                    int height3 = (int) (((this.f157061p.getHeight() / 2) + this.G1) - ((this.f157087y0 / 2) * this.E1));
                    com.tencent.mm.ui.tools.n3 n3Var2 = this.f157081t1;
                    n3Var2.f197286o = width2;
                    n3Var2.f197287p = height3;
                }
            }
        }
        com.tencent.mm.ui.tools.n3 n3Var3 = this.f157081t1;
        n3Var3.f197289r = this.f157083v1;
        n3Var3.d(selectedView, this.f157078q1, this.D1, new xe(this, currentImageView, selectedView, width, height2, fWidth), new com.tencent.mm.ui.tools.g3(this) { // from class: com.tencent.mm.plugin.sns.ui.SnsBrowseUI$$c
        });
        SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.plugin.sns.ui.m4
    public void o3(boolean z16, String str, int i16) {
        SnsMethodCalculate.markStartTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "[notifyData] opType:%s reset:%s localId;%s", Integer.valueOf(i16), Boolean.valueOf(z16), str);
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            if (z16) {
                snsInfoFlip.Y(true);
            } else {
                snsInfoFlip.U();
            }
        }
        SnsMethodCalculate.markEndTimeMs("notifyData", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        SnsMethodCalculate.markStartTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "onActivityResult requestCode:" + i16, null);
        super.onActivityResult(i16, i17, intent);
        if (i17 != -1) {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        } else {
            SnsMethodCalculate.markEndTimeMs("onActivityResult", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        }
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.SnsPopMediasUI", "onCreate: ", null);
        com.tencent.mm.ui.oj.r0(this);
        super.onCreate(bundle);
        rg0.j1.i();
        rg0.j1.n().f345592b.a(210, this.I1);
        this.A1 = getIntent().getBooleanExtra("k_forbid_access", false);
        this.B1 = getIntent().getLongExtra("k_feedid_need_check_forbid_access", 0L);
        i7();
        hideTitleView();
        com.tencent.mm.ui.oj.r0(this);
        getIntent().setExtrasClassLoader(getClass().getClassLoader());
        getWindow().setFlags(134218752, 134218752);
        getWindow().addFlags(67108864);
        setLightNavigationbarIcon();
        initView();
        this.f157084w1 = bundle;
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    /* JADX WARN: Removed duplicated region for block: B:129:0x024f  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x010d  */
    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void onDestroy() {
        /*
            Method dump skipped, instructions count: 647
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.sns.ui.SnsBrowseUI.onDestroy():void");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onPause() {
        SnsMethodCalculate.markStartTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.X();
        }
        super.onPause();
        if (this.H1) {
            this.H1 = false;
            j7(2);
        }
        ji1.h0.b();
        SnsMethodCalculate.markEndTimeMs("onPause", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.plugin.sns.ui.SnsBaseGalleryUI, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        SnsMethodCalculate.markStartTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        super.onResume();
        SnsInfoFlip snsInfoFlip = this.f157061p;
        if (snsInfoFlip != null) {
            snsInfoFlip.Y(false);
        }
        ji1.h0.a(true, true, true);
        SnsMethodCalculate.markEndTimeMs("onResume", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, android.app.Activity
    public void onStart() {
        SnsMethodCalculate.markStartTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        Bundle bundle = this.f157084w1;
        SnsMethodCalculate.markStartTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        if (this.Z) {
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        } else {
            this.Z = true;
            Rect rect = (Rect) getIntent().getParcelableExtra("sns_gallery_thumb_location");
            this.f157079r1 = rect;
            if (rect == null) {
                this.f157079r1 = new Rect();
            }
            com.tencent.mm.ui.tools.n3 n3Var = this.f157081t1;
            Rect rect2 = this.f157079r1;
            n3Var.e(rect2.left, rect2.top, rect2.width(), this.f157079r1.height());
            if (bundle == null) {
                this.f157061p.getViewTreeObserver().addOnPreDrawListener(new ue(this));
            }
            SnsMethodCalculate.markEndTimeMs("handleAnimation", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
        }
        super.onStart();
        SnsMethodCalculate.markEndTimeMs("onStart", "com.tencent.mm.plugin.sns.ui.SnsBrowseUI");
    }
}
