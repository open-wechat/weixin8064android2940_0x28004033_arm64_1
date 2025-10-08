package com.tencent.xweb.pinus;

import android.content.Context;
import android.content.res.Resources;
import android.view.LayoutInflater;
import com.tencent.rtmp.TXLiveConstants;
import com.tencent.xweb.v1;
import com.tencent.xweb.v2;
import gg5.t3;
import gg5.w3;
import java.util.Locale;
import org.xwalk.core.XWalkEnvironment;

/* loaded from: classes6.dex */
public class PSContextWrapper extends v1 {
    public int apkVersion;
    public boolean enableV8Lite;
    public String extractedCoreDir;
    public int forceDarkBehavior;
    public boolean isForceDarkMode;
    public boolean usingCustomContext;

    public PSContextWrapper(Context context, int i16) {
        super(context);
        boolean z16 = false;
        this.apkVersion = 0;
        this.usingCustomContext = false;
        this.isForceDarkMode = false;
        this.forceDarkBehavior = 2;
        this.f204598d = context;
        this.f204601g = ((LayoutInflater) context.getApplicationContext().getSystemService("layout_inflater")).cloneInContext(this);
        this.apkVersion = i16;
        this.extractedCoreDir = t3.f(i16);
        String strB = t3.b(i16);
        boolean z17 = XWalkEnvironment.f321774h;
        this.usingCustomContext = z17;
        if (z17) {
            this.f204599e = new v2(d(context, strB), context);
        } else {
            this.f204599e = d(context, strB);
        }
        w3.f("PSContextWrapper", "usingCustomContext:" + this.usingCustomContext + ", resources:" + this.f204599e);
        String str = XWalkEnvironment.f321773g;
        Locale localeForLanguageTag = (str == null || str.isEmpty()) ? null : Locale.forLanguageTag(XWalkEnvironment.f321773g);
        if (localeForLanguageTag != null) {
            w3.f("PSContextWrapper", "updateResourceLocale, customize locale:" + localeForLanguageTag.toLanguageTag());
            e(localeForLanguageTag);
        }
        this.enableV8Lite = XWalkEnvironment.f321777k;
        if (XWalkEnvironment.o() && XWalkEnvironment.f(1043)) {
            w3.f("PSContextWrapper", "configure v8 lite supported, enableV8Lite:" + this.enableV8Lite);
        } else {
            w3.f("PSContextWrapper", "configure v8 lite not supported");
        }
        if (XWalkEnvironment.o() && XWalkEnvironment.f(TXLiveConstants.PUSH_EVT_ROOM_NEED_REENTER)) {
            z16 = true;
        }
        if (z16) {
            this.isForceDarkMode = XWalkEnvironment.f321775i;
            this.forceDarkBehavior = XWalkEnvironment.f321776j;
            w3.f("PSContextWrapper", "force dark mode supported, isForceDarkMode:" + this.isForceDarkMode + ", forceDarkBehavior:" + this.forceDarkBehavior);
        } else {
            w3.f("PSContextWrapper", "force dark mode not supported");
        }
        Resources resources = this.f204599e;
        if (resources == null || this.f204602h == null) {
            return;
        }
        this.f204600f = resources.newTheme();
        if (c(context, strB) != null) {
            Resources.Theme theme = context.getTheme();
            if (theme != null) {
                this.f204600f.setTo(theme);
            }
            this.f204600f.applyStyle(this.f204602h.theme, true);
        }
    }
}
