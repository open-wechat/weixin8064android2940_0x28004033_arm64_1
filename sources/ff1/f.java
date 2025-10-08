package ff1;

import android.app.Activity;
import android.view.View;
import android.view.ViewGroup;
import android.view.Window;
import android.widget.FrameLayout;
import android.widget.TextView;
import bv4.n0;
import com.tencent.mm.R;
import com.tencent.mm.plugin.audio.comment.view.BizCommentFooter;
import com.tencent.mm.plugin.finder.storage.a20;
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
    public Activity f228650a;

    /* renamed from: b, reason: collision with root package name */
    public z3 f228651b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f228652c;

    /* renamed from: d, reason: collision with root package name */
    public BizCommentFooter f228653d;

    /* renamed from: e, reason: collision with root package name */
    public FrameLayout f228654e;

    /* renamed from: f, reason: collision with root package name */
    public int f228655f;

    /* renamed from: g, reason: collision with root package name */
    public int f228656g;

    /* renamed from: h, reason: collision with root package name */
    public FinderCommentInfo f228657h;

    /* renamed from: i, reason: collision with root package name */
    public boolean f228658i;

    /* renamed from: j, reason: collision with root package name */
    public boolean f228659j;

    /* renamed from: k, reason: collision with root package name */
    public hf1.a f228660k;

    /* renamed from: l, reason: collision with root package name */
    public final g f228661l;

    public f() {
        ((a7) ((k0) n0.c(k0.class))).getClass();
        this.f228656g = a20.f118939a.W0();
        this.f228661l = h.a(new b(this));
    }

    public static final void a(f fVar, CommentInputRequest commentInputRequest) {
        fVar.getClass();
        m2.j("MicroMsg.BizCommentController", "addCommentInputView", null);
        Activity activity = fVar.f228650a;
        if (activity == null) {
            return;
        }
        fVar.f228655f = nk.c(activity);
        FrameLayout frameLayout = new FrameLayout(activity);
        frameLayout.setBackgroundColor(activity.getResources().getColor(R.color.a9e));
        fVar.f228654e = frameLayout;
        FrameLayout frameLayoutD = fVar.d();
        if (frameLayoutD != null) {
            FrameLayout frameLayout2 = fVar.f228654e;
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            layoutParams.bottomMargin = fVar.f228655f;
            frameLayoutD.addView(frameLayout2, layoutParams);
        }
        BizCommentFooter bizCommentFooter = (BizCommentFooter) ad.b(activity).inflate(R.layout.dya, fVar.f228654e).findViewById(R.id.eat);
        fVar.f228653d = bizCommentFooter;
        if (bizCommentFooter != null) {
            bizCommentFooter.setVisibility(fVar.f228658i ? 0 : 4);
            bizCommentFooter.setBackgroundColor(activity.getResources().getColor(R.color.a9e));
            bizCommentFooter.setAutoHideWithKeyboard(!fVar.f228658i);
            bizCommentFooter.setCommentFooterStateListener((a) ((n) fVar.f228661l).getValue());
            bizCommentFooter.setHideExtraTranslationY(0.0f);
            fVar.h(commentInputRequest);
            Activity activity2 = fVar.f228650a;
            if (activity2 != null) {
                z3 z3Var = fVar.f228651b;
                if (z3Var != null) {
                    z3Var.d();
                }
                fVar.f228651b = null;
                fVar.f228651b = new z3(activity2);
                z3 z3Var2 = fVar.f228651b;
                if (z3Var2 != null) {
                    z3Var2.f197543b = fVar.f228653d;
                }
                z3 z3Var3 = fVar.f228651b;
                if (z3Var3 != null) {
                    z3Var3.e();
                }
            }
        }
        BizCommentFooter bizCommentFooter2 = fVar.f228653d;
        if (bizCommentFooter2 == null) {
            return;
        }
        ViewGroup.LayoutParams layoutParams2 = bizCommentFooter2.getLayoutParams();
        if (layoutParams2 instanceof ViewGroup.MarginLayoutParams) {
            ((ViewGroup.MarginLayoutParams) layoutParams2).bottomMargin = fVar.f228655f;
        }
        bizCommentFooter2.setLayoutParams(layoutParams2);
    }

    public static final void b(f fVar) {
        TextView replyBtn;
        m2.j("MicroMsg.BizCommentController", "hideCommentInputView " + fVar.f(), null);
        if (fVar.f()) {
            fVar.f228652c = false;
            BizCommentFooter bizCommentFooter = fVar.f228653d;
            if (bizCommentFooter != null) {
                int i16 = bizCommentFooter.footerMode;
                if (i16 == 1) {
                    bizCommentFooter.k(true);
                } else if (i16 == 2) {
                    bizCommentFooter.n(false);
                }
            }
        }
        BizCommentFooter bizCommentFooter2 = fVar.f228653d;
        MMEditText editText = bizCommentFooter2 != null ? bizCommentFooter2.getEditText() : null;
        if (editText != null) {
            editText.setText((CharSequence) null);
        }
        BizCommentFooter bizCommentFooter3 = fVar.f228653d;
        if (bizCommentFooter3 != null) {
            bizCommentFooter3.h("", "", null);
        }
        BizCommentFooter bizCommentFooter4 = fVar.f228653d;
        if (bizCommentFooter4 != null && (replyBtn = bizCommentFooter4.getReplyBtn()) != null) {
            replyBtn.setText(R.string.n3o);
        }
        fVar.g();
    }

    public static final void c(f fVar, FinderCommentInfo finderCommentInfo, boolean z16) {
        TextView replyBtn;
        float f86968v;
        int i16;
        BizCommentFooter bizCommentFooter = fVar.f228653d;
        if (bizCommentFooter != null) {
            if (z16) {
                if (fVar.f228658i) {
                    f86968v = bizCommentFooter.getF86968v();
                    i16 = fVar.f228655f;
                } else {
                    f86968v = bizCommentFooter.getF86968v() + bizCommentFooter.getEditLayoutMinHeight();
                    i16 = fVar.f228655f;
                }
                bizCommentFooter.setTranslationY(f86968v + i16);
            }
            if (finderCommentInfo != null) {
                int i17 = fVar.f228656g;
                ((w6) ((f5) n0.c(f5.class))).getClass();
                s.c(a3.f181960a, i17);
                String username = finderCommentInfo.getUsername();
                String nickname = finderCommentInfo.getNickname();
                ((w6) ((f5) n0.c(f5.class))).getClass();
                String strMa = ((d2) ((pa) n0.c(pa.class))).ma(username, nickname, false);
                bizCommentFooter.g(bizCommentFooter.lastFromName, " " + bizCommentFooter.getResources().getString(R.string.n3q, strMa), null, true);
            } else {
                bizCommentFooter.h("", "", null);
            }
            boolean z17 = finderCommentInfo != null;
            BizCommentFooter bizCommentFooter2 = fVar.f228653d;
            if (bizCommentFooter2 == null || (replyBtn = bizCommentFooter2.getReplyBtn()) == null) {
                return;
            }
            replyBtn.setText(z17 ? R.string.f46513y0 : R.string.n3o);
        }
    }

    public final FrameLayout d() {
        Window window;
        Activity activity = this.f228650a;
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
        m2.o("MicroMsg.BizCommentController", "internalRemoveCommentInputView", new Object[0]);
        FrameLayout frameLayoutD = d();
        if (frameLayoutD != null) {
            frameLayoutD.removeView(this.f228654e);
        }
        this.f228654e = null;
        this.f228653d = null;
    }

    public final boolean f() {
        return (!this.f228652c || this.f228653d == null || this.f228654e == null) ? false : true;
    }

    public final void g() {
        m2.o("MicroMsg.BizCommentController", "removeCommentInputViewIfNeeded", new Object[0]);
        if (this.f228658i) {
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
            com.tencent.mm.plugin.audio.comment.view.BizCommentFooter r0 = r7.f228653d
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
            r7.f228656g = r1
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
            r7.f228656g = r1
            goto L49
        L3e:
            int r1 = r7.f228656g
            r0.setScene(r1)
            goto L49
        L44:
            int r1 = r7.f228656g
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
            ff1.e r8 = new ff1.e
            r8.<init>(r7)
            r0.setSwitchSceneListener(r8)
        L70:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: ff1.f.h(com.tencent.pigeon.ting.CommentInputRequest):void");
    }
}
