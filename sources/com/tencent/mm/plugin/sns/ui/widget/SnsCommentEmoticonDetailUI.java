package com.tencent.mm.plugin.sns.ui.widget;

import android.graphics.Rect;
import android.os.Bundle;
import android.view.KeyEvent;
import android.view.View;
import com.tencent.mm.R;
import com.tencent.mm.api.IEmojiInfo;
import com.tencent.mm.emoji.view.EmojiStatusView;
import com.tencent.mm.feature.emoji.api.t6;
import com.tencent.mm.feature.emoji.f4;
import com.tencent.mm.plugin.secdata.ui.MMSecDataActivity;
import com.tencent.mm.plugin.sns.ui.monitor.SnsMethodCalculate;
import com.tencent.mm.ui.tools.n3;
import kotlin.Metadata;

@tw4.a(39)
@Metadata(d1 = {"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0007\u0018\u00002\u00020\u0001B\u0007\u00a2\u0006\u0004\b\u0002\u0010\u0003\u00a8\u0006\u0004"}, d2 = {"Lcom/tencent/mm/plugin/sns/ui/widget/SnsCommentEmoticonDetailUI;", "Lcom/tencent/mm/plugin/secdata/ui/MMSecDataActivity;", "<init>", "()V", "plugin-sns_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes3.dex */
public final class SnsCommentEmoticonDetailUI extends MMSecDataActivity {

    /* renamed from: n, reason: collision with root package name */
    public static final /* synthetic */ int f161027n = 0;

    /* renamed from: e, reason: collision with root package name */
    public final oh5.g f161028e = oh5.h.a(new w1(this));

    /* renamed from: f, reason: collision with root package name */
    public final oh5.g f161029f = oh5.h.a(new e2(this));

    /* renamed from: g, reason: collision with root package name */
    public final oh5.g f161030g = oh5.h.a(new y1(this));

    /* renamed from: h, reason: collision with root package name */
    public final oh5.g f161031h = oh5.h.a(new x1(this));

    /* renamed from: i, reason: collision with root package name */
    public final oh5.g f161032i = oh5.h.a(new v1(this));

    /* renamed from: m, reason: collision with root package name */
    public IEmojiInfo f161033m;

    public static final /* synthetic */ View L6(SnsCommentEmoticonDetailUI snsCommentEmoticonDetailUI) {
        SnsMethodCalculate.markStartTimeMs("access$getParentView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        View viewO6 = snsCommentEmoticonDetailUI.O6();
        SnsMethodCalculate.markEndTimeMs("access$getParentView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return viewO6;
    }

    public final n3 M6() {
        SnsMethodCalculate.markStartTimeMs("getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        n3 n3Var = (n3) ((oh5.n) this.f161032i).getValue();
        SnsMethodCalculate.markEndTimeMs("getAnimationHelper", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return n3Var;
    }

    public final View N6() {
        SnsMethodCalculate.markStartTimeMs("getBackgroundView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        Object value = ((oh5.n) this.f161028e).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getBackgroundView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return view;
    }

    public final View O6() {
        SnsMethodCalculate.markStartTimeMs("getParentView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        Object value = ((oh5.n) this.f161029f).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        View view = (View) value;
        SnsMethodCalculate.markEndTimeMs("getParentView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return view;
    }

    public final void P6() {
        SnsMethodCalculate.markStartTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        M6().d(O6(), N6(), false, new g2(this), null);
        SnsMethodCalculate.markEndTimeMs("runExitAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, androidx.core.app.ComponentActivity, android.app.Activity, android.view.Window.Callback
    public boolean dispatchKeyEvent(KeyEvent event) {
        SnsMethodCalculate.markStartTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        kotlin.jvm.internal.o.g(event, "event");
        if (event.getKeyCode() == 4 && event.getAction() == 0) {
            P6();
            SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
            return true;
        }
        boolean zDispatchKeyEvent = super.dispatchKeyEvent(event);
        SnsMethodCalculate.markEndTimeMs("dispatchKeyEvent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return zDispatchKeyEvent;
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        SnsMethodCalculate.markStartTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsMethodCalculate.markEndTimeMs("getLayoutId", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        return R.layout.f45503ec2;
    }

    @Override // com.tencent.mm.ui.vas.VASActivity, com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        SnsMethodCalculate.markStartTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        super.onCreate(bundle);
        SnsMethodCalculate.markStartTimeMs("setupStatusBarTransparent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        getWindow().getDecorView().setSystemUiVisibility(1280);
        s35.n.e(getWindow());
        SnsMethodCalculate.markEndTimeMs("setupStatusBarTransparent", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        String stringExtra = getIntent().getStringExtra("IntentKeyEmojiMd5");
        if (stringExtra == null) {
            stringExtra = "";
        }
        if (getIntent().hasExtra("IntentKeyEmojiBuffer")) {
            byte[] byteArrayExtra = getIntent().getByteArrayExtra("IntentKeyEmojiBuffer");
            this.f161033m = ((f4) ((t6) bv4.n0.c(t6.class))).da(stringExtra, ah0.b0.h(byteArrayExtra));
        } else {
            this.f161033m = (IEmojiInfo) getIntent().getParcelableExtra("IntentKeyIEmojiInfo");
        }
        Rect rect = (Rect) getIntent().getParcelableExtra("IntentKeyThumbLocation");
        if (rect != null) {
            M6().e(rect.left, rect.top, rect.width(), rect.height());
        }
        IEmojiInfo iEmojiInfo = this.f161033m;
        if (iEmojiInfo != null) {
            this.f161033m = ((f4) ((t6) bv4.n0.c(t6.class))).aa(iEmojiInfo);
        }
        SnsMethodCalculate.markStartTimeMs("getEmoticonView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        Object value = ((oh5.n) this.f161030g).getValue();
        kotlin.jvm.internal.o.f(value, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getEmoticonView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        IEmojiInfo iEmojiInfo2 = this.f161033m;
        kotlin.jvm.internal.o.d(iEmojiInfo2);
        ((EmojiStatusView) value).setEmojiInfo(iEmojiInfo2);
        SnsMethodCalculate.markStartTimeMs("getDetailView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        Object value2 = ((oh5.n) this.f161031h).getValue();
        kotlin.jvm.internal.o.f(value2, "getValue(...)");
        SnsMethodCalculate.markEndTimeMs("getDetailView", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        ((View) value2).setOnClickListener(new b2(stringExtra, this));
        N6().setOnClickListener(new c2(this));
        N6().setOnLongClickListener(new d2(this));
        SnsMethodCalculate.markStartTimeMs("runEnterAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        View viewO6 = O6();
        viewO6.getViewTreeObserver().addOnPreDrawListener(new f2(viewO6, this));
        SnsMethodCalculate.markEndTimeMs("runEnterAnimation", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
        SnsMethodCalculate.markEndTimeMs("onCreate", "com.tencent.mm.plugin.sns.ui.widget.SnsCommentEmoticonDetailUI");
    }
}
