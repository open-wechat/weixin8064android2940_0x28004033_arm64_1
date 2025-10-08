package com.tencent.mm.plugin.radar.ui;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.view.animation.AnimationSet;
import android.view.animation.ScaleAnimation;
import android.view.animation.TranslateAnimation;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.RelativeLayout;
import android.widget.TextView;
import ch3.e;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.tencent.mm.R;
import com.tencent.mm.storage.d3;
import com.tencent.mm.ui.base.MMLimitedClearEditText;
import com.tencent.mm.ui.widget.dialog.g0;
import dh3.e1;
import dh3.f;
import dh3.h;
import dh3.m;
import ie0.a;
import java.util.ArrayList;
import java.util.Collections;
import je0.c;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import oh5.g;
import wq4.n65;

@Metadata(d1 = {"\u0000Z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0010\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0003\u0018\u00002\u00020\u0001:\u0001\u0002B\u0019\b\u0016\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u00a2\u0006\u0004\b>\u0010?B!\b\u0016\u0012\u0006\u0010;\u001a\u00020:\u0012\u0006\u0010=\u001a\u00020<\u0012\u0006\u0010A\u001a\u00020@\u00a2\u0006\u0004\b>\u0010BJ\u000e\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002R\u001b\u0010\u000b\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0007\u0010\b\u001a\u0004\b\t\u0010\nR\u001b\u0010\u0010\u001a\u00020\f8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\r\u0010\b\u001a\u0004\b\u000e\u0010\u000fR\u001b\u0010\u0013\u001a\u00020\u00068BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0011\u0010\b\u001a\u0004\b\u0012\u0010\nR\u001b\u0010\u0018\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0015\u0010\b\u001a\u0004\b\u0016\u0010\u0017R\u001b\u0010\u001d\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001a\u0010\b\u001a\u0004\b\u001b\u0010\u001cR\u001b\u0010 \u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u001e\u0010\b\u001a\u0004\b\u001f\u0010\u001cR\u001b\u0010#\u001a\u00020\u00148BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b!\u0010\b\u001a\u0004\b\"\u0010\u0017R\u001b\u0010&\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b$\u0010\b\u001a\u0004\b%\u0010\u001cR\u001b\u0010)\u001a\u00020\u00198BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b'\u0010\b\u001a\u0004\b(\u0010\u001cR$\u00101\u001a\u0004\u0018\u00010*8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b+\u0010,\u001a\u0004\b-\u0010.\"\u0004\b/\u00100R$\u00109\u001a\u0004\u0018\u0001028\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b3\u00104\u001a\u0004\b5\u00106\"\u0004\b7\u00108\u00a8\u0006C"}, d2 = {"Lcom/tencent/mm/plugin/radar/ui/RadarMemberView;", "Landroid/widget/RelativeLayout;", "Ldh3/e;", ServiceSpecificExtraArgs.CastExtraArgs.LISTENER, "Loh5/f0;", "setListener", "Landroid/view/View;", "e", "Loh5/g;", "getAvatarHolder", "()Landroid/view/View;", "avatarHolder", "Landroid/widget/ImageView;", "f", "getAvatarCopy", "()Landroid/widget/ImageView;", "avatarCopy", "g", "getAvatarCopyContainer", "avatarCopyContainer", "Landroid/widget/Button;", "h", "getConfirmBtn", "()Landroid/widget/Button;", "confirmBtn", "Landroid/widget/TextView;", "i", "getConfirmBtnDisabled", "()Landroid/widget/TextView;", "confirmBtnDisabled", "m", "getMemberNameTv", "memberNameTv", "n", "getModifyNameBtn", "modifyNameBtn", "o", "getSayHiTv", "sayHiTv", "q", "getExposeTv", "exposeTv", "Lch3/e;", "r", "Lch3/e;", "getState", "()Lch3/e;", "setState", "(Lch3/e;)V", "state", "Lwq4/n65;", "s", "Lwq4/n65;", "getMember", "()Lwq4/n65;", "setMember", "(Lwq4/n65;)V", "member", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "", "defStyle", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "plugin-radar_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes13.dex */
public final class RadarMemberView extends RelativeLayout {
    public static final /* synthetic */ int B = 0;
    public MMLimitedClearEditText A;

    /* renamed from: d, reason: collision with root package name */
    public View f145756d;

    /* renamed from: e, reason: collision with root package name and from kotlin metadata */
    public final g avatarHolder;

    /* renamed from: f, reason: collision with root package name and from kotlin metadata */
    public final g avatarCopy;

    /* renamed from: g, reason: collision with root package name and from kotlin metadata */
    public final g avatarCopyContainer;

    /* renamed from: h, reason: collision with root package name and from kotlin metadata */
    public final g confirmBtn;

    /* renamed from: i, reason: collision with root package name and from kotlin metadata */
    public final g confirmBtnDisabled;

    /* renamed from: m, reason: collision with root package name and from kotlin metadata */
    public final g memberNameTv;

    /* renamed from: n, reason: collision with root package name and from kotlin metadata */
    public final g modifyNameBtn;

    /* renamed from: o, reason: collision with root package name and from kotlin metadata */
    public final g sayHiTv;

    /* renamed from: p, reason: collision with root package name */
    public int[] f145765p;

    /* renamed from: q, reason: collision with root package name and from kotlin metadata */
    public final g exposeTv;

    /* renamed from: r, reason: collision with root package name and from kotlin metadata */
    public e state;

    /* renamed from: s, reason: collision with root package name and from kotlin metadata */
    public n65 member;

    /* renamed from: t, reason: collision with root package name */
    public boolean f145769t;

    /* renamed from: u, reason: collision with root package name */
    public d3 f145770u;

    /* renamed from: v, reason: collision with root package name */
    public dh3.e f145771v;

    /* renamed from: w, reason: collision with root package name */
    public final View.OnClickListener f145772w;

    /* renamed from: x, reason: collision with root package name */
    public final h f145773x;

    /* renamed from: y, reason: collision with root package name */
    public g0 f145774y;

    /* renamed from: z, reason: collision with root package name */
    public View f145775z;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarMemberView(Context context, AttributeSet attrs) {
        super(context, attrs);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.avatarHolder = e1.a(this, R.id.lhf);
        this.avatarCopy = e1.a(this, R.id.f42809lh1);
        this.avatarCopyContainer = e1.a(this, R.id.f42808lh0);
        this.confirmBtn = e1.a(this, R.id.f42812lh4);
        this.confirmBtnDisabled = e1.a(this, R.id.f42813lh5);
        this.memberNameTv = e1.a(this, R.id.lh_);
        this.modifyNameBtn = e1.a(this, R.id.lh9);
        this.sayHiTv = e1.a(this, R.id.lhl);
        this.exposeTv = e1.a(this, R.id.dkn);
        this.f145772w = new m(this);
        this.f145773x = new h(this);
    }

    /* JADX WARN: Removed duplicated region for block: B:53:0x009b  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x00cf  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x00f4  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public static final boolean a(com.tencent.mm.plugin.radar.ui.RadarMemberView r8) {
        /*
            Method dump skipped, instructions count: 295
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.radar.ui.RadarMemberView.a(com.tencent.mm.plugin.radar.ui.RadarMemberView):boolean");
    }

    private final ImageView getAvatarCopy() {
        return (ImageView) this.avatarCopy.getValue();
    }

    private final View getAvatarCopyContainer() {
        return (View) this.avatarCopyContainer.getValue();
    }

    private final View getAvatarHolder() {
        return (View) this.avatarHolder.getValue();
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final Button getConfirmBtn() {
        return (Button) this.confirmBtn.getValue();
    }

    private final TextView getConfirmBtnDisabled() {
        return (TextView) this.confirmBtnDisabled.getValue();
    }

    private final TextView getExposeTv() {
        return (TextView) this.exposeTv.getValue();
    }

    private final TextView getMemberNameTv() {
        return (TextView) this.memberNameTv.getValue();
    }

    private final Button getModifyNameBtn() {
        return (Button) this.modifyNameBtn.getValue();
    }

    private final TextView getSayHiTv() {
        return (TextView) this.sayHiTv.getValue();
    }

    public final void c() {
        if (this.f145769t) {
            return;
        }
        this.f145769t = true;
        View view = this.f145756d;
        o.d(view);
        View viewFindViewById = view.findViewById(R.id.f42808lh0);
        o.f(viewFindViewById, "findViewById(...)");
        AnimationSet animationSet = new AnimationSet(true);
        animationSet.setFillAfter(true);
        animationSet.setRepeatCount(1);
        animationSet.setDuration(500L);
        int[] iArr = this.f145765p;
        viewFindViewById.getLocationInWindow(new int[2]);
        float height = getAvatarHolder().getHeight() / viewFindViewById.getHeight();
        o.d(iArr);
        TranslateAnimation translateAnimation = new TranslateAnimation(iArr[0] - (((viewFindViewById.getWidth() - viewFindViewById.getHeight()) / 2) * height), r5[0], iArr[1], r5[1]);
        animationSet.addAnimation(new ScaleAnimation(height, 1.0f, height, 1.0f));
        animationSet.addAnimation(translateAnimation);
        animationSet.setAnimationListener(new dh3.g(this));
        getMemberNameTv().setVisibility(4);
        getModifyNameBtn().setVisibility(4);
        getConfirmBtn().setVisibility(8);
        getConfirmBtnDisabled().setVisibility(8);
        getSayHiTv().setVisibility(8);
        getExposeTv().setVisibility(8);
        getAvatarCopyContainer().startAnimation(animationSet);
    }

    /* JADX WARN: Removed duplicated region for block: B:26:0x008f  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void d(android.view.View r13, wq4.n65 r14, ch3.e r15) {
        /*
            Method dump skipped, instructions count: 531
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.radar.ui.RadarMemberView.d(android.view.View, wq4.n65, ch3.e):void");
    }

    public final void e() {
        View avatarCopyContainer = getAvatarCopyContainer();
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        a.d(avatarCopyContainer, arrayList.toArray(), "com/tencent/mm/plugin/radar/ui/RadarMemberView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        avatarCopyContainer.setVisibility(((Integer) arrayList.get(0)).intValue());
        a.f(avatarCopyContainer, "com/tencent/mm/plugin/radar/ui/RadarMemberView", "reset", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        getMemberNameTv().setVisibility(4);
        getModifyNameBtn().setVisibility(4);
        getConfirmBtn().setVisibility(8);
        getConfirmBtnDisabled().setVisibility(8);
        getSayHiTv().setVisibility(8);
        getExposeTv().setVisibility(8);
    }

    public final void f(n65 n65Var, e eVar) {
        getExposeTv().setVisibility(0);
        int i16 = eVar == null ? -1 : f.f211528a[eVar.ordinal()];
        if (i16 == 1) {
            getMemberNameTv().setVisibility(0);
            getModifyNameBtn().setVisibility(0);
            getConfirmBtn().setText(R.string.f48560hr0);
            getConfirmBtn().setVisibility(0);
            getConfirmBtnDisabled().setVisibility(8);
            getSayHiTv().setVisibility(8);
            return;
        }
        if (i16 == 2) {
            getMemberNameTv().setVisibility(0);
            getModifyNameBtn().setVisibility(0);
            getConfirmBtnDisabled().setText(R.string.hr6);
            getConfirmBtn().setVisibility(8);
            getConfirmBtnDisabled().setVisibility(0);
            getSayHiTv().setVisibility(8);
            return;
        }
        if (i16 == 3) {
            getMemberNameTv().setVisibility(0);
            getModifyNameBtn().setVisibility(0);
            getConfirmBtnDisabled().setText(R.string.hqo);
            getConfirmBtn().setVisibility(8);
            getConfirmBtnDisabled().setVisibility(0);
            getSayHiTv().setVisibility(8);
            return;
        }
        if (i16 != 4) {
            return;
        }
        getMemberNameTv().setVisibility(0);
        getModifyNameBtn().setVisibility(0);
        getConfirmBtn().setText(R.string.hqn);
        getConfirmBtn().setVisibility(0);
        getConfirmBtnDisabled().setVisibility(8);
        getSayHiTv().setText(getContext().getString(R.string.hqy));
        getSayHiTv().setVisibility(0);
    }

    public final void g(String username, e state) {
        o.g(username, "username");
        o.g(state, "state");
        if (!(getVisibility() == 0) || this.f145769t) {
            return;
        }
        n65 n65Var = this.member;
        if (!o.b(username, n65Var != null ? n65Var.f405441h : null)) {
            n65 n65Var2 = this.member;
            if (!o.b(username, n65Var2 != null ? n65Var2.f405437d : null)) {
                return;
            }
        }
        f(this.member, state);
    }

    public final n65 getMember() {
        return this.member;
    }

    public final e getState() {
        return this.state;
    }

    public final void setListener(dh3.e listener) {
        o.g(listener, "listener");
        this.f145771v = listener;
    }

    public final void setMember(n65 n65Var) {
        this.member = n65Var;
    }

    public final void setState(e eVar) {
        this.state = eVar;
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public RadarMemberView(Context context, AttributeSet attrs, int i16) {
        super(context, attrs, i16);
        o.g(context, "context");
        o.g(attrs, "attrs");
        this.avatarHolder = e1.a(this, R.id.lhf);
        this.avatarCopy = e1.a(this, R.id.f42809lh1);
        this.avatarCopyContainer = e1.a(this, R.id.f42808lh0);
        this.confirmBtn = e1.a(this, R.id.f42812lh4);
        this.confirmBtnDisabled = e1.a(this, R.id.f42813lh5);
        this.memberNameTv = e1.a(this, R.id.lh_);
        this.modifyNameBtn = e1.a(this, R.id.lh9);
        this.sayHiTv = e1.a(this, R.id.lhl);
        this.exposeTv = e1.a(this, R.id.dkn);
        this.f145772w = new m(this);
        this.f145773x = new h(this);
    }
}
