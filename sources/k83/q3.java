package k83;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.os.PowerManager;
import android.os.SystemClock;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import android.widget.TextView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.multitalk.mt_render.mt_render_impl.render.VideoView;
import com.tencent.mm.plugin.voip.widget.BaseSmallView;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes13.dex */
public final class q3 extends BaseSmallView implements com.tencent.mm.plugin.multitalk.model.a0 {

    /* renamed from: h */
    public final x1 f287582h;

    /* renamed from: i */
    public final u1 f287583i;

    /* renamed from: m */
    public final n1 f287584m;

    /* renamed from: n */
    public final PowerManager.WakeLock f287585n;

    /* renamed from: o */
    public boolean f287586o;

    /* renamed from: p */
    public final t73.b f287587p;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public q3(Context context) {
        super(context, null);
        kotlin.jvm.internal.o.g(context, "context");
        View viewInflate = LayoutInflater.from(context).inflate(R.layout.c3e, (ViewGroup) this, false);
        addView(viewInflate);
        RelativeLayout relativeLayout = (RelativeLayout) viewInflate;
        int i16 = R.id.jwn;
        View viewA = q5.b.a(viewInflate, R.id.jwn);
        if (viewA != null) {
            int i17 = R.id.h69;
            LinearLayout linearLayout = (LinearLayout) q5.b.a(viewA, R.id.h69);
            if (linearLayout != null) {
                i17 = R.id.jx4;
                WeImageView weImageView = (WeImageView) q5.b.a(viewA, R.id.jx4);
                if (weImageView != null) {
                    i17 = R.id.jx5;
                    WeImageView weImageView2 = (WeImageView) q5.b.a(viewA, R.id.jx5);
                    if (weImageView2 != null) {
                        RelativeLayout relativeLayout2 = (RelativeLayout) viewA;
                        t73.a aVar = new t73.a(relativeLayout2, linearLayout, weImageView, weImageView2);
                        i16 = R.id.jxd;
                        View viewA2 = q5.b.a(viewInflate, R.id.jxd);
                        if (viewA2 != null) {
                            int i18 = R.id.a9z;
                            ImageView imageView = (ImageView) q5.b.a(viewA2, R.id.a9z);
                            if (imageView != null) {
                                i18 = R.id.a_l;
                                RelativeLayout relativeLayout3 = (RelativeLayout) q5.b.a(viewA2, R.id.a_l);
                                if (relativeLayout3 != null) {
                                    i18 = R.id.jw7;
                                    RelativeLayout relativeLayout4 = (RelativeLayout) q5.b.a(viewA2, R.id.jw7);
                                    if (relativeLayout4 != null) {
                                        int i19 = R.id.jwk;
                                        ImageView imageView2 = (ImageView) q5.b.a(viewA2, R.id.jwk);
                                        if (imageView2 != null) {
                                            i19 = R.id.jwl;
                                            TextView textView = (TextView) q5.b.a(viewA2, R.id.jwl);
                                            if (textView != null) {
                                                i19 = R.id.jx6;
                                                ImageView imageView3 = (ImageView) q5.b.a(viewA2, R.id.jx6);
                                                if (imageView3 != null) {
                                                    i19 = R.id.jx7;
                                                    VideoView videoView = (VideoView) q5.b.a(viewA2, R.id.jx7);
                                                    if (videoView != null) {
                                                        i19 = R.id.jxc;
                                                        TextView textView2 = (TextView) q5.b.a(viewA2, R.id.jxc);
                                                        if (textView2 != null) {
                                                            i19 = R.id.p7z;
                                                            RelativeLayout relativeLayout5 = (RelativeLayout) q5.b.a(viewA2, R.id.p7z);
                                                            if (relativeLayout5 != null) {
                                                                i19 = R.id.pm8;
                                                                ImageView imageView4 = (ImageView) q5.b.a(viewA2, R.id.pm8);
                                                                if (imageView4 != null) {
                                                                    RelativeLayout relativeLayout6 = (RelativeLayout) viewA2;
                                                                    t73.c cVar = new t73.c(relativeLayout6, imageView, relativeLayout3, relativeLayout4, imageView2, textView, imageView3, videoView, textView2, relativeLayout5, imageView4);
                                                                    View viewA3 = q5.b.a(viewInflate, R.id.jxg);
                                                                    if (viewA3 != null) {
                                                                        RelativeLayout relativeLayout7 = (RelativeLayout) q5.b.a(viewA3, R.id.jw7);
                                                                        if (relativeLayout7 != null) {
                                                                            i18 = R.id.jwi;
                                                                            WeImageView weImageView3 = (WeImageView) q5.b.a(viewA3, R.id.jwi);
                                                                            if (weImageView3 != null) {
                                                                                i18 = R.id.jxh;
                                                                                TextView textView3 = (TextView) q5.b.a(viewA3, R.id.jxh);
                                                                                if (textView3 != null) {
                                                                                    i18 = R.id.jxi;
                                                                                    TextView textView4 = (TextView) q5.b.a(viewA3, R.id.jxi);
                                                                                    if (textView4 != null) {
                                                                                        ImageView imageView5 = (ImageView) q5.b.a(viewA3, R.id.pm8);
                                                                                        if (imageView5 != null) {
                                                                                            RelativeLayout relativeLayout8 = (RelativeLayout) viewA3;
                                                                                            this.f287587p = new t73.b(relativeLayout, relativeLayout, aVar, cVar, new t73.d(relativeLayout8, relativeLayout7, weImageView3, textView3, textView4, imageView5));
                                                                                            Object systemService = com.tencent.mm.sdk.platformtools.a3.f181960a.getSystemService("power");
                                                                                            kotlin.jvm.internal.o.e(systemService, "null cannot be cast to non-null type android.os.PowerManager");
                                                                                            PowerManager.WakeLock wakeLockNewWakeLock = ((PowerManager) systemService).newWakeLock(536870922, "MicroMsg.MultiTalkSmallView");
                                                                                            this.f287585n = wakeLockNewWakeLock;
                                                                                            if (wakeLockNewWakeLock != null) {
                                                                                                ie0.a.c(wakeLockNewWakeLock, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSmallView", "<init>", "(Landroid/content/Context;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                                                                                                wakeLockNewWakeLock.acquire();
                                                                                                ie0.a.f(wakeLockNewWakeLock, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSmallView", "<init>", "(Landroid/content/Context;)V", "android/os/PowerManager$WakeLock_EXEC_", "acquire", "()V");
                                                                                            }
                                                                                            setClipToOutline(true);
                                                                                            this.f287582h = new x1(relativeLayout8);
                                                                                            this.f287583i = new u1(relativeLayout6);
                                                                                            this.f287584m = new n1(relativeLayout2);
                                                                                            return;
                                                                                        }
                                                                                        i18 = R.id.pm8;
                                                                                    }
                                                                                }
                                                                            }
                                                                        }
                                                                        throw new NullPointerException("Missing required view with ID: ".concat(viewA3.getResources().getResourceName(i18)));
                                                                    }
                                                                    i16 = R.id.jxg;
                                                                }
                                                            }
                                                        }
                                                    }
                                                }
                                            }
                                        }
                                        i18 = i19;
                                    }
                                }
                            }
                            throw new NullPointerException("Missing required view with ID: ".concat(viewA2.getResources().getResourceName(i18)));
                        }
                    }
                }
            }
            throw new NullPointerException("Missing required view with ID: ".concat(viewA.getResources().getResourceName(i17)));
        }
        throw new NullPointerException("Missing required view with ID: ".concat(viewInflate.getResources().getResourceName(i16)));
    }

    /* JADX WARN: Removed duplicated region for block: B:48:0x0033  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    private final java.lang.String getStateContentDesc() {
        /*
            r7 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = ""
            r0.<init>(r1)
            r1 = 1
            r2 = 0
            k83.n1 r3 = r7.f287584m
            if (r3 == 0) goto L13
            boolean r4 = r3.f287526g
            if (r4 != 0) goto L13
            r4 = r1
            goto L14
        L13:
            r4 = r2
        L14:
            r5 = 0
            if (r4 == 0) goto L25
            android.content.Context r4 = r7.getContext()
            if (r4 == 0) goto L33
            r6 = 2131779059(0x7f105df3, float:1.9189664E38)
            java.lang.String r4 = r4.getString(r6)
            goto L34
        L25:
            android.content.Context r4 = r7.getContext()
            if (r4 == 0) goto L33
            r6 = 2131779058(0x7f105df2, float:1.9189662E38)
            java.lang.String r4 = r4.getString(r6)
            goto L34
        L33:
            r4 = r5
        L34:
            r0.append(r4)
            java.lang.String r0 = r0.toString()
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            r4.<init>()
            r4.append(r0)
            if (r3 == 0) goto L4a
            boolean r0 = r3.f287525f
            if (r0 != r1) goto L4a
            goto L4b
        L4a:
            r1 = r2
        L4b:
            if (r1 == 0) goto L5b
            android.content.Context r0 = r7.getContext()
            if (r0 == 0) goto L68
            r1 = 2131779057(0x7f105df1, float:1.918966E38)
            java.lang.String r5 = r0.getString(r1)
            goto L68
        L5b:
            android.content.Context r0 = r7.getContext()
            if (r0 == 0) goto L68
            r1 = 2131779056(0x7f105df0, float:1.9189658E38)
            java.lang.String r5 = r0.getString(r1)
        L68:
            r4.append(r5)
            java.lang.String r0 = r4.toString()
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: k83.q3.getStateContentDesc():java.lang.String");
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void a(String userName, Bitmap bm6, int i16, int i17) {
        u1 u1Var;
        kotlin.jvm.internal.o.g(userName, "userName");
        kotlin.jvm.internal.o.g(bm6, "bm");
        u1 u1Var2 = this.f287583i;
        if ((u1Var2 != null ? u1Var2.f287640o : null) != null) {
            if (!kotlin.jvm.internal.o.b(userName, u1Var2 != null ? u1Var2.f287640o : null) || (u1Var = this.f287583i) == null) {
                return;
            }
            synchronized (u1Var) {
                if (!u1Var.f287638m) {
                    if (u1Var.f287629d == null) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkMiniVideoView", "drawVideo view is null", null);
                    } else if (u1Var.f287646u) {
                        com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.MultiTalkMiniVideoView", "renderVideoBitmap img false cause isDoingAnimationChange", null);
                    } else if (!u1Var.a(userName, bm6, i16, i17)) {
                        u1Var.d(bm6, i16, i17);
                        boolean z16 = x8.f182599a;
                        SystemClock.elapsedRealtime();
                        u1Var.b(userName);
                        u1Var.f287637l = true;
                    }
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    public void b() {
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void c(boolean z16) {
        Resources resources;
        if (!z16) {
            super.c(false);
            return;
        }
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            TextView textView = x1Var.f287671b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            TextView textView2 = x1Var.f287672c;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (textView2 != null) {
                textView2.setText(R.string.kcl);
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#FA5151"));
            }
            Context context = x1Var.f287673d;
            if (textView2 != null) {
                textView2.setContentDescription((context == null || (resources = context.getResources()) == null) ? null : resources.getString(R.string.jpv));
            }
            WeImageView weImageView = x1Var.f287675f;
            if (weImageView != null) {
                weImageView.setImageDrawable(gk.e(context, R.raw.icon_filled_voice_call, Color.parseColor("#FA5151")));
            }
            if (weImageView == null) {
                return;
            }
            weImageView.setIconColor(Color.parseColor("#FA5151"));
        }
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public boolean d() {
        super.d();
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            TextView textView = x1Var.f287671b;
            if (textView != null) {
                textView.setVisibility(8);
            }
            WeImageView weImageView = x1Var.f287675f;
            if (weImageView != null) {
                weImageView.setImageDrawable(gk.e(x1Var.f287673d, R.raw.icon_filled_hangup, Color.parseColor("#FA5151")));
            }
            if (weImageView != null) {
                weImageView.setIconColor(Color.parseColor("#FA5151"));
            }
            TextView textView2 = x1Var.f287672c;
            if (textView2 != null) {
                textView2.setVisibility(0);
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#FA5151"));
            }
            if (textView2 != null) {
                textView2.setText(R.string.kc_);
            }
            x1Var.f287670a.clearAnimation();
        }
        u1 u1Var = this.f287583i;
        if (u1Var != null) {
            TextView textView3 = u1Var.f287627b;
            if (textView3 != null) {
                textView3.setVisibility(8);
            }
            View view = u1Var.f287634i;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(0);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "onHangupHappened", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "onHangupHappened", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
            ImageView imageView = u1Var.f287635j;
            if (imageView != null) {
                imageView.setImageDrawable(gk.e(u1Var.f287628c, R.raw.icons_filled_call_end, Color.parseColor("#FFFFFF")));
            }
            TextView textView4 = u1Var.f287636k;
            if (textView4 != null) {
                textView4.setVisibility(0);
            }
            ImageView imageView2 = u1Var.f287631f;
            if (imageView2 != null) {
                imageView2.clearAnimation();
            }
            if (textView4 != null) {
                textView4.setText(R.string.kc_);
            }
        }
        this.f287587p.f362031b.f362033a.setContentDescription("");
        return true;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void f() {
        u1 u1Var = this.f287583i;
        if (u1Var != null) {
            TextView textView = u1Var.f287627b;
            if (textView != null) {
                textView.setVisibility(0);
            }
            View view = u1Var.f287634i;
            if (view != null) {
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(8);
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "onResumeIconAndTipShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view.setVisibility(((Integer) arrayList.get(0)).intValue());
                ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "onResumeIconAndTipShow", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        }
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            WeImageView weImageView = x1Var.f287675f;
            if (weImageView != null) {
                weImageView.setImageDrawable(gk.e(x1Var.f287673d, R.raw.icon_filled_voice_call, Color.parseColor("#07C160")));
            }
            if (weImageView != null) {
                weImageView.setIconColor(Color.parseColor("#07C160"));
            }
            TextView textView2 = x1Var.f287672c;
            if (textView2 != null) {
                textView2.setVisibility(8);
            }
            if (textView2 != null) {
                textView2.setTextColor(Color.parseColor("#07C160"));
            }
            TextView textView3 = x1Var.f287671b;
            if (textView3 == null) {
                return;
            }
            textView3.setVisibility(0);
        }
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getAvatarIv */
    public ImageView getF141532g() {
        return null;
    }

    public final boolean getHasShowDeviceStatus() {
        return this.f287586o;
    }

    public final Long getLastRenderSwitchTick() {
        u1 u1Var = this.f287583i;
        if (u1Var != null) {
            return u1Var.f287642q;
        }
        return null;
    }

    public final String getRendererSpeaker() {
        String str;
        u1 u1Var = this.f287583i;
        return (u1Var == null || (str = u1Var.f287640o) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.multitalk.model.a0
    /* renamed from: getUsername */
    public String getF141535m() {
        String str;
        u1 u1Var = this.f287583i;
        return (u1Var == null || (str = u1Var.f287640o) == null) ? "" : str;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void j() {
        ImageView imageView;
        this.f167046d = null;
        u1 u1Var = this.f287583i;
        if (u1Var != null && (imageView = u1Var.f287631f) != null) {
            imageView.clearAnimation();
        }
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            x1Var.f287670a.clearAnimation();
        }
        PowerManager.WakeLock wakeLock = this.f287585n;
        if (wakeLock != null) {
            kotlin.jvm.internal.o.d(wakeLock);
            if (wakeLock.isHeld()) {
                com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.MultiTalkSmallView", "release waklock", null);
                if (wakeLock != null) {
                    ie0.a.c(wakeLock, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSmallView", "uninit", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                    wakeLock.release();
                    ie0.a.f(wakeLock, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkSmallView", "uninit", "()V", "android/os/PowerManager$WakeLock_EXEC_", "release", "()V");
                }
            }
        }
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void k(String str) {
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            TextView textView = x1Var.f287671b;
            if (textView != null) {
                textView.setTextSize(1, 12.0f);
            }
            if (textView != null) {
                textView.setText(str);
            }
        }
        RelativeLayout relativeLayout = this.f287587p.f362031b.f362033a;
        StringBuilder sb6 = new StringBuilder();
        Context context = getContext();
        sb6.append(context != null ? context.getString(R.string.jpr) : null);
        sb6.append(getStateContentDesc());
        relativeLayout.setContentDescription(sb6.toString());
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void l(String str) {
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            TextView textView = x1Var.f287671b;
            if (textView != null) {
                textView.setTextSize(1, 14.0f);
            }
            if (textView != null) {
                textView.setText(str);
            }
        }
        t73.b bVar = this.f287587p;
        t73.c cVar = bVar.f362031b;
        kotlin.jvm.internal.o.e(cVar, "null cannot be cast to non-null type com.tencent.mm.plugin.multitalk.databinding.MultitalkVideoSmallContentViewBinding");
        StringBuilder sb6 = new StringBuilder();
        Context context = getContext();
        sb6.append(context != null ? context.getString(R.string.jpq) : null);
        sb6.append(getStateContentDesc());
        cVar.f362033a.setContentDescription(sb6.toString());
        RelativeLayout relativeLayout = bVar.f362032c.f362034a;
        StringBuilder sb7 = new StringBuilder();
        Context context2 = getContext();
        sb7.append(context2 != null ? context2.getString(R.string.jpq) : null);
        sb7.append(getStateContentDesc());
        relativeLayout.setContentDescription(sb7.toString());
    }

    public final void m(String str) {
        Object[] objArr = new Object[1];
        Long lastRenderSwitchTick = getLastRenderSwitchTick();
        long jLongValue = lastRenderSwitchTick != null ? lastRenderSwitchTick.longValue() : 0L;
        boolean z16 = x8.f182599a;
        objArr[0] = Long.valueOf(SystemClock.elapsedRealtime() - jLongValue);
        com.tencent.mm.sdk.platformtools.m2.o("MicroMsg.MultiTalkSmallView", "changeRendererSpeaker %s", objArr);
        u1 u1Var = this.f287583i;
        if (u1Var == null) {
            return;
        }
        u1Var.g(str);
    }

    public void n() throws Resources.NotFoundException {
        Resources resources;
        Resources resources2;
        x1 x1Var = this.f287582h;
        if (x1Var != null) {
            Context context = x1Var.f287673d;
            View view = x1Var.f287676g;
            if (view != null) {
                view.setBackground(gk.e(context, R.drawable.b_6, (context == null || (resources2 = context.getResources()) == null) ? -1 : resources2.getColor(R.color.zn)));
            }
            if (context == null || (resources = context.getResources()) == null) {
                return;
            }
            int color = resources.getColor(R.color.Brand_100);
            TextView textView = x1Var.f287671b;
            if (textView != null) {
                textView.setTextColor(color);
            }
        }
    }

    public final void o(String userName) {
        u1 u1Var;
        kotlin.jvm.internal.o.g(userName, "userName");
        if (com.tencent.mm.plugin.multitalk.model.e3.sa().f141364q.contains(userName) || (u1Var = this.f287583i) == null) {
            return;
        }
        u1Var.c(userName);
    }

    public final void p() {
        Integer numValueOf;
        x1 x1Var = this.f287582h;
        if (!((x1Var == null || (numValueOf = Integer.valueOf(x1Var.f287670a.getVisibility())) == null || numValueOf.intValue() != 4) ? false : true)) {
            x1 x1Var2 = this.f287582h;
            if (x1Var2 != null) {
                View view = x1Var2.f287670a;
                ArrayList arrayList = new ArrayList();
                ThreadLocal threadLocal = je0.c.f279565a;
                arrayList.add(Float.valueOf(1.0f));
                Collections.reverse(arrayList);
                ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVoiceView", "doAnimationHide", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                view.setAlpha(((Float) arrayList.get(0)).floatValue());
                ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVoiceView", "doAnimationHide", "()V", "android/view/View_EXEC_", "setAlpha", "(F)V");
                View view2 = x1Var2.f287670a;
                ArrayList arrayList2 = new ArrayList();
                arrayList2.add(0);
                Collections.reverse(arrayList2);
                ie0.a.d(view2, arrayList2.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVoiceView", "doAnimationHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList2.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVoiceView", "doAnimationHide", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                View view3 = x1Var2.f287670a;
                view3.clearAnimation();
                view3.animate().alpha(0.0f).setDuration(300L).setListener(new v1(x1Var2)).start();
            }
            u1 u1Var = this.f287583i;
            if (u1Var != null) {
                u1Var.f(0);
            }
            u1 u1Var2 = this.f287583i;
            if (u1Var2 != null) {
                u1Var2.c(getRendererSpeaker());
            }
        }
        u1 u1Var3 = this.f287583i;
        if (u1Var3 == null) {
            return;
        }
        u1Var3.f287637l = true;
    }

    public final void setHasShowDeviceStatus(boolean z16) {
        this.f287586o = z16;
    }

    @Override // com.tencent.mm.plugin.voip.widget.BaseSmallView
    public void setVoicePlayDevice(int i16) {
        TextView textView;
        if (this.f167047e != i16) {
            this.f287586o = true;
            this.f167047e = i16;
            u1 u1Var = this.f287583i;
            if (u1Var != null && (textView = u1Var.f287627b) != null) {
                textView.setVisibility(8);
            }
            if (u1Var != null) {
                View view = u1Var.f287634i;
                if (view != null) {
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = je0.c.f279565a;
                    arrayList.add(0);
                    Collections.reverse(arrayList);
                    ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "setVoicePlayDevice", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view, "com/tencent/mm/plugin/multitalk/ui/widget/MultiTalkMiniVideoView", "setVoicePlayDevice", "(I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                }
                TextView textView2 = u1Var.f287636k;
                Context context = u1Var.f287628c;
                ImageView imageView = u1Var.f287635j;
                if (i16 == 1) {
                    if (imageView != null) {
                        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_volume_up, Color.parseColor("#FFFFFF")));
                    }
                    kotlin.jvm.internal.o.d(textView2);
                    textView2.setText(R.string.kc9);
                } else if (i16 == 2) {
                    if (imageView != null) {
                        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_ear, Color.parseColor("#FFFFFF")));
                    }
                    kotlin.jvm.internal.o.d(textView2);
                    textView2.setText(R.string.kc7);
                } else if (i16 == 3) {
                    if (imageView != null) {
                        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_headset, Color.parseColor("#FFFFFF")));
                    }
                    kotlin.jvm.internal.o.d(textView2);
                    textView2.setText(R.string.kc8);
                } else if (i16 == 4) {
                    if (imageView != null) {
                        imageView.setImageDrawable(gk.e(context, R.raw.icons_filled_bluetooth, Color.parseColor("#FFFFFF")));
                    }
                    kotlin.jvm.internal.o.d(textView2);
                    textView2.setText(R.string.kc6);
                }
            }
            x1 x1Var = this.f287582h;
            if (x1Var != null) {
                TextView textView3 = x1Var.f287672c;
                if (textView3 != null) {
                    textView3.setVisibility(0);
                }
                Context context2 = x1Var.f287673d;
                WeImageView weImageView = x1Var.f287675f;
                if (i16 == 1) {
                    if (weImageView != null) {
                        weImageView.setImageDrawable(gk.e(context2, R.raw.icons_filled_volume_up, Color.parseColor("#07C160")));
                    }
                    if (weImageView != null) {
                        weImageView.setIconColor(Color.parseColor("#07C160"));
                    }
                    if (textView3 != null) {
                        textView3.setText(R.string.kc9);
                    }
                } else if (i16 == 2) {
                    if (weImageView != null) {
                        weImageView.setImageDrawable(gk.e(context2, R.raw.icons_filled_ear, Color.parseColor("#07C160")));
                    }
                    if (weImageView != null) {
                        weImageView.setIconColor(Color.parseColor("#07C160"));
                    }
                    if (textView3 != null) {
                        textView3.setText(R.string.kc7);
                    }
                } else if (i16 == 3) {
                    if (weImageView != null) {
                        weImageView.setImageDrawable(gk.e(context2, R.raw.icons_filled_headset, Color.parseColor("#07C160")));
                    }
                    if (weImageView != null) {
                        weImageView.setIconColor(Color.parseColor("#07C160"));
                    }
                    if (textView3 != null) {
                        textView3.setText(R.string.kc8);
                    }
                } else if (i16 == 4) {
                    if (weImageView != null) {
                        weImageView.setImageDrawable(gk.e(context2, R.raw.icons_filled_bluetooth, Color.parseColor("#07C160")));
                    }
                    if (weImageView != null) {
                        weImageView.setIconColor(Color.parseColor("#07C160"));
                    }
                    if (textView3 != null) {
                        textView3.setText(R.string.kc6);
                    }
                }
                TextView textView4 = x1Var.f287671b;
                if (textView4 != null) {
                    textView4.setVisibility(8);
                }
            }
            super.setVoicePlayDevice(i16);
        }
    }
}
