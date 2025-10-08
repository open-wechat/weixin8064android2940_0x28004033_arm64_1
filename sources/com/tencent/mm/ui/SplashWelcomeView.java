package com.tencent.mm.ui;

import android.app.Activity;
import android.content.Context;
import android.content.SharedPreferences;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import android.widget.ImageView;
import java.util.ArrayList;
import java.util.Collections;

/* loaded from: classes6.dex */
public class SplashWelcomeView extends FrameLayout implements com.tencent.mm.ui.chatting.kd {

    /* renamed from: d */
    public boolean f185501d;

    /* renamed from: e */
    public volatile boolean f185502e;

    /* renamed from: f */
    public volatile boolean f185503f;

    /* renamed from: g */
    public Bitmap f185504g;

    /* renamed from: h */
    public ImageView f185505h;

    /* renamed from: i */
    public int f185506i;

    public SplashWelcomeView(Context context, AttributeSet attributeSet) throws Throwable {
        super(context, attributeSet);
        b(context);
    }

    public final boolean a(SharedPreferences sharedPreferences) {
        this.f185506i = sharedPreferences.getInt("launch_fail_times", 0);
        int i16 = sharedPreferences.getInt("launch_last_status", 0);
        if (i16 == 1) {
            com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "last launch status is 'start'.", null);
            this.f185506i++;
            sharedPreferences.edit().putInt("launch_fail_times", this.f185506i).commit();
        } else if (i16 == 2) {
            com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "last launch status is 'end'.", null);
        }
        sharedPreferences.edit().putInt("launch_last_status", 1).apply();
        int i17 = this.f185506i;
        if (i17 < 3) {
            return true;
        }
        com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "launch exceed max failed times, %d", Integer.valueOf(i17));
        return false;
    }

    public final void b(Context context) throws Throwable {
        SplashImageView splashImageView = new SplashImageView(context);
        this.f185505h = splashImageView;
        splashImageView.setOnDrawListener(this);
        FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -1);
        if (com.tencent.mm.sdk.platformtools.a3.q()) {
            SharedPreferences sharedPreferences = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("switch_account_preferences", 0);
            try {
                boolean z16 = sharedPreferences.getBoolean("transit_to_switch_account", false);
                com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "transit to switch account %s", Boolean.valueOf(z16));
                if (z16) {
                    String str = r2.f196411a;
                    byte[] bArrO = com.tencent.mm.vfs.w6.O(str, 0, (int) com.tencent.mm.vfs.w6.l(str));
                    com.tencent.mm.vfs.w6.h(str);
                    sharedPreferences.edit().putBoolean("transit_to_switch_account", false).commit();
                    if (bArrO != null && bArrO.length > 0) {
                        int length = bArrO.length;
                        ArrayList arrayList = new ArrayList();
                        ThreadLocal threadLocal = je0.c.f279565a;
                        arrayList.add(Integer.valueOf(length));
                        arrayList.add(0);
                        arrayList.add(bArrO);
                        Object obj = new Object();
                        Collections.reverse(arrayList);
                        ie0.a.d(obj, arrayList.toArray(), "com/tencent/mm/ui/SplashWelcomeView", "initSrc", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                        Bitmap bitmapDecodeByteArray = BitmapFactory.decodeByteArray((byte[]) arrayList.get(0), ((Integer) arrayList.get(1)).intValue(), ((Integer) arrayList.get(2)).intValue());
                        ie0.a.e(obj, bitmapDecodeByteArray, "com/tencent/mm/ui/SplashWelcomeView", "initSrc", "(Landroid/content/Context;)V", "android/graphics/BitmapFactory_EXEC_", "decodeByteArray", "([BII)Landroid/graphics/Bitmap;");
                        if (bitmapDecodeByteArray != null) {
                            this.f185505h.setImageBitmap(bitmapDecodeByteArray);
                            eo.m.e();
                            ((Activity) getContext()).getWindow().setStatusBarColor(-1);
                        } else {
                            com.tencent.mm.sdk.platformtools.m2.e("SplashWelcomeView", "get switch account bg null!", null);
                        }
                    }
                }
            } catch (Exception e16) {
                com.tencent.mm.sdk.platformtools.m2.n("SplashWelcomeView", e16, "show switch account view with exception!", new Object[0]);
            }
        }
        addView(this.f185505h, layoutParams);
        try {
            if (!com.tencent.mm.sdk.platformtools.a3.q()) {
                com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "not main process, only load default splash bitmap.", null);
                return;
            }
            SharedPreferences sharedPreferences2 = com.tencent.mm.sdk.platformtools.a3.f181960a.getSharedPreferences("system_config_prefs", 0);
            long j16 = sharedPreferences2.getLong("new_launch_image_begin_time", 0L);
            long j17 = sharedPreferences2.getLong("new_launch_image_end_time", 0L);
            long jCurrentTimeMillis = System.currentTimeMillis() / 1000;
            com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "beginTime:%s,endTime:%s,currentTime:%s", Long.valueOf(j16), Long.valueOf(j17), Long.valueOf(jCurrentTimeMillis));
            String str2 = vj0.b.e() + "splashWelcomeImg";
            if (jCurrentTimeMillis <= j16 || jCurrentTimeMillis >= j17) {
                com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "change launch image activity is finished!", null);
                com.tencent.mm.vfs.w6.h(str2);
            } else if (a(sharedPreferences2)) {
                ot4.d.b(new qi(this, str2), "readWelcomeBg");
            }
        } catch (Exception e17) {
            com.tencent.mm.sdk.platformtools.m2.n("SplashWelcomeView", e17, "%s", e17.getMessage());
        }
    }

    public void c() {
        com.tencent.mm.sdk.platformtools.m2.j("SplashWelcomeView", "hasDrawed:%s", Boolean.valueOf(this.f185501d));
        if (this.f185501d) {
            return;
        }
        this.f185501d = true;
        if (!this.f185503f || this.f185502e) {
            return;
        }
        d();
    }

    public final synchronized void d() {
        if (!this.f185502e) {
            this.f185502e = true;
            if (this.f185504g != null) {
                try {
                    com.tencent.mm.sdk.platformtools.x3.h(new si(this));
                } catch (Exception e16) {
                    com.tencent.mm.sdk.platformtools.m2.n("SplashWelcomeView", e16, "%s", e16.getMessage());
                }
            }
        }
    }

    public SplashWelcomeView(Context context, AttributeSet attributeSet, int i16) throws Throwable {
        super(context, attributeSet, i16);
        b(context);
    }
}
