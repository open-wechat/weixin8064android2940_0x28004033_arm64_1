package com.tencent.kinda.framework.widget.base;

import android.content.Context;
import android.view.View;
import com.tencent.kinda.framework.R;
import com.tencent.kinda.gen.KPatternLockView;
import com.tencent.kinda.gen.KPatternLockViewEndWithPatternCallback;
import com.tencent.kinda.gen.KPatternLockViewOnInputInvalidPatternCallback;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.a;
import com.tencent.mm.plugin.walletlock.gesture.ui.widget.b;
import com.tencent.mm.sdk.platformtools.a3;
import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.NoSuchAlgorithmException;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import yg4.j;
import yg4.k;

@Metadata(d1 = {"\u0000V\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u000f\u0018\u0000 )2\b\u0012\u0004\u0012\u00020\u00020\u00012\u00020\u00032\u00020\u0004:\u0001)B\u0007\u00a2\u0006\u0004\b'\u0010(J\u0012\u0010\u0007\u001a\u00020\u00022\b\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u0016J\b\u0010\t\u001a\u00020\bH\u0016J\b\u0010\n\u001a\u00020\bH\u0016J\b\u0010\f\u001a\u00020\u000bH\u0016J\b\u0010\r\u001a\u00020\u000bH\u0016J\b\u0010\u000e\u001a\u00020\u000bH\u0016J\u0010\u0010\u0011\u001a\u00020\u000b2\u0006\u0010\u0010\u001a\u00020\u000fH\u0016J\u0012\u0010\u0014\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0012H\u0016J\u0012\u0010\u0016\u001a\u00020\u000b2\b\u0010\u0013\u001a\u0004\u0018\u00010\u0015H\u0016J\u0012\u0010\u0019\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010\u001d\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001c\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016J\u0012\u0010\u001e\u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u0017H\u0016J\"\u0010 \u001a\u00020\u000b2\b\u0010\u0018\u001a\u0004\u0018\u00010\u00172\u000e\u0010\u001f\u001a\n\u0012\u0004\u0012\u00020\u001b\u0018\u00010\u001aH\u0016R\u0018\u0010!\u001a\u0004\u0018\u00010\u00178\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b!\u0010\"R\u0018\u0010#\u001a\u0004\u0018\u00010\u00128\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b#\u0010$R\u0018\u0010%\u001a\u0004\u0018\u00010\u00158\u0002@\u0002X\u0082\u000e\u00a2\u0006\u0006\n\u0004\b%\u0010&\u00a8\u0006*"}, d2 = {"Lcom/tencent/kinda/framework/widget/base/KindaPatternLockView;", "Lcom/tencent/kinda/framework/widget/base/MMKView;", "Landroid/view/View;", "Lcom/tencent/kinda/gen/KPatternLockView;", "Lcom/tencent/mm/plugin/walletlock/gesture/ui/widget/a;", "Landroid/content/Context;", "context", "createView", "", "getViewWidth", "getViewHeight", "Loh5/f0;", "onVerifyPatternOK", "onVerifyPatternFail", "resetPatternView", "", "enable", "setEnableInput", "Lcom/tencent/kinda/gen/KPatternLockViewEndWithPatternCallback;", "callback", "setEndWithPatternCallback", "Lcom/tencent/kinda/gen/KPatternLockViewOnInputInvalidPatternCallback;", "setOnInputInvalidPatternCallback", "Lcom/tencent/mm/plugin/walletlock/gesture/ui/widget/PatternLockView;", "view", "onPatternStart", "", "Lyg4/k;", "newPattern", "onPatternGestureNodeJoin", "onPatternCleared", "pattern", "onPatternCompleted", "lockView", "Lcom/tencent/mm/plugin/walletlock/gesture/ui/widget/PatternLockView;", "endPatternCallback", "Lcom/tencent/kinda/gen/KPatternLockViewEndWithPatternCallback;", "invalidPatternCallback", "Lcom/tencent/kinda/gen/KPatternLockViewOnInputInvalidPatternCallback;", "<init>", "()V", "Companion", "kinda-framework-lib_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes10.dex */
public final class KindaPatternLockView extends MMKView<View> implements KPatternLockView, a {
    public static final String TAG = "KindaPatternLockView";
    private KPatternLockViewEndWithPatternCallback endPatternCallback;
    private KPatternLockViewOnInputInvalidPatternCallback invalidPatternCallback;
    private PatternLockView lockView;

    @Override // com.tencent.kinda.framework.widget.base.MMKView
    public View createView(Context context) {
        if (context == null) {
            View viewCreateView = super.createView(context);
            o.f(viewCreateView, "createView(...)");
            return viewCreateView;
        }
        PatternLockView patternLockView = new PatternLockView(context, null);
        patternLockView.setId(View.generateViewId());
        this.lockView = patternLockView;
        patternLockView.setEnableInput(true);
        PatternLockView patternLockView2 = this.lockView;
        if (patternLockView2 != null) {
            patternLockView2.setOnPatternListener(this);
        }
        PatternLockView patternLockView3 = this.lockView;
        if (patternLockView3 != null) {
            patternLockView3.setContentDescription(a3.f181960a.getString(R.string.wc_pay_patternlock_view_tips));
        }
        PatternLockView patternLockView4 = this.lockView;
        o.e(patternLockView4, "null cannot be cast to non-null type com.tencent.mm.plugin.walletlock.gesture.ui.widget.PatternLockView");
        return patternLockView4;
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public int getViewHeight() {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView != null) {
            return patternLockView.getSuggestedMinimumHeight();
        }
        return 0;
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public int getViewWidth() {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView != null) {
            return patternLockView.getSuggestedMinimumWidth();
        }
        return 0;
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternCleared(PatternLockView patternLockView) {
        this.lockView = patternLockView;
        if (patternLockView != null) {
            patternLockView.setDisplayMode(b.Correct);
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternCompleted(PatternLockView patternLockView, List<k> list) throws NoSuchAlgorithmException {
        this.lockView = patternLockView;
        Integer numValueOf = list != null ? Integer.valueOf(list.size()) : null;
        o.d(numValueOf);
        if (numValueOf.intValue() < 4) {
            if (patternLockView != null) {
                patternLockView.setDisplayMode(b.Wrong);
            }
            KPatternLockViewOnInputInvalidPatternCallback kPatternLockViewOnInputInvalidPatternCallback = this.invalidPatternCallback;
            if (kPatternLockViewOnInputInvalidPatternCallback != null) {
                kPatternLockViewOnInputInvalidPatternCallback.onInputInvalidPattern();
                return;
            }
            return;
        }
        byte[] bArrC = j.c(list);
        o.f(bArrC, "genPatternHash(...)");
        Charset UTF_8 = StandardCharsets.UTF_8;
        o.f(UTF_8, "UTF_8");
        String str = new String(bArrC, UTF_8);
        KPatternLockViewEndWithPatternCallback kPatternLockViewEndWithPatternCallback = this.endPatternCallback;
        if (kPatternLockViewEndWithPatternCallback != null) {
            kPatternLockViewEndWithPatternCallback.endWithPattern(str);
        }
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternGestureNodeJoin(PatternLockView patternLockView, List<k> list) {
        this.lockView = patternLockView;
    }

    @Override // com.tencent.mm.plugin.walletlock.gesture.ui.widget.a
    public void onPatternStart(PatternLockView patternLockView) {
        this.lockView = patternLockView;
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void onVerifyPatternFail() {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView != null) {
            patternLockView.setDisplayMode(b.Wrong);
        }
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void onVerifyPatternOK() {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView != null) {
            patternLockView.setDisplayMode(b.Correct);
        }
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void resetPatternView() {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView != null) {
            patternLockView.b();
        }
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void setEnableInput(boolean z16) {
        PatternLockView patternLockView = this.lockView;
        if (patternLockView == null) {
            return;
        }
        patternLockView.setEnableInput(z16);
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void setEndWithPatternCallback(KPatternLockViewEndWithPatternCallback kPatternLockViewEndWithPatternCallback) {
        this.endPatternCallback = kPatternLockViewEndWithPatternCallback;
    }

    @Override // com.tencent.kinda.gen.KPatternLockView
    public void setOnInputInvalidPatternCallback(KPatternLockViewOnInputInvalidPatternCallback kPatternLockViewOnInputInvalidPatternCallback) {
        this.invalidPatternCallback = kPatternLockViewOnInputInvalidPatternCallback;
    }
}
