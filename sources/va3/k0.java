package va3;

import android.content.Context;
import android.os.Bundle;
import android.util.Base64;
import android.widget.FrameLayout;
import android.widget.ImageView;
import bv4.n0;
import com.tencent.mm.feature.textstatus.StatusThirdShareFeatureService;
import com.tencent.mm.sdk.platformtools.m2;
import gf5.fz;
import gf5.kb0;
import gf5.vc0;
import java.util.ArrayList;
import java.util.Iterator;
import s44.o0;
import vj.n6;
import vj.o6;
import wq4.v06;

/* loaded from: classes9.dex */
public final class k0 extends o0 {

    /* renamed from: c */
    public e64.j0 f380649c;

    /* renamed from: d */
    public String f380650d;

    /* renamed from: e */
    public final v06 f380651e;

    /* renamed from: f */
    public final /* synthetic */ l0 f380652f;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public k0(String str, l0 l0Var) {
        super(str);
        this.f380652f = l0Var;
        this.f380651e = new v06();
    }

    @Override // s44.o0
    public boolean b(Context context) {
        kotlin.jvm.internal.o.g(context, "context");
        return false;
    }

    @Override // s44.o0
    public boolean d(Context context, Bundle bundle) {
        fz fzVarD;
        kotlin.jvm.internal.o.g(context, "context");
        int i16 = bundle != null ? bundle.getInt("STATUS_EXPOSED_SCENE") : 0;
        j jVar = this.f380652f.f380655d;
        String str = this.f380650d;
        e64.j0 j0Var = this.f380649c;
        jVar.getClass();
        if (!kotlin.jvm.internal.o.b(j0Var != null ? j0Var.f219189d : null, "15")) {
            return false;
        }
        if (gp.b.C(context)) {
            m2.e("MusicPlayerJumper", "doJumpTing checkVoiceUsingAndShowToast true", null);
        } else {
            v06 v06Var = new v06();
            try {
                v06Var.parseFrom(Base64.decode(j0Var.f219192g, 2));
            } catch (Exception e16) {
                m2.e("MusicPlayerJumper", "parseFrom StatusFooterJumpListen exp: %s", e16.getMessage());
            }
            String str2 = v06Var.f412142d;
            if (!(str2 == null || str2.length() == 0)) {
                ((StatusThirdShareFeatureService) ((ja0.g0) n0.c(ja0.g0.class))).Ba(false);
                o6 o6Var = (o6) n0.c(o6.class);
                kotlin.jvm.internal.o.d(o6Var);
                kb0 kb0VarT1 = o6.t1(o6Var, null, null, null, null, 15, null);
                String listenId = (kb0VarT1 == null || (fzVarD = kb0VarT1.d()) == null) ? null : fzVarD.getListenId();
                if (listenId == null) {
                    listenId = "";
                }
                boolean zB = kotlin.jvm.internal.o.b(listenId, str2);
                if (zB && o6.Uf(o6Var, null, null, null, null, 15, null)) {
                    m2.j("MusicPlayerJumper", "Ting-Trace state same listenId paused, resume", null);
                    o6.c5(o6Var, null, null, null, null, 15, null);
                } else if (zB && o6.Ef(o6Var, null, null, null, null, 15, null)) {
                    m2.j("MusicPlayerJumper", "Ting-Trace state same listenId available, do nothing", null);
                } else {
                    kotlin.jvm.internal.o.d(str2);
                    vc0 vc0Var = vc0.TingScene_UnDefined;
                    x74.e eVar = new x74.e(null, 0, 2001, false, null, null, 0, 0, false, false, null, null, null, null, null, null, false, false, null, null, false, null, false, 8388603, null);
                    if (str != null) {
                        eVar.f421313s.f421321d.put("textstatus", str);
                    }
                    f74.a aVar = (f74.a) o6Var;
                    ArrayList arrayList = aVar.f226583d;
                    if (arrayList == null) {
                        kotlin.jvm.internal.o.o("mImplList");
                        throw null;
                    }
                    Iterator it = arrayList.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            n6 n6Var = (n6) it.next();
                            if (n6Var.m(null, str2, null, null)) {
                                n6Var.l(str2, eVar);
                                break;
                            }
                        } else {
                            n6 n6Var2 = aVar.f226584e;
                            if (n6Var2 == null) {
                                kotlin.jvm.internal.o.o("mFallbackImpl");
                                throw null;
                            }
                            ((f74.h) n6Var2).l(str2, eVar);
                        }
                    }
                    m2.j("MusicPlayerJumper", "Ting-Trace state jump do play", null);
                }
                Bundle bundle2 = new Bundle();
                if (i16 == 8 || i16 == 9) {
                    bundle2.putBoolean("key_not_add_floatball_exit", true);
                }
                m2.j("MusicPlayerJumper", "Ting-Trace state jump goToTingPlayerActivity", null);
                o6.y7(o6Var, context, false, null, null, null, bundle2, vc0.TingScene_TextState, null, null, null, str2, 926, null);
                return true;
            }
            m2.e("MusicPlayerJumper", "fail jump ting, listenId is null", null);
        }
        return true;
    }

    @Override // s44.o0
    public /* bridge */ /* synthetic */ CharSequence f() {
        return "";
    }

    @Override // s44.o0
    public String h() {
        return "";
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
        this.f380649c = j0Var;
        this.f380650d = str;
        if (kotlin.jvm.internal.o.b(j0Var != null ? j0Var.f219189d : null, "15")) {
            try {
                this.f380651e.parseFrom(Base64.decode(j0Var.f219192g, 2));
            } catch (Exception e16) {
                m2.e("MicroMsg.TingStatusService", "getOftenRead exp: %s", e16.getMessage());
            }
        }
    }

    @Override // s44.o0
    public void n() {
    }

    @Override // s44.o0
    public boolean o(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        return false;
    }

    @Override // s44.o0
    public boolean q(FrameLayout container) {
        kotlin.jvm.internal.o.g(container, "container");
        l0 l0Var = this.f380652f;
        if (!l0Var.f380656e) {
            return true;
        }
        l0Var.f380656e = false;
        String str = this.f380651e.f412143e;
        if (str == null || wk5.n0.K(str)) {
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
        imageView.post(new j0(str, imageView));
        return true;
    }
}
