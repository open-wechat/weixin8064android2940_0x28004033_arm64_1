package va3;

import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.widget.FrameLayout;
import android.widget.ImageView;
import b32.a1;
import com.tencent.mm.plugin.finder.storage.FinderItem;
import com.tencent.mm.plugin.finder.storage.v40;
import com.tencent.mm.protocal.protobuf.FinderContact;
import com.tencent.mm.sdk.platformtools.da;
import com.tencent.mm.sdk.platformtools.m2;
import dz0.w6;
import f74.k8;
import g32.w3;
import gf5.kb0;
import gf5.vc0;
import java.util.Map;
import oe2.o1;
import oe2.p1;
import pp2.f5;
import pp2.gb;
import s44.o0;
import vj.h9;
import vj.i9;
import wk5.n0;
import wq4.i72;
import wq4.rh4;

/* loaded from: classes9.dex */
public final class v extends o0 {

    /* renamed from: c, reason: collision with root package name */
    public i72 f380686c;

    /* renamed from: d, reason: collision with root package name */
    public rh4 f380687d;

    /* renamed from: e, reason: collision with root package name */
    public String f380688e;

    /* renamed from: f, reason: collision with root package name */
    public final /* synthetic */ w f380689f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public v(String str, w wVar) {
        super(str);
        this.f380689f = wVar;
    }

    @Override // s44.o0
    public boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        String str = this.f380688e;
        if (str == null || n0.K(str)) {
            return false;
        }
        Intent intent = new Intent();
        boolean zB = kotlin.jvm.internal.o.b(this.f380688e, np2.c.e(context));
        intent.putExtra("finder_username", this.f380688e);
        a1 a1Var = a1.f11528a;
        if (zB) {
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1Var.u(context, intent, 20, 2);
        } else {
            ((w6) ((f5) bv4.n0.c(f5.class))).Rb(20, 2, 32, intent);
            ((f5) bv4.n0.c(f5.class)).getClass();
            a1Var.t(context, intent);
        }
        return true;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        Object[] objArr;
        kotlin.jvm.internal.o.g(context, "context");
        boolean z16 = false;
        int i16 = bundle != null ? bundle.getInt("STATUS_EXPOSED_SCENE") : 0;
        j jVar = this.f380689f.f380691d;
        e64.j0 j0Var = this.f351847b;
        jVar.getClass();
        if (j0Var != null && kotlin.jvm.internal.o.b(j0Var.f219189d, "1")) {
            if (gp.b.C(context)) {
                return true;
            }
            Map mapC = da.c(j0Var.f219191f, "MusicVideoStatusOpenParams", null);
            if (mapC != null) {
                try {
                    i72 i72Var = new i72();
                    k.a(i72Var, ".MusicVideoStatusOpenParams", mapC);
                    rh4 rh4VarB = gb.b(".MusicVideoStatusOpenParams", mapC);
                    i72Var.getString(12);
                    rh4VarB.getString(6);
                    i72Var.getString(13);
                    rh4VarB.getString(9);
                    i9 i9Var = (i9) bv4.n0.c(i9.class);
                    String strB = k.b(j0Var, i72Var);
                    k8 k8Var = (k8) i9Var;
                    kb0 kb0VarHb = k8Var.Hb();
                    String strB2 = kb0VarHb != null ? kb0VarHb.b() : null;
                    if (strB2 == null) {
                        strB2 = "";
                    }
                    boolean zB = kotlin.jvm.internal.o.b(strB2, strB);
                    kb0 kb0VarB = v40.f120541a.b(i72Var, strB);
                    vc0 vc0Var = vc0.TingScene_TextState;
                    x74.e eVar = new x74.e(null, 0, 2001, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                    if (zB && k8Var.Sa()) {
                        m2.j("MusicPlayerJumper", "Ting-Trace state same ClientId paused, resume", null);
                        k8Var.Mb();
                    } else if (zB && k8Var.Pa()) {
                        m2.j("MusicPlayerJumper", "Ting-Trace state same ClientId available, do nothing", null);
                    } else {
                        String strB3 = kb0VarB.b();
                        kotlin.jvm.internal.o.f(strB3, "getClientId(...)");
                        k8Var.ob(strB3, kb0VarB, eVar);
                        m2.j("MusicPlayerJumper", "Ting-Trace state jump do play", null);
                    }
                    Bundle bundle2 = new Bundle();
                    if (i16 == 8 || i16 == 9) {
                        bundle2.putBoolean("key_not_add_floatball_exit", true);
                    }
                    objArr = null;
                    try {
                        h9.d(k8Var.Ka(), context, false, kb0VarB, eVar, null, bundle2, vc0Var, null, 146, null);
                        return true;
                    } catch (Exception e16) {
                        e = e16;
                        m2.e("MusicPlayerJumper", "process StatusJumpInfo fail:" + e.getLocalizedMessage(), objArr);
                        z16 = true;
                        return z16;
                    }
                } catch (Exception e17) {
                    e = e17;
                    objArr = null;
                }
            }
            z16 = true;
        }
        return z16;
    }

    @Override // s44.o0
    public CharSequence f() {
        rh4 rh4Var = this.f380687d;
        String string = rh4Var != null ? rh4Var.getString(3) : null;
        return string == null ? "" : string;
    }

    @Override // s44.o0
    public String h() {
        String string;
        StringBuilder sb6 = new StringBuilder();
        i72 i72Var = this.f380686c;
        if (i72Var == null || (string = i72Var.getString(5)) == null) {
            string = "";
        }
        sb6.append(string);
        sb6.append('|');
        rh4 rh4Var = this.f380687d;
        sb6.append(rh4Var != null ? rh4Var.getString(0) : null);
        return sb6.toString();
    }

    @Override // s44.o0
    public /* bridge */ /* synthetic */ CharSequence i() {
        return "";
    }

    @Override // s44.o0
    public boolean j() {
        return true;
    }

    @Override // s44.o0
    public void m(String str, e64.j0 j0Var) {
        String str2;
        super.m(str, j0Var);
        this.f380688e = null;
        if (j0Var != null) {
            try {
                str2 = j0Var.f219191f;
            } catch (Throwable unused) {
                return;
            }
        } else {
            str2 = null;
        }
        Map mapC = da.c(str2, "MusicVideoStatusOpenParams", null);
        if (mapC != null) {
            i72 i72Var = new i72();
            k.a(i72Var, ".MusicVideoStatusOpenParams", mapC);
            this.f380686c = i72Var;
            this.f380687d = gb.b(".MusicVideoStatusOpenParams", mapC);
        }
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean o(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        rh4 rh4Var = this.f380687d;
        boolean z16 = false;
        if (rh4Var != null) {
            long jY = ah0.v.Y(rh4Var.getString(0));
            z16 = true;
            String string = rh4Var.getString(1);
            FinderItem finderItemH = cl2.k.f24702a.h(jY);
            if (finderItemH != null) {
                FinderContact contact = finderItemH.getFeedObject().getContact();
                String headUrl = contact != null ? contact.getHeadUrl() : null;
                this.f380688e = finderItemH.getUserName();
                r(container, headUrl);
            } else {
                Context context = container.getContext();
                kotlin.jvm.internal.o.f(context, "getContext(...)");
                new w3(jY, string, 43, 1, np2.c.e(context), true, null, null, 0L, null, false, false, null, null, 0, null, false, null, null, null, null, null, 0, 0, null, null, 67100608, null).j().i(new r(this, container));
            }
        }
        return z16;
    }

    @Override // s44.o0
    public boolean q(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        w wVar = this.f380689f;
        if (!wVar.f380692e) {
            return true;
        }
        wVar.f380692e = false;
        i72 i72Var = this.f380686c;
        String string = i72Var != null ? i72Var.getString(8) : null;
        if (string == null || n0.K(string)) {
            return false;
        }
        ImageView imageView = (ImageView) container.findViewWithTag("Finder.TextStatusProvider");
        if (imageView == null) {
            imageView = new ImageView(container.getContext());
            imageView.setTag("Finder.TextStatusProvider");
            container.removeAllViews();
            container.addView(imageView);
        }
        imageView.setScaleType(ImageView.ScaleType.CENTER_CROP);
        imageView.post(new u(string, imageView));
        return true;
    }

    public final void r(FrameLayout frameLayout, String str) {
        ImageView imageView = (ImageView) frameLayout.findViewWithTag("Finder.TextStatusProvider");
        if (imageView == null) {
            imageView = new ImageView(frameLayout.getContext());
        }
        frameLayout.removeAllViews();
        frameLayout.addView(imageView);
        p1 p1Var = p1.f319052a;
        p1Var.a().c(new oe2.w(str, null, 2, null), imageView, p1Var.h(o1.f319029h));
    }
}
