package com.tencent.mm.plugin.finder.feed.ui;

import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import com.tencent.mm.R;
import com.tencent.mm.autogen.events.MusicPostSelectEvent;
import com.tencent.mm.ui.vas.VASActivity;
import kotlin.Metadata;

@tw4.a(7)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/finder/feed/ui/SelectLocalFileRouterUI;", "Lcom/tencent/mm/ui/vas/VASActivity;", "<init>", "()V", "plugin-finder_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes7.dex */
public final class SelectLocalFileRouterUI extends VASActivity {

    /* renamed from: q, reason: collision with root package name */
    public static final /* synthetic */ int f103903q = 0;

    /* renamed from: e, reason: collision with root package name */
    public com.tencent.mm.ui.widget.dialog.r3 f103904e;

    /* renamed from: i, reason: collision with root package name */
    public long f103908i;

    /* renamed from: m, reason: collision with root package name */
    public long f103909m;

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f103905f = oh5.h.a(new no(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f103906g = oh5.h.a(new lo(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f103907h = oh5.h.a(new mo(this));

    /* renamed from: n, reason: collision with root package name */
    public final oh5.g f103910n = oh5.h.a(new ho(this));

    /* renamed from: o, reason: collision with root package name */
    public String f103911o = "";

    /* renamed from: p, reason: collision with root package name */
    public String f103912p = "";

    public final void L6(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "checkStartUpload filePath null", null);
            return;
        }
        try {
            if (N6() <= 0 && M6() <= 0) {
                Q6(str);
                return;
            }
            fo.d dVar = new fo.d();
            dVar.setDataSource(str);
            this.f103908i = com.tencent.mm.sdk.platformtools.x8.U(dVar.extractMetadata(9), 0L);
            this.f103909m = com.tencent.mm.vfs.w6.l(str);
            com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "checkStartUpload: outputDuration=" + this.f103908i + ", miniDuration=" + N6() + ", maxFileSize=" + M6() + ", currentFileSize=" + this.f103909m, null);
            long j16 = this.f103908i;
            boolean z16 = true;
            boolean z17 = j16 <= 0 || j16 >= N6();
            boolean z18 = M6() <= 0 || this.f103909m <= ((long) M6());
            if (z17 && z18) {
                Q6(str);
                return;
            }
            if (!z17) {
                tw4.u7.makeText(this, getResources().getString(R.string.eq6, Long.valueOf(N6() / 1000)), 0).show();
                P6(-10001);
                return;
            }
            oh5.g gVar = this.f103907h;
            String str2 = (String) ((oh5.n) gVar).getValue();
            if (str2 != null && !wk5.n0.K(str2)) {
                z16 = false;
            }
            tw4.u7.makeText(this, !z16 ? (String) ((oh5.n) gVar).getValue() : getResources().getString(R.string.eq7), 0).show();
            P6(-10003);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.n("FinderSelectLocalFileUI", th6, "MetaDataRetriever failed, filePath=".concat(str), new Object[0]);
            P6(-101);
        }
    }

    public final int M6() {
        return ((Number) ((oh5.n) this.f103906g).getValue()).intValue();
    }

    public final long N6() {
        return ((Number) ((oh5.n) this.f103905f).getValue()).longValue();
    }

    public final void O6(Uri uri) {
        if (!com.tencent.mm.sdk.platformtools.x8.W0(uri)) {
            P6(-201);
            com.tencent.mm.sdk.platformtools.m2.e("FinderSelectLocalFileUI", "onActivityResult fail uri not safe", null);
            return;
        }
        String string = uri.toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        boolean zK = com.tencent.mm.vfs.w6.k(string);
        if (zK) {
            L6(string);
        } else {
            P6(-201);
        }
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "onActivityResult: exists=" + zK + ", uri=" + uri + ", path=" + string, null);
    }

    public final void P6(int i16) {
        MusicPostSelectEvent musicPostSelectEvent = new MusicPostSelectEvent();
        dl.jk jkVar = musicPostSelectEvent.f51858g;
        jkVar.f213282a = "";
        jkVar.f213284c = false;
        jkVar.f213285d = i16;
        musicPostSelectEvent.e();
        finish();
    }

    public final void Q6(String str) {
        if (str == null) {
            com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "startUpload filePath null", null);
            return;
        }
        com.tencent.mm.ui.widget.dialog.r3 r3Var = this.f103904e;
        if (r3Var != null) {
            r3Var.dismiss();
        }
        this.f103904e = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f46576zq), true, false, ro.f104705d);
        if (!com.tencent.mm.vfs.w6.k(str)) {
            com.tencent.mm.sdk.platformtools.m2.e("FinderSelectLocalFileUI", "uploadAudioTrack: audio track " + str + " is not file", null);
        }
        ah0.v.J(null, new so(str, this));
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return -1;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        Uri data;
        super.onActivityResult(i16, i17, intent);
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "onActivityResult: requestCode=" + i16 + ", resultCode=" + i17, null);
        if (i16 != 88889 || i17 != -1) {
            if (i16 == 88889) {
                MusicPostSelectEvent musicPostSelectEvent = new MusicPostSelectEvent();
                dl.jk jkVar = musicPostSelectEvent.f51858g;
                jkVar.f213282a = "";
                jkVar.f213284c = true;
                musicPostSelectEvent.e();
                finish();
                return;
            }
            return;
        }
        if (intent == null || (data = intent.getData()) == null) {
            return;
        }
        boolean zE1 = com.tencent.mm.sdk.platformtools.x8.e1(getContext(), data);
        ((g70.f) ((h70.j) bv4.n0.c(h70.j.class))).getClass();
        boolean zH = pp4.u.h(getContext(), "android.permission.READ_EXTERNAL_STORAGE");
        com.tencent.mm.sdk.platformtools.m2.j("FinderSelectLocalFileUI", "onActivityResult: needRequestPermission=" + zE1 + " hasStoragePermission " + zH, null);
        if (!zE1 || zH) {
            O6(data);
            return;
        }
        h70.j jVar = (h70.j) bv4.n0.c(h70.j.class);
        String string = getString(R.string.hht);
        String string2 = getString(R.string.f0k);
        String string3 = getString(R.string.f0k);
        ((g70.f) jVar).getClass();
        pp4.u.k(getContext(), 0, new qo(this, data), new String[]{"android.permission.READ_EXTERNAL_STORAGE"}, string, string2, string3, null);
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) throws ClassNotFoundException {
        boolean z16 = true;
        supportRequestWindowFeature(1);
        setTheme(R.style.f49893la);
        s35.n.e(getWindow());
        super.onCreate(bundle);
        if (getIntent().getIntExtra("PICKER_TYPE", 1) != 1) {
            Intent intent = new Intent("android.intent.action.GET_CONTENT");
            intent.setType("audio/*");
            intent.addCategory("android.intent.category.OPENABLE");
            startActivityForResult(intent, 88889);
            return;
        }
        String stringExtra = getIntent().getStringExtra("PICKER_FILE_TYPE");
        if (stringExtra == null || wk5.n0.K(stringExtra)) {
            stringExtra = "file";
        }
        String str = stringExtra;
        String stringExtra2 = getIntent().getStringExtra("PICKER_FILE_EXTENSION");
        if (stringExtra2 != null && !wk5.n0.K(stringExtra2)) {
            z16 = false;
        }
        if (z16) {
            stringExtra2 = "[mp3]";
        }
        ((do1.d) ((ln.k) bv4.n0.c(ln.k.class))).da(getContext(), str, 1, stringExtra2, new jo(this));
    }
}
