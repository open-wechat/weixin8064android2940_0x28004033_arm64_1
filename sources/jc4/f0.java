package jc4;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.View;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.modelcontrol.VideoTransPara;
import com.tencent.mm.plugin.recordvideo.jumper.CaptureDataManager$CaptureVideoNormalModel;
import com.tencent.mm.plugin.recordvideo.jumper.RecordConfigProvider;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.r4;
import com.tencent.mm.ui.widget.loading.MMProgressLoading;
import com.tencent.mm.vfs.w6;
import java.util.ArrayList;
import ki3.r2;
import kotlinx.coroutines.o2;
import kotlinx.coroutines.q2;
import kotlinx.coroutines.r3;
import kotlinx.coroutines.x0;
import kotlinx.coroutines.y0;
import wk5.n0;

/* loaded from: classes13.dex */
public final class f0 implements r2 {
    public di5.p A;
    public boolean B;
    public final ArrayList C;
    public String D;
    public String E;

    /* renamed from: d, reason: collision with root package name */
    public final Context f279167d;

    /* renamed from: e, reason: collision with root package name */
    public final ui3.z f279168e;

    /* renamed from: f, reason: collision with root package name */
    public fn0.b f279169f;

    /* renamed from: g, reason: collision with root package name */
    public RecordConfigProvider f279170g;

    /* renamed from: h, reason: collision with root package name */
    public cj3.f f279171h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f279172i;

    /* renamed from: m, reason: collision with root package name */
    public ei3.s f279173m;

    /* renamed from: n, reason: collision with root package name */
    public ei3.r f279174n;

    /* renamed from: o, reason: collision with root package name */
    public String f279175o;

    /* renamed from: p, reason: collision with root package name */
    public VideoTransPara f279176p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f279177q;

    /* renamed from: r, reason: collision with root package name */
    public boolean f279178r;

    /* renamed from: s, reason: collision with root package name */
    public final x0 f279179s;

    /* renamed from: t, reason: collision with root package name */
    public q2 f279180t;

    /* renamed from: u, reason: collision with root package name */
    public qr4.c f279181u;

    /* renamed from: v, reason: collision with root package name */
    public String f279182v;

    /* renamed from: w, reason: collision with root package name */
    public View f279183w;

    /* renamed from: x, reason: collision with root package name */
    public MMProgressLoading f279184x;

    /* renamed from: y, reason: collision with root package name */
    public TextView f279185y;

    /* renamed from: z, reason: collision with root package name */
    public boolean f279186z;

    public f0(Context context, ui3.z zVar) {
        kotlin.jvm.internal.o.g(context, "context");
        this.f279167d = context;
        this.f279168e = zVar;
        this.f279172i = true;
        this.f279174n = new ei3.r(0, 0, 0, 0, 0, 0, 0, 0, false, false, 0, 0, 0, 0, 16383, null);
        this.f279175o = "";
        this.f279179s = y0.i(y0.b(), r3.a(null, 1, null));
        this.f279182v = "";
        this.C = new ArrayList();
        this.D = "";
        this.E = "";
    }

    public final void a(boolean z16) {
        if (z16) {
            ArrayList arrayList = this.C;
            RecordConfigProvider recordConfigProvider = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            arrayList.add(recordConfigProvider.B);
            RecordConfigProvider recordConfigProvider2 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            arrayList.add(recordConfigProvider2.C);
        }
        RecordConfigProvider recordConfigProvider3 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider3);
        recordConfigProvider3.B = "";
        RecordConfigProvider recordConfigProvider4 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider4);
        recordConfigProvider4.C = "";
        kk3.c0 c0Var = kk3.c0.f290904a;
        RecordConfigProvider recordConfigProvider5 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider5);
        c0Var.c(recordConfigProvider5);
        StringBuilder sb6 = new StringBuilder("changeOutputPath >> ");
        RecordConfigProvider recordConfigProvider6 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider6);
        sb6.append(recordConfigProvider6.C);
        sb6.append(' ');
        RecordConfigProvider recordConfigProvider7 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider7);
        sb6.append(recordConfigProvider7.B);
        m2.j("MicroMsg.VideoCompositionRemuxPlugin", sb6.toString(), null);
    }

    public final void b(CaptureDataManager$CaptureVideoNormalModel captureDataManager$CaptureVideoNormalModel) {
        if (this.f279186z) {
            StringBuilder sb6 = new StringBuilder("copyMuxResultPath >> configThumbPath: ");
            sb6.append(this.D);
            sb6.append(" configVideoPath: ");
            sb6.append(this.E);
            sb6.append(", currentProviderThumbPath: ");
            RecordConfigProvider recordConfigProvider = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            sb6.append(recordConfigProvider.C);
            sb6.append(" currentProviderVideoPath: ");
            RecordConfigProvider recordConfigProvider2 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            sb6.append(recordConfigProvider2.B);
            m2.j("MicroMsg.VideoCompositionRemuxPlugin", sb6.toString(), null);
            boolean z16 = this.D.length() > 0;
            ArrayList arrayList = this.C;
            if (z16) {
                RecordConfigProvider recordConfigProvider3 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider3);
                w6.c(recordConfigProvider3.C, this.D);
                RecordConfigProvider recordConfigProvider4 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider4);
                arrayList.add(recordConfigProvider4.C);
                RecordConfigProvider recordConfigProvider5 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider5);
                String str = this.D;
                recordConfigProvider5.C = str;
                captureDataManager$CaptureVideoNormalModel.f146448f = str;
            }
            if (this.E.length() > 0) {
                RecordConfigProvider recordConfigProvider6 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider6);
                w6.c(recordConfigProvider6.B, this.E);
                RecordConfigProvider recordConfigProvider7 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider7);
                arrayList.add(recordConfigProvider7.B);
                RecordConfigProvider recordConfigProvider8 = this.f279170g;
                kotlin.jvm.internal.o.d(recordConfigProvider8);
                String str2 = this.E;
                recordConfigProvider8.B = str2;
                captureDataManager$CaptureVideoNormalModel.f146447e = str2;
            }
        }
        yi3.d dVar = yi3.d.f437062a;
        RecordConfigProvider recordConfigProvider9 = this.f279170g;
        String str3 = recordConfigProvider9 != null ? recordConfigProvider9.B : null;
        if (str3 == null) {
            str3 = "";
        }
        yi3.d.f437067f = dVar.c(str3);
        r4.G().putBoolean("mediacodec_create_error", false);
        gi3.e.f247261c.a(this.f279167d, captureDataManager$CaptureVideoNormalModel);
    }

    public final CaptureDataManager$CaptureVideoNormalModel c() {
        String str;
        RecordConfigProvider recordConfigProvider = this.f279170g;
        if (recordConfigProvider == null) {
            return null;
        }
        fn0.b bVar = this.f279169f;
        boolean z16 = bVar != null && bVar.f231925c;
        y yVar = y.f279247a;
        if (z16) {
            int i16 = recordConfigProvider.F;
            if (i16 == 2) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 135L, 1L, false);
            } else if (i16 == 1) {
                com.tencent.mm.plugin.report.service.g0.INSTANCE.idkeyStat(985L, 136L, 1L, false);
            }
            kk3.c0.f290904a.s(this.f279170g, true);
            String outputVideoPath = recordConfigProvider.B;
            kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
            String thumbPath = recordConfigProvider.C;
            kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
            yVar.a(outputVideoPath, thumbPath, recordConfigProvider.f146462n.f66766t);
            String outputVideoPath2 = recordConfigProvider.B;
            kotlin.jvm.internal.o.f(outputVideoPath2, "outputVideoPath");
            yVar.b(outputVideoPath2);
            fn0.b bVar2 = this.f279169f;
            if (bVar2 != null) {
                gi3.e eVar = gi3.e.f247261c;
                eVar.f247263b.putBoolean("key_is_capture_video", bVar2.f231925c);
                Bundle bundle = eVar.f247263b;
                ArrayList arrayList = bVar2.f231933k;
                bundle.putBoolean("key_is_photo_video", !(arrayList == null || arrayList.isEmpty()));
            }
            Boolean bool = Boolean.TRUE;
            String str2 = recordConfigProvider.B;
            String str3 = recordConfigProvider.C;
            kotlin.jvm.internal.o.d(this.f279173m);
            kotlin.jvm.internal.o.d(this.f279173m);
            return new CaptureDataManager$CaptureVideoNormalModel(bool, str2, str3, Long.valueOf(r1.f221684g - r3.f221683f), Boolean.FALSE, yi3.h.f437076a.l());
        }
        if (recordConfigProvider != null && (str = recordConfigProvider.B) != null && !w6.k(w6.s(str))) {
            m2.s("MicroMsg.VideoCompositionRemuxPlugin", "output parent dir is no exist >> make result " + w6.v(w6.s(str)), null);
        }
        fn0.b bVar3 = this.f279169f;
        kotlin.jvm.internal.o.d(bVar3);
        String str4 = bVar3.f231923a;
        String thumbPath2 = recordConfigProvider.C;
        kotlin.jvm.internal.o.f(thumbPath2, "thumbPath");
        yVar.a(str4, thumbPath2, recordConfigProvider.f146462n.f66766t);
        fn0.b bVar4 = this.f279169f;
        kotlin.jvm.internal.o.d(bVar4);
        String str5 = bVar4.f231923a;
        RecordConfigProvider recordConfigProvider2 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider2);
        long jD = w6.d(str5, recordConfigProvider2.B, false);
        m2.j("MicroMsg.VideoCompositionRemuxPlugin", "handleNoNeedRemuxVideoFile >> copy result " + jD, null);
        if (jD >= 0) {
            RecordConfigProvider recordConfigProvider3 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider3);
            String outputVideoPath3 = recordConfigProvider3.B;
            kotlin.jvm.internal.o.f(outputVideoPath3, "outputVideoPath");
            yVar.b(outputVideoPath3);
        }
        fn0.b bVar5 = this.f279169f;
        if (bVar5 != null) {
            gi3.e eVar2 = gi3.e.f247261c;
            eVar2.f247263b.putBoolean("key_is_capture_video", bVar5.f231925c);
            Bundle bundle2 = eVar2.f247263b;
            ArrayList arrayList2 = bVar5.f231933k;
            bundle2.putBoolean("key_is_photo_video", !(arrayList2 == null || arrayList2.isEmpty()));
        }
        Boolean bool2 = Boolean.TRUE;
        RecordConfigProvider recordConfigProvider4 = this.f279170g;
        kotlin.jvm.internal.o.d(recordConfigProvider4);
        String str6 = recordConfigProvider4.B;
        String str7 = recordConfigProvider.C;
        kotlin.jvm.internal.o.d(this.f279173m);
        kotlin.jvm.internal.o.d(this.f279173m);
        return new CaptureDataManager$CaptureVideoNormalModel(bool2, str6, str7, Long.valueOf(r1.f221684g - r3.f221683f), Boolean.FALSE, yi3.h.f437076a.l());
    }

    public final void d(fn0.b info, RecordConfigProvider configProvider) {
        kotlin.jvm.internal.o.g(info, "info");
        kotlin.jvm.internal.o.g(configProvider, "configProvider");
        this.f279169f = info;
        this.f279170g = configProvider;
        this.f279176p = configProvider.f146462n;
        yi3.h hVar = yi3.h.f437076a;
        hVar.n("KEY_IS_CAPUTRE_BOOLEAN", Boolean.valueOf(info.f231925c));
        if (info.f231925c) {
            hVar.n("KEY_CAPUTRE_VIDEO_PATH_STRING", info.d());
            hVar.n("KEY_CAPUTRE_THUMB_PATH_STRING", info.a() ? info.f231924b : info.f231929g);
        }
        boolean z16 = configProvider.M.getBoolean("key_edit_video_remux_show_progress", false);
        this.f279186z = z16;
        if (z16) {
            Context context = this.f279167d;
            kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
            Activity activity = (Activity) context;
            this.f279183w = activity.findViewById(R.id.f40761r60);
            this.f279184x = (MMProgressLoading) activity.findViewById(R.id.r79);
            this.f279185y = (TextView) activity.findViewById(R.id.r8g);
            View view = this.f279183w;
            if (view != null) {
                view.setOnClickListener(z.f279248d);
            }
            TextView textView = this.f279185y;
            if (textView != null) {
                textView.setOnClickListener(new a0(this));
            }
            this.A = new c0(this);
            StringBuilder sb6 = new StringBuilder("dealFilePath videoPath: ");
            RecordConfigProvider recordConfigProvider = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider);
            sb6.append(recordConfigProvider.B);
            sb6.append(" thumbPath: ");
            RecordConfigProvider recordConfigProvider2 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider2);
            sb6.append(recordConfigProvider2.C);
            m2.j("MicroMsg.VideoCompositionRemuxPlugin", sb6.toString(), null);
            RecordConfigProvider recordConfigProvider3 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider3);
            String thumbPath = recordConfigProvider3.C;
            kotlin.jvm.internal.o.f(thumbPath, "thumbPath");
            this.D = thumbPath;
            RecordConfigProvider recordConfigProvider4 = this.f279170g;
            kotlin.jvm.internal.o.d(recordConfigProvider4);
            String outputVideoPath = recordConfigProvider4.B;
            kotlin.jvm.internal.o.f(outputVideoPath, "outputVideoPath");
            this.E = outputVideoPath;
            a(false);
        }
    }

    public final void e(int i16) {
        Context context = this.f279167d;
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).setResult(i16);
        kotlin.jvm.internal.o.e(context, "null cannot be cast to non-null type android.app.Activity");
        ((Activity) context).finish();
    }

    public final void f(ei3.s editConfig, x mediaModel) {
        boolean z16;
        kotlin.jvm.internal.o.g(editConfig, "editConfig");
        kotlin.jvm.internal.o.g(mediaModel, "mediaModel");
        if (this.f279172i) {
            this.f279172i = false;
            z16 = false;
        } else {
            z16 = true;
        }
        if (z16) {
            m2.j("MicroMsg.VideoCompositionRemuxPlugin", "isRepeat to return", null);
            return;
        }
        this.B = false;
        q2 q2Var = this.f279180t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        this.f279180t = kotlinx.coroutines.l.d(this.f279179s, null, null, new e0(this, editConfig, mediaModel, null), 3, null);
    }

    @Override // ki3.r2
    public void release() {
        q2 q2Var = this.f279180t;
        if (q2Var != null) {
            o2.a(q2Var, null, 1, null);
        }
        if (this.f279186z) {
            for (String str : this.C) {
                m2.j("MicroMsg.VideoCompositionRemuxPlugin", "delete dirty file " + str, null);
                if (n0.A(str, "edit", false, 2, null) && n0.A(str, "vsg_", false, 2, null)) {
                    kk3.c0.f290904a.j(str);
                }
            }
        }
    }
}
