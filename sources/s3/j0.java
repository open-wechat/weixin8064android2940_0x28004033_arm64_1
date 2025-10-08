package s3;

import android.app.Notification;
import android.app.PendingIntent;
import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.PorterDuff;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.widget.RemoteViews;
import androidx.core.graphics.drawable.IconCompat;
import com.tencent.mm.R;
import java.util.ArrayList;

/* loaded from: classes11.dex */
public class j0 {
    public final boolean A;
    public final Notification B;
    public boolean C;
    public final ArrayList D;

    /* renamed from: a, reason: collision with root package name */
    public final Context f351591a;

    /* renamed from: e, reason: collision with root package name */
    public CharSequence f351595e;

    /* renamed from: f, reason: collision with root package name */
    public CharSequence f351596f;

    /* renamed from: g, reason: collision with root package name */
    public PendingIntent f351597g;

    /* renamed from: h, reason: collision with root package name */
    public PendingIntent f351598h;

    /* renamed from: i, reason: collision with root package name */
    public IconCompat f351599i;

    /* renamed from: j, reason: collision with root package name */
    public int f351600j;

    /* renamed from: l, reason: collision with root package name */
    public r0 f351602l;

    /* renamed from: m, reason: collision with root package name */
    public CharSequence f351603m;

    /* renamed from: n, reason: collision with root package name */
    public int f351604n;

    /* renamed from: o, reason: collision with root package name */
    public int f351605o;

    /* renamed from: p, reason: collision with root package name */
    public boolean f351606p;

    /* renamed from: r, reason: collision with root package name */
    public String f351608r;

    /* renamed from: s, reason: collision with root package name */
    public Bundle f351609s;

    /* renamed from: u, reason: collision with root package name */
    public RemoteViews f351611u;

    /* renamed from: v, reason: collision with root package name */
    public RemoteViews f351612v;

    /* renamed from: w, reason: collision with root package name */
    public RemoteViews f351613w;

    /* renamed from: x, reason: collision with root package name */
    public String f351614x;

    /* renamed from: y, reason: collision with root package name */
    public long f351615y;

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f351592b = new ArrayList();

    /* renamed from: c, reason: collision with root package name */
    public final ArrayList f351593c = new ArrayList();

    /* renamed from: d, reason: collision with root package name */
    public final ArrayList f351594d = new ArrayList();

    /* renamed from: k, reason: collision with root package name */
    public final boolean f351601k = true;

    /* renamed from: q, reason: collision with root package name */
    public boolean f351607q = false;

    /* renamed from: t, reason: collision with root package name */
    public int f351610t = 0;

    /* renamed from: z, reason: collision with root package name */
    public int f351616z = 0;

    public j0(Context context, String str) {
        Notification notification = new Notification();
        this.B = notification;
        this.f351591a = context;
        this.f351614x = str;
        notification.when = System.currentTimeMillis();
        notification.audioStreamType = -1;
        this.f351600j = 0;
        this.D = new ArrayList();
        this.A = true;
    }

    public static CharSequence d(CharSequence charSequence) {
        return (charSequence != null && charSequence.length() > 5120) ? charSequence.subSequence(0, 5120) : charSequence;
    }

    public j0 a(int i16, CharSequence charSequence, PendingIntent pendingIntent) {
        this.f351592b.add(new e0(i16 == 0 ? null : IconCompat.e(null, "", i16), charSequence, pendingIntent, new Bundle(), null, null, true, 0, true, false, false));
        return this;
    }

    public j0 b(e0 e0Var) {
        if (e0Var != null) {
            this.f351592b.add(e0Var);
        }
        return this;
    }

    public Notification c() {
        Notification notificationA;
        Bundle bundle;
        RemoteViews remoteViewsF;
        RemoteViews remoteViewsD;
        d1 d1Var = new d1(this);
        j0 j0Var = d1Var.f351562c;
        r0 r0Var = j0Var.f351602l;
        if (r0Var != null) {
            r0Var.b(d1Var);
        }
        RemoteViews remoteViewsE = r0Var != null ? r0Var.e(d1Var) : null;
        int i16 = Build.VERSION.SDK_INT;
        Notification.Builder builder = d1Var.f351561b;
        if (i16 >= 26) {
            notificationA = s0.a(builder);
        } else {
            Notification notificationA2 = s0.a(builder);
            int i17 = d1Var.f351564e;
            if (i17 != 0) {
                if (v0.f(notificationA2) != null && (notificationA2.flags & 512) != 0 && i17 == 2) {
                    notificationA2.sound = null;
                    notificationA2.vibrate = null;
                    notificationA2.defaults = notificationA2.defaults & (-2) & (-3);
                }
                if (v0.f(notificationA2) != null && (notificationA2.flags & 512) == 0 && i17 == 1) {
                    notificationA2.sound = null;
                    notificationA2.vibrate = null;
                    notificationA2.defaults = notificationA2.defaults & (-2) & (-3);
                }
            }
            notificationA = notificationA2;
        }
        if (remoteViewsE != null) {
            notificationA.contentView = remoteViewsE;
        } else {
            RemoteViews remoteViews = j0Var.f351611u;
            if (remoteViews != null) {
                notificationA.contentView = remoteViews;
            }
        }
        if (r0Var != null && (remoteViewsD = r0Var.d(d1Var)) != null) {
            notificationA.bigContentView = remoteViewsD;
        }
        if (r0Var != null && (remoteViewsF = j0Var.f351602l.f(d1Var)) != null) {
            notificationA.headsUpContentView = remoteViewsF;
        }
        if (r0Var != null && (bundle = notificationA.extras) != null) {
            r0Var.a(bundle);
        }
        return notificationA;
    }

    public j0 e(boolean z16) {
        h(16, z16);
        return this;
    }

    public j0 f(CharSequence charSequence) {
        this.f351596f = d(charSequence);
        return this;
    }

    public j0 g(CharSequence charSequence) {
        this.f351595e = d(charSequence);
        return this;
    }

    public final void h(int i16, boolean z16) {
        Notification notification = this.B;
        if (z16) {
            notification.flags = i16 | notification.flags;
        } else {
            notification.flags = (~i16) & notification.flags;
        }
    }

    public j0 i(PendingIntent pendingIntent, boolean z16) {
        this.f351598h = pendingIntent;
        h(128, z16);
        return this;
    }

    public j0 j(Bitmap bitmap) throws Resources.NotFoundException {
        IconCompat iconCompat;
        if (bitmap == null) {
            iconCompat = null;
        } else {
            if (Build.VERSION.SDK_INT < 27) {
                Resources resources = this.f351591a.getResources();
                int dimensionPixelSize = resources.getDimensionPixelSize(R.dimen.f37070sm);
                int dimensionPixelSize2 = resources.getDimensionPixelSize(R.dimen.f37069sl);
                if (bitmap.getWidth() > dimensionPixelSize || bitmap.getHeight() > dimensionPixelSize2) {
                    double dMin = Math.min(dimensionPixelSize / Math.max(1, bitmap.getWidth()), dimensionPixelSize2 / Math.max(1, bitmap.getHeight()));
                    bitmap = Bitmap.createScaledBitmap(bitmap, (int) Math.ceil(bitmap.getWidth() * dMin), (int) Math.ceil(bitmap.getHeight() * dMin), true);
                }
            }
            PorterDuff.Mode mode = IconCompat.f6711k;
            bitmap.getClass();
            IconCompat iconCompat2 = new IconCompat(1);
            iconCompat2.f6713b = bitmap;
            iconCompat = iconCompat2;
        }
        this.f351599i = iconCompat;
        return this;
    }

    public j0 k(Uri uri) {
        Notification notification = this.B;
        notification.sound = uri;
        notification.audioStreamType = -1;
        notification.audioAttributes = i0.a(i0.e(i0.c(i0.b(), 4), 5));
        return this;
    }

    public j0 l(r0 r0Var) {
        if (this.f351602l != r0Var) {
            this.f351602l = r0Var;
            if (r0Var != null && r0Var.f351649a != this) {
                r0Var.f351649a = this;
                l(r0Var);
            }
        }
        return this;
    }

    public j0 m(CharSequence charSequence) {
        this.B.tickerText = d(charSequence);
        return this;
    }
}
