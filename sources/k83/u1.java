package k83;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Paint;
import android.os.SystemClock;
import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.sdk.platformtools.x8;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class u1 {

    /* renamed from: a, reason: collision with root package name */
    public final View f287626a;

    /* renamed from: b, reason: collision with root package name */
    public final TextView f287627b;

    /* renamed from: c, reason: collision with root package name */
    public final Context f287628c;

    /* renamed from: d, reason: collision with root package name */
    public final VideoView f287629d;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f287630e;

    /* renamed from: f, reason: collision with root package name */
    public final ImageView f287631f;

    /* renamed from: g, reason: collision with root package name */
    public final View f287632g;

    /* renamed from: h, reason: collision with root package name */
    public final View f287633h;

    /* renamed from: i, reason: collision with root package name */
    public final View f287634i;

    /* renamed from: j, reason: collision with root package name */
    public final ImageView f287635j;

    /* renamed from: k, reason: collision with root package name */
    public final TextView f287636k;

    /* renamed from: l, reason: collision with root package name */
    public volatile boolean f287637l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f287638m;

    /* renamed from: n, reason: collision with root package name */
    public final Paint f287639n;

    /* renamed from: o, reason: collision with root package name */
    public String f287640o;

    /* renamed from: p, reason: collision with root package name */
    public String f287641p;

    /* renamed from: q, reason: collision with root package name */
    public Long f287642q;

    /* renamed from: r, reason: collision with root package name */
    public Bitmap f287643r;

    /* renamed from: s, reason: collision with root package name */
    public int f287644s;

    /* renamed from: t, reason: collision with root package name */
    public int f287645t;

    /* renamed from: u, reason: collision with root package name */
    public boolean f287646u;

    public u1(View rootView) {
        kotlin.jvm.internal.o.g(rootView, "rootView");
        this.f287626a = rootView;
        this.f287630e = oh5.h.a(new o1(this));
        this.f287638m = r83.j.g();
        this.f287633h = rootView.findViewById(R.id.jw7);
        this.f287627b = (TextView) rootView.findViewById(R.id.jxc);
        this.f287632g = rootView.findViewById(R.id.a_l);
        this.f287628c = rootView.getContext();
        this.f287629d = (VideoView) rootView.findViewById(R.id.jx7);
        this.f287631f = (ImageView) rootView.findViewById(R.id.jx6);
        Paint paint = new Paint();
        this.f287639n = paint;
        paint.setColor(-16777216);
        paint.setFilterBitmap(false);
        paint.setTextSize(40.0f);
        this.f287634i = rootView.findViewById(R.id.p7z);
        this.f287635j = (ImageView) rootView.findViewById(R.id.jwk);
        this.f287636k = (TextView) rootView.findViewById(R.id.jwl);
    }

    public final boolean a(String str, Bitmap bitmap, int i16, int i17) {
        if (kotlin.jvm.internal.o.b(str, "") || kotlin.jvm.internal.o.b(this.f287641p, str) || this.f287643r == null || this.f287629d == null) {
            return false;
        }
        ((rd5.t0) rd5.t0.f344539d).B(new q1(this, bitmap, i16, i17, str));
        return true;
    }

    public final void b(String str) {
        ((rd5.t0) rd5.t0.f344539d).B(new r1(this, str));
    }

    public final synchronized boolean c(String userName) {
        kotlin.jvm.internal.o.g(userName, "userName");
        if (this.f287629d == null) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkMiniVideoView", "drawAvatar view is null", null);
            return false;
        }
        if (this.f287646u) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkMiniVideoView", "renderVideoBitmap img false cause isDoingAnimationChange", null);
            return false;
        }
        if (this.f287638m) {
            e().setVisibility(0);
            TextView textView = this.f287627b;
            if (textView != null) {
                textView.setVisibility(0);
            }
            ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).fa(e(), userName);
            b(userName);
            return true;
        }
        ((com.tencent.mm.feature.avatar.w) ((rt.z) bv4.n0.c(rt.z.class))).getClass();
        com.tencent.mm.pluginsdk.ui.p1 p1VarC = com.tencent.mm.pluginsdk.ui.u.c();
        VideoView videoView = this.f287629d;
        int measuredWidth = videoView != null ? videoView.getMeasuredWidth() : 0;
        VideoView videoView2 = this.f287629d;
        Bitmap bitmapE9 = p1VarC.e9(userName, measuredWidth, videoView2 != null ? videoView2.getMeasuredHeight() : 0, 1);
        if (bitmapE9 != null && bitmapE9.getHeight() < bitmapE9.getWidth()) {
            int height = bitmapE9.getHeight();
            int height2 = bitmapE9.getHeight();
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(Integer.valueOf(height2));
            arrayList.add(Integer.valueOf(height));
            arrayList.add(0);
            arrayList.add(0);
            arrayList.add(bitmapE9);
            Object obj = new Object();
            Collections.reverse(arrayList);
            ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "drawAvatar", "(Ljava/lang/String;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            Bitmap bitmapCreateBitmap = Bitmap.createBitmap((Bitmap) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue(), ((Integer) arrayList.get(3)).intValue(), ((Integer) arrayList.get(4)).intValue());
            ie0.a.e(obj, bitmapCreateBitmap, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "drawAvatar", "(Ljava/lang/String;)Z", "android/graphics/Bitmap_EXEC_", "createBitmap", "(Landroid/graphics/Bitmap;IIII)Landroid/graphics/Bitmap;");
            bitmapE9 = bitmapCreateBitmap;
        }
        if (bitmapE9 != null) {
            if (!a(userName, bitmapE9, 0, 0)) {
                d(bitmapE9, 0, 0);
                b(userName);
                this.f287637l = false;
            }
            return true;
        }
        Bitmap bitmapDecodeResource = ao.b.decodeResource(com.tencent.mm.sdk.platformtools.a3.f181960a.getResources(), R.raw.default_avatar, null);
        if (!a(userName, bitmapE9, 0, 0)) {
            d(bitmapDecodeResource, 0, 0);
            b(userName);
            this.f287637l = false;
        }
        return true;
    }

    /* JADX WARN: Removed duplicated region for block: B:40:0x009f A[Catch: Exception -> 0x00a3, all -> 0x00c4, TRY_LEAVE, TryCatch #2 {Exception -> 0x00a3, blocks: (B:38:0x009b, B:40:0x009f), top: B:55:0x009b, outer: #0 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final synchronized void d(android.graphics.Bitmap r10, int r11, int r12) {
        /*
            Method dump skipped, instructions count: 199
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.u1.d(android.graphics.Bitmap, int, int):void");
    }

    public final ImageView e() {
        return (ImageView) ((oh5.n) this.f287630e).getValue();
    }

    public final void f(int i16) {
        View view = this.f287632g;
        if (view == null) {
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "hideView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "hideView", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void g(String str) {
        Long lValueOf;
        if (this.f287638m && !kotlin.jvm.internal.o.b(str, this.f287640o)) {
            if (TextUtils.isEmpty(str)) {
                VideoView videoView = this.f287629d;
                if (videoView != null) {
                    com.tencent.mm.plugin.multitalk.model.a2 a2VarN = com.tencent.mm.plugin.multitalk.model.e3.sa().n();
                    if (a2VarN != null) {
                        a2VarN.l(videoView, str != null ? str : "");
                    }
                    e().setVisibility(8);
                    TextView textView = this.f287627b;
                    if (textView != null) {
                        textView.setVisibility(8);
                    }
                    this.f287637l = false;
                }
            } else {
                VideoView videoView2 = this.f287629d;
                if (videoView2 != null) {
                    com.tencent.mm.plugin.multitalk.model.a2 a2VarN2 = com.tencent.mm.plugin.multitalk.model.e3.sa().n();
                    if (a2VarN2 != null) {
                        String str2 = this.f287640o;
                        if (str2 == null) {
                            str2 = "";
                        }
                        a2VarN2.l(videoView2, str2);
                    }
                    com.tencent.mm.plugin.multitalk.model.a2 a2VarN3 = com.tencent.mm.plugin.multitalk.model.e3.sa().n();
                    if (a2VarN3 != null) {
                        a2VarN3.a(videoView2, str != null ? str : "");
                    }
                    videoView2.setOnFrame(new t1(this, str));
                }
            }
        }
        if (str == null) {
            lValueOf = null;
            this.f287643r = null;
            this.f287645t = -1;
            this.f287644s = -1;
        } else {
            boolean z16 = x8.f182599a;
            lValueOf = Long.valueOf(SystemClock.elapsedRealtime());
        }
        this.f287642q = lValueOf;
        this.f287640o = str;
    }
}
