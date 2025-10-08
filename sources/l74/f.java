package l74;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.finder.storage.a20;
import com.tencent.mm.plugin.ting.comment.view.TingCommentFooter;
import com.tencent.mm.protocal.protobuf.FinderCommentInfo;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.ad;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.tools.z3;
import com.tencent.mm.ui.widget.MMEditText;
import com.tencent.pigeon.ting.CommentInputRequest;
import dz0.a7;
import dz0.d2;
import dz0.pa;
import dz0.w6;
import j42.s;
import m00.k0;
import oh5.g;
import oh5.h;
import oh5.n;
import pp2.f5;

/* loaded from: classes3.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    public Activity f296464a;

    /* renamed from: b, reason: collision with root package name */
    public z3 f296465b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f296466c;

    /* renamed from: d, reason: collision with root package name */
    public TingCommentFooter f296467d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f296468e;

    /* renamed from: f, reason: collision with root package name */
    public int f296469f;

    /* renamed from: g, reason: collision with root package name */
    public int f296470g;

    /* renamed from: h, reason: collision with root package name */
    public FinderCommentInfo f296471h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f296472i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f296473j;

    /* renamed from: k, reason: collision with root package name */
    public n74.a f296474k;

    /* renamed from: l, reason: collision with root package name */
    public final g f296475l;

    public f() {
        ((a7) ((k0) n0.c(k0.class))).getClass();
        this.f296470g = a20.f118939a.W0();
        this.f296475l = h.a(new b(this));
    }

    public static final void a(f fVar, CommentInputRequest commentInputRequest) {
        fVar.getClass();
        m2.j("MicroMsg.TingCommentController", "addCommentInputView", null);
        Activity activity = fVar.f296464a;
        if (activity == null) {
            return;
        }
        fVar.f296469f = nk.c(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setBackgroundColor(activity.getResources().getColor(R.color.a9e));
        fVar.f296468e = frameLayout;
        FrameLayout frameLayoutD = fVar.d();
        if (frameLayoutD != null) {
            FrameLayout frameLayout2 = fVar.f296468e;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            layoutParams.bottomMargin = fVar.f296469f;
            frameLayoutD.addView(frameLayout2, layoutParams);
        }
        TingCommentFooter tingCommentFooter = (TingCommentFooter) ad.b(activity).inflate(R.layout.f45562d11, fVar.f296468e).findViewById(R.id.eat);
        fVar.f296467d = tingCommentFooter;
        if (tingCommentFooter != null) {
            tingCommentFooter.setVisibility(fVar.f296472i ? 0 : 4);
            tingCommentFooter.setBackgroundColor(activity.getResources().getColor(R.color.a9e));
            tingCommentFooter.setAutoHideWithKeyboard(!fVar.f296472i);
            tingCommentFooter.setCommentFooterStateListener((a) ((n) fVar.f296475l).getValue());
            tingCommentFooter.setHideExtraTranslationY(0.0f);
            fVar.h(commentInputRequest);
            Activity activity2 = fVar.f296464a;
            if (activity2 != null) {
                z3 z3Var = fVar.f296465b;
                if (z3Var != null) {
                    z3Var.d();
                }
                fVar.f296465b = null;
                fVar.f296465b = new z3(activity2);
                z3 z3Var2 = fVar.f296465b;
                if (z3Var2 != null) {
                    z3Var2.f197543b = fVar.f296467d;
                }
                z3 z3Var3 = fVar.f296465b;
                if (z3Var3 != null) {
                    z3Var3.e();
                }
            }
        }
        TingCommentFooter tingCommentFooter2 = fVar.f296467d;
        if (tingCommentFooter2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = tingCommentFooter2.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = fVar.f296469f;
        }
        tingCommentFooter2.setLayoutParams(layoutParams2);
    }

    public static final void b(f fVar) {
        TextView replyBtn;
        m2.j("MicroMsg.TingCommentController", "hideCommentInputView " + fVar.f(), null);
        if (fVar.f()) {
            fVar.f296466c = false;
            TingCommentFooter tingCommentFooter = fVar.f296467d;
            if (tingCommentFooter != null) {
                int i16 = tingCommentFooter.footerMode;
                if (i16 == 1) {
                    tingCommentFooter.k(true);
                } else if (i16 == 2) {
                    tingCommentFooter.n(false);
                }
            }
        }
        TingCommentFooter tingCommentFooter2 = fVar.f296467d;
        MMEditText editText = tingCommentFooter2 != null ? tingCommentFooter2.getEditText() : null;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        TingCommentFooter tingCommentFooter3 = fVar.f296467d;
        if (tingCommentFooter3 != null) {
            tingCommentFooter3.h("", "", null);
        }
        TingCommentFooter tingCommentFooter4 = fVar.f296467d;
        if (tingCommentFooter4 != null && (replyBtn = tingCommentFooter4.getReplyBtn()) != null) {
            replyBtn.setText(R.string.jyk);
        }
        fVar.g();
    }

    public static final void c(f fVar, FinderCommentInfo finderCommentInfo, boolean z16) {
        TextView replyBtn;
        float f164686v;
        int i16;
        TingCommentFooter tingCommentFooter = fVar.f296467d;
        if (tingCommentFooter != null) {
            if (z16) {
                if (fVar.f296472i) {
                    f164686v = tingCommentFooter.getF164686v();
                    i16 = fVar.f296469f;
                } else {
                    f164686v = tingCommentFooter.getF164686v() + tingCommentFooter.getEditLayoutMinHeight();
                    i16 = fVar.f296469f;
                }
                tingCommentFooter.setTranslationY(f164686v + i16);
            }
            if (finderCommentInfo != null) {
                int i17 = fVar.f296470g;
                ((w6) ((f5) n0.c(f5.class))).getClass();
                s.c(a3.f181960a, i17);
                String username = finderCommentInfo.getUsername();
                String nickname = finderCommentInfo.getNickname();
                ((w6) ((f5) n0.c(f5.class))).getClass();
                String strMa = ((d2) ((pa) n0.c(pa.class))).ma(username, nickname, false);
                tingCommentFooter.g(tingCommentFooter.lastFromName, " " + tingCommentFooter.getResources().getString(R.string.jyo, strMa), null, true);
            } else {
                tingCommentFooter.h("", "", null);
            }
            boolean z17 = finderCommentInfo != null;
            TingCommentFooter tingCommentFooter2 = fVar.f296467d;
            if (tingCommentFooter2 == null || (replyBtn = tingCommentFooter2.getReplyBtn()) == null) {
                return;
            }
            replyBtn.setText(z17 ? R.string.f46513y0 : R.string.jyk);
        }
    }

    public final FrameLayout d() {
        Window window;
        Activity activity = this.f296464a;
        if (!(activity instanceof MMActivity)) {
            return null;
        }
        MMActivity mMActivity = activity instanceof MMActivity ? (MMActivity) activity : null;
        View decorView = (mMActivity == null || (window = mMActivity.getWindow()) == null) ? null : window.getDecorView();
        if (decorView instanceof FrameLayout) {
            return (FrameLayout) decorView;
        }
        return null;
    }

    public final void e() {
        m2.o("MicroMsg.TingCommentController", "internalRemoveCommentInputView", new Object[0]);
        FrameLayout frameLayoutD = d();
        if (frameLayoutD != null) {
            frameLayoutD.removeView(this.f296468e);
        }
        this.f296468e = null;
        this.f296467d = null;
    }

    public final boolean f() {
        return (!this.f296466c || this.f296467d == null || this.f296468e == null) ? false : true;
    }

    public final void g() {
        m2.o("MicroMsg.TingCommentController", "removeCommentInputViewIfNeeded", new Object[0]);
        if (this.f296472i) {
            return;
        }
        e();
    }

    /* JADX WARN: Removed duplicated region for block: B:24:0x005e  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void h(com.tencent.pigeon.ting.CommentInputRequest r8) {
        /*
            r7 = this;
            com.tencent.mm.plugin.ting.comment.view.TingCommentFooter r0 = r7.f296467d
            if (r0 == 0) goto L70
            java.lang.Long r1 = r8.getUseIdentityType()
            r2 = 1
            if (r1 == 0) goto L44
            java.lang.Long r1 = r8.getUseIdentityType()
            if (r1 != 0) goto L12
            goto L27
        L12:
            long r3 = r1.longValue()
            r5 = 2
            int r3 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r3 != 0) goto L27
            r1 = 2
            r0.setScene(r1)
            int r1 = r0.getScene()
            r7.f296470g = r1
            goto L49
        L27:
            if (r1 != 0) goto L2a
            goto L3e
        L2a:
            long r3 = r1.longValue()
            r5 = 3
            int r1 = (r3 > r5 ? 1 : (r3 == r5 ? 0 : -1))
            if (r1 != 0) goto L3e
            r0.setScene(r2)
            int r1 = r0.getScene()
            r7.f296470g = r1
            goto L49
        L3e:
            int r1 = r7.f296470g
            r0.setScene(r1)
            goto L49
        L44:
            int r1 = r7.f296470g
            r0.setScene(r1)
        L49:
            java.lang.Boolean r1 = r8.getCanSwitch()
            r3 = 0
            if (r1 == 0) goto L5e
            java.lang.Boolean r8 = r8.getCanSwitch()
            kotlin.jvm.internal.o.d(r8)
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L5e
            goto L5f
        L5e:
            r2 = r3
        L5f:
            r0.setBanSwitchScene(r2)
            r0.l(r3)
            r0.m(r3)
            l74.e r8 = new l74.e
            r8.<init>(r7)
            r0.setSwitchSceneListener(r8)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: l74.f.h(com.tencent.pigeon.ting.CommentInputRequest):void");
    }
}
