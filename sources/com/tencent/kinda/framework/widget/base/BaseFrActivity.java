package com.tencent.kinda.framework.widget.base;

import android.content.res.Resources;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import android.view.animation.Animation;
import android.view.animation.AnimationUtils;
import android.view.animation.LinearInterpolator;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import androidx.fragment.app.Fragment;
import com.tencent.kinda.framework.app.ModalFragment;
import com.tencent.kinda.framework.widget.tools.ActivityController;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.mm.R;
import com.tencent.mm.sdk.platformtools.a3;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.q3;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.wallet_core.e;
import com.tencent.mm.wallet_core.ui.formview.EditHintPasswdView;
import com.tencent.mm.wallet_core.ui.formview.WalletFormView;
import com.tencent.mm.wallet_core.ui.m;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.MyKeyboardWindow;
import com.tenpay.android.wechat.TenpaySecureEditText;
import is4.a;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.ListIterator;
import java.util.regex.Pattern;
import je0.c;
import nt0.w1;

/* loaded from: classes10.dex */
public abstract class BaseFrActivity extends MMActivity {
    public static final int HARDCODE_TENPAY_KEYBOARD_HEIGHT = a.b(a3.f181960a, 270);
    public static final String TAG = "MicroMsg.BaseFrActivity";
    private byte _hellAccFlag_;
    public IWalletTenpayKBStateCallBackListener mTenpayKBStateCallBackListener;
    private m mTenpayKBStateListener;
    private View m_scrollViewBecouseOfKeyBoard = null;
    private final int PWD_INPUT_VIEW_AND_KEYBOARD_GAP_PX = 26;
    private boolean isDestroyByThisFinish = false;
    protected boolean isVKBFirstTimeShown = false;

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$1 */
    public class AnonymousClass1 implements View.OnFocusChangeListener {
        final /* synthetic */ int val$editMode;
        final /* synthetic */ IEditFocusChangeCallback val$focusChangeCallback;
        final /* synthetic */ MMFragment val$fragment;
        final /* synthetic */ EditText val$hintTv;
        final /* synthetic */ boolean val$isShowFirstTime;
        final /* synthetic */ boolean val$isShowSysKB;
        final /* synthetic */ View val$mKBLayout;
        final /* synthetic */ MyKeyboardWindow val$mKeyboard;
        final /* synthetic */ View val$parent;
        final /* synthetic */ WeakReference val$weakFragment;

        /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$1$1 */
        public class RunnableC00071 implements Runnable {
            final /* synthetic */ View val$view;

            public RunnableC00071(View view) {
                view = view;
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                View kBLayout = BaseFrActivity.this.getKBLayout(mMFragment);
                View view = view;
                if (view == kBLayout) {
                    if (!view.isShown() && view.getVisibility() == 0) {
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        if (z || BaseFrActivity.this.isVKBFirstTimeShown) {
                            BaseFrActivity baseFrActivity = BaseFrActivity.this;
                            baseFrActivity.isVKBFirstTimeShown = true;
                            baseFrActivity.showTenpayKB(view, weakReference);
                        }
                    }
                    View view2 = view;
                    if (view2 instanceof WalletFormView) {
                        WalletFormView walletFormView = (WalletFormView) view2;
                        if ((w1.J() || walletFormView.getEncrptType() == 100) && (!w1.J() || walletFormView.getEncrptType() == 0)) {
                            myKeyboardWindow.resetSecureAccessibility();
                            editText.setAccessibilityDelegate(null);
                        } else {
                            e eVar = new e(true);
                            myKeyboardWindow.setSecureAccessibility(eVar);
                            editText.setAccessibilityDelegate(eVar);
                        }
                    }
                    if (view instanceof EditHintPasswdView) {
                        e eVar2 = new e(true);
                        BaseFrActivity.this.getContext();
                        Pattern pattern = r1.f200865a;
                        myKeyboardWindow.setSecureAccessibility(eVar2);
                        editText.setAccessibilityDelegate(eVar2);
                    }
                    AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                    View view3 = view;
                    Pattern pattern2 = r1.f200865a;
                    if (view3 instanceof EditHintPasswdView) {
                        r1.Q(view3, myKeyboardWindow);
                    }
                    AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                    myKeyboardWindow.setXMode(i);
                    myKeyboardWindow.setInputEditText((EditText) view);
                    ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }
        }

        /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$1$2 */
        public class AnonymousClass2 implements Runnable {
            final /* synthetic */ boolean val$doNotHideKB;

            public AnonymousClass2(boolean z16) {
                z = z16;
            }

            @Override // java.lang.Runnable
            public void run() throws Resources.NotFoundException {
                if (!z) {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    BaseFrActivity.this.hideTenpayKB(view, weakReference);
                }
                if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                    BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                    BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
                }
                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                if (z) {
                    ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                }
            }
        }

        public AnonymousClass1(boolean z16, MMFragment mMFragment, View view, boolean z17, WeakReference weakReference, View view2, MyKeyboardWindow myKeyboardWindow, EditText editText, int i16, IEditFocusChangeCallback iEditFocusChangeCallback) {
            z = z16;
            mMFragment = mMFragment;
            view = view;
            z = z17;
            weakReference = weakReference;
            view = view2;
            myKeyboardWindow = myKeyboardWindow;
            editText = editText;
            i = i16;
            iEditFocusChangeCallback = iEditFocusChangeCallback;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            if (!view.isFocused() || z) {
                View view2 = view;
                Pattern pattern = r1.f200865a;
                if (view2 instanceof EditHintPasswdView) {
                    r1.r0(view2, myKeyboardWindow);
                }
                IEditFocusChangeCallback iEditFocusChangeCallback = iEditFocusChangeCallback;
                AnonymousClass2 anonymousClass2 = new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.1.2
                    final /* synthetic */ boolean val$doNotHideKB;

                    public AnonymousClass2(boolean z162) {
                        z = z162;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Resources.NotFoundException {
                        if (!z) {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            BaseFrActivity.this.hideTenpayKB(view, weakReference);
                        }
                        if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                            BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                            BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
                        }
                        AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                        if (z) {
                            ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                        }
                    }
                };
                WeakReference weakReference = weakReference;
                if (weakReference != null && (weakReference.get() instanceof ModalFragment) && ((ModalFragment) weakReference.get()).useImmediateKeyboardAnimation()) {
                    view.post(anonymousClass2);
                } else {
                    new q3().postDelayed(anonymousClass2, 200L);
                }
            } else {
                ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                RunnableC00071 runnableC00071 = new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.1.1
                    final /* synthetic */ View val$view;

                    public RunnableC00071(View view3) {
                        view = view3;
                    }

                    @Override // java.lang.Runnable
                    public void run() throws Resources.NotFoundException {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        View kBLayout = BaseFrActivity.this.getKBLayout(mMFragment);
                        View view3 = view;
                        if (view3 == kBLayout) {
                            if (!view3.isShown() && view.getVisibility() == 0) {
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                if (z || BaseFrActivity.this.isVKBFirstTimeShown) {
                                    BaseFrActivity baseFrActivity = BaseFrActivity.this;
                                    baseFrActivity.isVKBFirstTimeShown = true;
                                    baseFrActivity.showTenpayKB(view, weakReference);
                                }
                            }
                            View view22 = view;
                            if (view22 instanceof WalletFormView) {
                                WalletFormView walletFormView = (WalletFormView) view22;
                                if ((w1.J() || walletFormView.getEncrptType() == 100) && (!w1.J() || walletFormView.getEncrptType() == 0)) {
                                    myKeyboardWindow.resetSecureAccessibility();
                                    editText.setAccessibilityDelegate(null);
                                } else {
                                    e eVar = new e(true);
                                    myKeyboardWindow.setSecureAccessibility(eVar);
                                    editText.setAccessibilityDelegate(eVar);
                                }
                            }
                            if (view instanceof EditHintPasswdView) {
                                e eVar2 = new e(true);
                                BaseFrActivity.this.getContext();
                                Pattern pattern2 = r1.f200865a;
                                myKeyboardWindow.setSecureAccessibility(eVar2);
                                editText.setAccessibilityDelegate(eVar2);
                            }
                            AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                            View view32 = view;
                            Pattern pattern22 = r1.f200865a;
                            if (view32 instanceof EditHintPasswdView) {
                                r1.Q(view32, myKeyboardWindow);
                            }
                            AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                            myKeyboardWindow.setXMode(i);
                            myKeyboardWindow.setInputEditText((EditText) view);
                            ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                        }
                    }
                };
                WeakReference weakReference2 = weakReference;
                if (weakReference2 != null && (weakReference2.get() instanceof ModalFragment) && ((ModalFragment) weakReference.get()).useImmediateKeyboardAnimation()) {
                    view3.post(runnableC00071);
                } else {
                    new q3().postDelayed(runnableC00071, 300L);
                }
            }
            if (view3 instanceof TenpaySecureEditText) {
                TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) view3;
                if (tenpaySecureEditText.getTag() instanceof MMKEditText) {
                    MMKEditText mMKEditText = (MMKEditText) tenpaySecureEditText.getTag();
                    if (!tenpaySecureEditText.isFocused()) {
                        mMKEditText.setVisibleClearIcon(false);
                        mMKEditText.callBackKindaTextEndEditing();
                        return;
                    } else {
                        if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                            mMKEditText.setVisibleClearIcon(true);
                            return;
                        }
                        return;
                    }
                }
                if (tenpaySecureEditText.getTag() instanceof KindaSecureEditTextImpl) {
                    if (!tenpaySecureEditText.isFocused()) {
                        ((KindaSecureEditTextImpl) tenpaySecureEditText.getTag()).setVisibleClearIcon(false);
                        return;
                    } else {
                        if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                            ((KindaSecureEditTextImpl) tenpaySecureEditText.getTag()).setVisibleClearIcon(true);
                            return;
                        }
                        return;
                    }
                }
                if (!tenpaySecureEditText.isFocused()) {
                    tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], tenpaySecureEditText.getCompoundDrawables()[1], null, tenpaySecureEditText.getCompoundDrawables()[3]);
                } else if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                    tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], tenpaySecureEditText.getCompoundDrawables()[1], tenpaySecureEditText.getClearBtnDrawable(), tenpaySecureEditText.getCompoundDrawables()[3]);
                }
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$2 */
    public class AnonymousClass2 implements View.OnClickListener {
        final /* synthetic */ int val$editMode;
        final /* synthetic */ EditText val$hintTv;
        final /* synthetic */ boolean val$isShowSysKB;
        final /* synthetic */ View val$mKBLayout;
        final /* synthetic */ MyKeyboardWindow val$mKeyboard;
        final /* synthetic */ WeakReference val$weakFragment;

        public AnonymousClass2(View view, boolean z16, WeakReference weakReference, MyKeyboardWindow myKeyboardWindow, int i16, EditText editText) {
            view = view;
            z = z16;
            weakReference = weakReference;
            myKeyboardWindow = myKeyboardWindow;
            i = i16;
            editText = editText;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            if (!view.isShown() && !z) {
                BaseFrActivity.this.showTenpayKB(view, weakReference);
                myKeyboardWindow.setXMode(i);
            } else if (z) {
                BaseFrActivity.this.hideTenpayKB(view, weakReference);
                ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$3 */
    public class AnonymousClass3 implements View.OnClickListener {
        final /* synthetic */ View val$mKBLayout;
        final /* synthetic */ WeakReference val$weakFragment;

        public AnonymousClass3(View view, WeakReference weakReference) {
            view = view;
            weakReference = weakReference;
        }

        @Override // android.view.View.OnClickListener
        public void onClick(View view) throws Resources.NotFoundException {
            BaseFrActivity.this.hideTenpayKB(view, weakReference);
            if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$4 */
    public class AnonymousClass4 implements Animation.AnimationListener {
        private byte _hellAccFlag_;
        final /* synthetic */ View val$kbLayout;
        final /* synthetic */ IWalletTenpayKBStateCallBackListener val$tempTenpayKBStateCallBackListener;
        final /* synthetic */ m val$tempTenpayKBStateListener;

        public AnonymousClass4(View view, m mVar, IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener) {
            view = view;
            mVar = mVar;
            iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            View view = view;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/kinda/framework/widget/base/BaseFrActivity$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m mVar = mVar;
            if (mVar != null) {
                mVar.onVisibleStateChange(false);
            }
            IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
            if (iWalletTenpayKBStateCallBackListener != null) {
                iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, view.getHeight(), null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$5 */
    public class AnonymousClass5 implements Animation.AnimationListener {
        private byte _hellAccFlag_;
        final /* synthetic */ View val$kbLayout;
        final /* synthetic */ IWalletTenpayKBStateCallBackListener val$tempTenpayKBStateCallBackListener;
        final /* synthetic */ m val$tempTenpayKBStateListener;

        public AnonymousClass5(View view, m mVar, IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener) {
            view = view;
            mVar = mVar;
            iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationEnd(Animation animation) {
            m mVar = mVar;
            if (mVar != null) {
                mVar.onVisibleStateChange(true);
            }
            IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
            if (iWalletTenpayKBStateCallBackListener != null) {
                iWalletTenpayKBStateCallBackListener.onCallBackKinda(true, view.getHeight(), null);
            }
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationRepeat(Animation animation) {
        }

        @Override // android.view.animation.Animation.AnimationListener
        public void onAnimationStart(Animation animation) {
            View view = view;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity$5", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/kinda/framework/widget/base/BaseFrActivity$5", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$6 */
    public class AnonymousClass6 implements Runnable {
        final /* synthetic */ View val$kbLayout;

        public AnonymousClass6(View view) {
            view = view;
        }

        @Override // java.lang.Runnable
        public void run() {
            BaseFrActivity.this.mTenpayKBStateCallBackListener.onCallBackKinda(true, view.getHeight(), null);
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$7 */
    public class AnonymousClass7 implements Runnable {
        final /* synthetic */ View val$rootView;
        final /* synthetic */ int val$scrollDistance;

        public AnonymousClass7(View view, int i16) {
            view = view;
            i = i16;
        }

        @Override // java.lang.Runnable
        public void run() {
            view.scrollBy(0, i);
        }
    }

    public interface IEditFocusChangeCallback {
        boolean shouldKeepKeyboardOnEditClearFocus();
    }

    public interface IWalletTenpayKBStateCallBackListener {
        void onCallBackKinda(boolean z16, float f16, BaseFragment baseFragment);
    }

    public static BaseFragment topShowFragmentOf(List<Fragment> list) {
        if (list == null) {
            m2.e(TAG, "fragmentList == null.", null);
            return null;
        }
        ListIterator<Fragment> listIterator = list.listIterator(list.size());
        while (listIterator.hasPrevious()) {
            BaseFragment baseFragment = (BaseFragment) listIterator.previous();
            if (!(baseFragment instanceof BaseFragment)) {
                m2.e(TAG, "not a BaseFragment.", null);
            } else {
                if (!baseFragment.isHidden()) {
                    return baseFragment;
                }
                m2.e(TAG, "fragment is hidden, next.", null);
            }
        }
        return null;
    }

    private boolean useKeyboardCoverMode(WeakReference<MMFragment> weakReference) {
        MMFragment mMFragment;
        if (weakReference == null || (mMFragment = weakReference.get()) == null || !(mMFragment instanceof BaseFragment)) {
            return false;
        }
        return ((BaseFragment) mMFragment).useKeyboardCoverMode();
    }

    public void attachOnlyActivity() {
        ActivityController.attachOnlyActivity(this);
    }

    @Override // com.tencent.mm.ui.MMFragmentActivity, androidx.appcompat.app.AppCompatActivity, android.app.Activity
    public View findViewById(int i16) {
        return super.findViewById(i16);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        super.finish();
        this.isDestroyByThisFinish = true;
        ActivityController.detach(this);
        m2.j(TAG, "BaseFrActivity finish exec! " + Log.getStackTraceString(new Throwable("the stack of finish: ")), null);
    }

    public View getKBLayout() {
        BaseFragment baseFragment = topShowFragment();
        if (baseFragment != null) {
            return baseFragment.findViewById(R.id.o1v);
        }
        m2.e(TAG, "fragment == null.", null);
        return null;
    }

    public MyKeyboardWindow getKeyboard() {
        BaseFragment baseFragment = topShowFragment();
        if (baseFragment != null) {
            return (MyKeyboardWindow) baseFragment.findViewById(com.tenpay.R.id.tenpay_num_keyboard);
        }
        m2.e(TAG, "fragment == null.", null);
        return null;
    }

    public TenpaySecureEditText getTenpaySecureEditText() {
        BaseFragment baseFragment = topShowFragment();
        if (baseFragment == null) {
            m2.e(TAG, "fragment == null.", null);
            return null;
        }
        View viewFindViewById = baseFragment.findViewById(R.id.pbn);
        if (viewFindViewById instanceof TenpaySecureEditText) {
            return (TenpaySecureEditText) viewFindViewById;
        }
        return null;
    }

    public void hideTenpayKB() throws Resources.NotFoundException {
        hideTenpayKB(null, null);
    }

    public boolean needToShowClearIcon(TenpaySecureEditText tenpaySecureEditText) {
        return (tenpaySecureEditText.getText().toString().equals("") || TenpaySecureEditText.EditState.PASSWORD == tenpaySecureEditText.getEditState() || TenpaySecureEditText.EditState.CVV_PAYMENT == tenpaySecureEditText.getEditState() || TenpaySecureEditText.EditState.CVV_4_PAYMENT == tenpaySecureEditText.getEditState()) ? false : true;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        m2.j(TAG, "onCreate", null);
        super.onCreate(bundle);
        ActivityController.attach(this);
        int intExtra = getIntent().getIntExtra(ConstantsKinda.INTENT_ENTER_ANIMATION, -1);
        if (intExtra != -1) {
            overridePendingTransition(intExtra, 0);
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        m2.j(TAG, "onDestroy", null);
        if (!this.isDestroyByThisFinish) {
            ActivityController.detach(this);
        }
        super.onDestroy();
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onResume() {
        super.onResume();
        ActivityController.attach(this);
    }

    public void scrollTo(View view, int i16, int i17) {
        if (view != null) {
            view.scrollTo(i16, i17);
        }
    }

    public void scrollToFormEditPosAfterShowTenPay(View view, View view2, int i16) {
        if (view != null) {
            int[] iArr = new int[2];
            view2.getLocationInWindow(iArr);
            int iK = (a.k(getContext()) - (iArr[1] + view2.getHeight())) - a.b(getContext(), i16);
            int i17 = HARDCODE_TENPAY_KEYBOARD_HEIGHT;
            if (iK <= 0 || iK >= i17) {
                return;
            }
            view.post(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.7
                final /* synthetic */ View val$rootView;
                final /* synthetic */ int val$scrollDistance;

                public AnonymousClass7(View view3, int i162) {
                    view = view3;
                    i = i162;
                }

                @Override // java.lang.Runnable
                public void run() {
                    view.scrollBy(0, i);
                }
            });
        }
    }

    public void setEditFocusListener(View view, int i16, boolean z16) {
        setEditFocusListener(view, i16, z16, true);
    }

    public void setTenpayKBStateCallBackListener(IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener) {
        this.mTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
    }

    public void setTenpayKBStateListener(m mVar) {
        this.mTenpayKBStateListener = mVar;
    }

    public void showTenpayKB(View view, WeakReference<MMFragment> weakReference) throws Resources.NotFoundException {
        if (view == null || view.isShown()) {
            return;
        }
        if (!useKeyboardCoverMode(weakReference)) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            m mVar = this.mTenpayKBStateListener;
            if (mVar != null) {
                mVar.onVisibleStateChange(true);
            }
            if (this.mTenpayKBStateCallBackListener != null) {
                view.post(new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.6
                    final /* synthetic */ View val$kbLayout;

                    public AnonymousClass6(View view2) {
                        view = view2;
                    }

                    @Override // java.lang.Runnable
                    public void run() {
                        BaseFrActivity.this.mTenpayKBStateCallBackListener.onCallBackKinda(true, view.getHeight(), null);
                    }
                });
                return;
            }
            return;
        }
        View viewFindViewById = view2.findViewById(com.tenpay.R.id.tenpay_keyboard_top_line);
        ArrayList arrayList2 = new ArrayList();
        ThreadLocal threadLocal2 = c.f279565a;
        arrayList2.add(8);
        Collections.reverse(arrayList2);
        ie0.a.d(viewFindViewById, arrayList2.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList2.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById2 = view2.findViewById(com.tenpay.R.id.tenpay_push_down);
        ArrayList arrayList3 = new ArrayList();
        arrayList3.add(8);
        Collections.reverse(arrayList3);
        ie0.a.d(viewFindViewById2, arrayList3.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById2.setVisibility(((Integer) arrayList3.get(0)).intValue());
        ie0.a.f(viewFindViewById2, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ArrayList arrayList4 = new ArrayList();
        arrayList4.add(0);
        Collections.reverse(arrayList4);
        ie0.a.d(view2, arrayList4.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList4.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "showTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m mVar2 = this.mTenpayKBStateListener;
        IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener = this.mTenpayKBStateCallBackListener;
        Animation animationLoadAnimation = AnimationUtils.loadAnimation(this, R.anim.e0);
        animationLoadAnimation.setInterpolator(new LinearInterpolator());
        animationLoadAnimation.setDuration(200L);
        animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.5
            private byte _hellAccFlag_;
            final /* synthetic */ View val$kbLayout;
            final /* synthetic */ IWalletTenpayKBStateCallBackListener val$tempTenpayKBStateCallBackListener;
            final /* synthetic */ m val$tempTenpayKBStateListener;

            public AnonymousClass5(View view2, m mVar22, IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener2) {
                view = view2;
                mVar = mVar22;
                iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener2;
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationEnd(Animation animation) {
                m mVar3 = mVar;
                if (mVar3 != null) {
                    mVar3.onVisibleStateChange(true);
                }
                IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener2 = iWalletTenpayKBStateCallBackListener;
                if (iWalletTenpayKBStateCallBackListener2 != null) {
                    iWalletTenpayKBStateCallBackListener2.onCallBackKinda(true, view.getHeight(), null);
                }
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationRepeat(Animation animation) {
            }

            @Override // android.view.animation.Animation.AnimationListener
            public void onAnimationStart(Animation animation) {
                View view2 = view;
                ArrayList arrayList5 = new ArrayList();
                ThreadLocal threadLocal3 = c.f279565a;
                arrayList5.add(0);
                Collections.reverse(arrayList5);
                ie0.a.d(view2, arrayList5.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity$5", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                view2.setVisibility(((Integer) arrayList5.get(0)).intValue());
                ie0.a.f(view2, "com/tencent/kinda/framework/widget/base/BaseFrActivity$5", "onAnimationStart", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            }
        });
        view2.startAnimation(animationLoadAnimation);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.plugin.appbrand.widget.input.w4
    public void showVKB() {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    public BaseFragment topShowFragment() {
        return topShowFragmentOf(getSupportFragmentManager().getFragments());
    }

    public void hideTenpayKB(View view, WeakReference<MMFragment> weakReference) throws Resources.NotFoundException {
        if (view == null || !view.isShown()) {
            return;
        }
        if (useKeyboardCoverMode(weakReference)) {
            Animation animationLoadAnimation = AnimationUtils.loadAnimation(getContext(), R.anim.e1);
            animationLoadAnimation.setDuration(200L);
            animationLoadAnimation.setInterpolator(new LinearInterpolator());
            animationLoadAnimation.setAnimationListener(new Animation.AnimationListener() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.4
                private byte _hellAccFlag_;
                final /* synthetic */ View val$kbLayout;
                final /* synthetic */ IWalletTenpayKBStateCallBackListener val$tempTenpayKBStateCallBackListener;
                final /* synthetic */ m val$tempTenpayKBStateListener;

                public AnonymousClass4(View view2, m mVar, IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener) {
                    view = view2;
                    mVar = mVar;
                    iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationEnd(Animation animation) {
                    View view2 = view;
                    ArrayList arrayList = new ArrayList();
                    ThreadLocal threadLocal = c.f279565a;
                    arrayList.add(8);
                    Collections.reverse(arrayList);
                    ie0.a.d(view2, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    view2.setVisibility(((Integer) arrayList.get(0)).intValue());
                    ie0.a.f(view2, "com/tencent/kinda/framework/widget/base/BaseFrActivity$4", "onAnimationEnd", "(Landroid/view/animation/Animation;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
                    m mVar = mVar;
                    if (mVar != null) {
                        mVar.onVisibleStateChange(false);
                    }
                    IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
                    if (iWalletTenpayKBStateCallBackListener != null) {
                        iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, view.getHeight(), null);
                    }
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationRepeat(Animation animation) {
                }

                @Override // android.view.animation.Animation.AnimationListener
                public void onAnimationStart(Animation animation) {
                }
            });
            view2.startAnimation(animationLoadAnimation);
            return;
        }
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = c.f279565a;
        arrayList.add(8);
        Collections.reverse(arrayList);
        ie0.a.d(view2, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "hideTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view2.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view2, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "hideTenpayKB", "(Landroid/view/View;Ljava/lang/ref/WeakReference;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        m mVar = this.mTenpayKBStateListener;
        if (mVar != null) {
            mVar.onVisibleStateChange(false);
        }
        IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener = this.mTenpayKBStateCallBackListener;
        if (iWalletTenpayKBStateCallBackListener != null) {
            iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, view2.getHeight(), null);
        }
    }

    public void setEditFocusListener(View view, int i16, boolean z16, boolean z17) {
        setEditFocusListener(view, i16, z16, z17, null, false, null);
    }

    public void setEditFocusListener(View view, int i16, boolean z16, boolean z17, MMFragment mMFragment, boolean z18, IEditFocusChangeCallback iEditFocusChangeCallback) {
        MyKeyboardWindow keyboard = getKeyboard(mMFragment);
        View kBLayout = getKBLayout(mMFragment);
        if (keyboard == null || kBLayout == null) {
            return;
        }
        View viewFindViewById = kBLayout.findViewById(com.tenpay.R.id.tenpay_push_down);
        View viewFindViewById2 = kBLayout.findViewById(com.tenpay.R.id.tenpay_keyboard_top_line);
        if (z18) {
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList2 = new ArrayList();
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById2, arrayList2.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        } else {
            ArrayList arrayList3 = new ArrayList();
            ThreadLocal threadLocal2 = c.f279565a;
            arrayList3.add(0);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById, arrayList3.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            ArrayList arrayList4 = new ArrayList();
            arrayList4.add(0);
            Collections.reverse(arrayList4);
            ie0.a.d(viewFindViewById2, arrayList4.toArray(), "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById2.setVisibility(((Integer) arrayList4.get(0)).intValue());
            ie0.a.f(viewFindViewById2, "com/tencent/kinda/framework/widget/base/BaseFrActivity", "setEditFocusListener", "(Landroid/view/View;IZZLcom/tencent/mm/ui/MMFragment;ZLcom/tencent/kinda/framework/widget/base/BaseFrActivity$IEditFocusChangeCallback;)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        EditText editText = view instanceof TenpaySecureEditText ? (EditText) view : (EditText) view.findViewById(R.id.pbn);
        if (editText == null) {
            return;
        }
        r1.x0(editText);
        WeakReference weakReference = new WeakReference(mMFragment);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.1
            final /* synthetic */ int val$editMode;
            final /* synthetic */ IEditFocusChangeCallback val$focusChangeCallback;
            final /* synthetic */ MMFragment val$fragment;
            final /* synthetic */ EditText val$hintTv;
            final /* synthetic */ boolean val$isShowFirstTime;
            final /* synthetic */ boolean val$isShowSysKB;
            final /* synthetic */ View val$mKBLayout;
            final /* synthetic */ MyKeyboardWindow val$mKeyboard;
            final /* synthetic */ View val$parent;
            final /* synthetic */ WeakReference val$weakFragment;

            /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$1$1 */
            public class RunnableC00071 implements Runnable {
                final /* synthetic */ View val$view;

                public RunnableC00071(View view3) {
                    view = view3;
                }

                @Override // java.lang.Runnable
                public void run() throws Resources.NotFoundException {
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    View kBLayout = BaseFrActivity.this.getKBLayout(mMFragment);
                    View view3 = view;
                    if (view3 == kBLayout) {
                        if (!view3.isShown() && view.getVisibility() == 0) {
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            if (z || BaseFrActivity.this.isVKBFirstTimeShown) {
                                BaseFrActivity baseFrActivity = BaseFrActivity.this;
                                baseFrActivity.isVKBFirstTimeShown = true;
                                baseFrActivity.showTenpayKB(view, weakReference);
                            }
                        }
                        View view22 = view;
                        if (view22 instanceof WalletFormView) {
                            WalletFormView walletFormView = (WalletFormView) view22;
                            if ((w1.J() || walletFormView.getEncrptType() == 100) && (!w1.J() || walletFormView.getEncrptType() == 0)) {
                                myKeyboardWindow.resetSecureAccessibility();
                                editText.setAccessibilityDelegate(null);
                            } else {
                                e eVar = new e(true);
                                myKeyboardWindow.setSecureAccessibility(eVar);
                                editText.setAccessibilityDelegate(eVar);
                            }
                        }
                        if (view instanceof EditHintPasswdView) {
                            e eVar2 = new e(true);
                            BaseFrActivity.this.getContext();
                            Pattern pattern2 = r1.f200865a;
                            myKeyboardWindow.setSecureAccessibility(eVar2);
                            editText.setAccessibilityDelegate(eVar2);
                        }
                        AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                        View view32 = view;
                        Pattern pattern22 = r1.f200865a;
                        if (view32 instanceof EditHintPasswdView) {
                            r1.Q(view32, myKeyboardWindow);
                        }
                        AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                        myKeyboardWindow.setXMode(i);
                        myKeyboardWindow.setInputEditText((EditText) view);
                        ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    }
                }
            }

            /* renamed from: com.tencent.kinda.framework.widget.base.BaseFrActivity$1$2 */
            public class AnonymousClass2 implements Runnable {
                final /* synthetic */ boolean val$doNotHideKB;

                public AnonymousClass2(boolean z162) {
                    z = z162;
                }

                @Override // java.lang.Runnable
                public void run() throws Resources.NotFoundException {
                    if (!z) {
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        BaseFrActivity.this.hideTenpayKB(view, weakReference);
                    }
                    if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                        BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                        BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
                    }
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    if (z) {
                        ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                    }
                }
            }

            public AnonymousClass1(boolean z162, MMFragment mMFragment2, View kBLayout2, boolean z172, WeakReference weakReference2, View view2, MyKeyboardWindow keyboard2, EditText editText2, int i162, IEditFocusChangeCallback iEditFocusChangeCallback2) {
                z = z162;
                mMFragment = mMFragment2;
                view = kBLayout2;
                z = z172;
                weakReference = weakReference2;
                view = view2;
                myKeyboardWindow = keyboard2;
                editText = editText2;
                i = i162;
                iEditFocusChangeCallback = iEditFocusChangeCallback2;
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view3, boolean z162) {
                if (!view3.isFocused() || z) {
                    View view2 = view;
                    Pattern pattern = r1.f200865a;
                    if (view2 instanceof EditHintPasswdView) {
                        r1.r0(view2, myKeyboardWindow);
                    }
                    IEditFocusChangeCallback iEditFocusChangeCallback2 = iEditFocusChangeCallback;
                    AnonymousClass2 anonymousClass2 = new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.1.2
                        final /* synthetic */ boolean val$doNotHideKB;

                        public AnonymousClass2(boolean z1622) {
                            z = z1622;
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Resources.NotFoundException {
                            if (!z) {
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                BaseFrActivity.this.hideTenpayKB(view, weakReference);
                            }
                            if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                                BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                                BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
                            }
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            if (z) {
                                ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                            }
                        }
                    };
                    WeakReference weakReference2 = weakReference;
                    if (weakReference2 != null && (weakReference2.get() instanceof ModalFragment) && ((ModalFragment) weakReference.get()).useImmediateKeyboardAnimation()) {
                        view3.post(anonymousClass2);
                    } else {
                        new q3().postDelayed(anonymousClass2, 200L);
                    }
                } else {
                    ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view3.getWindowToken(), 0);
                    RunnableC00071 runnableC00071 = new Runnable() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.1.1
                        final /* synthetic */ View val$view;

                        public RunnableC00071(View view32) {
                            view = view32;
                        }

                        @Override // java.lang.Runnable
                        public void run() throws Resources.NotFoundException {
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            View kBLayout2 = BaseFrActivity.this.getKBLayout(mMFragment);
                            View view32 = view;
                            if (view32 == kBLayout2) {
                                if (!view32.isShown() && view.getVisibility() == 0) {
                                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                    if (z || BaseFrActivity.this.isVKBFirstTimeShown) {
                                        BaseFrActivity baseFrActivity = BaseFrActivity.this;
                                        baseFrActivity.isVKBFirstTimeShown = true;
                                        baseFrActivity.showTenpayKB(view, weakReference);
                                    }
                                }
                                View view22 = view;
                                if (view22 instanceof WalletFormView) {
                                    WalletFormView walletFormView = (WalletFormView) view22;
                                    if ((w1.J() || walletFormView.getEncrptType() == 100) && (!w1.J() || walletFormView.getEncrptType() == 0)) {
                                        myKeyboardWindow.resetSecureAccessibility();
                                        editText.setAccessibilityDelegate(null);
                                    } else {
                                        e eVar = new e(true);
                                        myKeyboardWindow.setSecureAccessibility(eVar);
                                        editText.setAccessibilityDelegate(eVar);
                                    }
                                }
                                if (view instanceof EditHintPasswdView) {
                                    e eVar2 = new e(true);
                                    BaseFrActivity.this.getContext();
                                    Pattern pattern2 = r1.f200865a;
                                    myKeyboardWindow.setSecureAccessibility(eVar2);
                                    editText.setAccessibilityDelegate(eVar2);
                                }
                                AnonymousClass1 anonymousClass13 = AnonymousClass1.this;
                                View view322 = view;
                                Pattern pattern22 = r1.f200865a;
                                if (view322 instanceof EditHintPasswdView) {
                                    r1.Q(view322, myKeyboardWindow);
                                }
                                AnonymousClass1 anonymousClass14 = AnonymousClass1.this;
                                myKeyboardWindow.setXMode(i);
                                myKeyboardWindow.setInputEditText((EditText) view);
                                ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                            }
                        }
                    };
                    WeakReference weakReference22 = weakReference;
                    if (weakReference22 != null && (weakReference22.get() instanceof ModalFragment) && ((ModalFragment) weakReference.get()).useImmediateKeyboardAnimation()) {
                        view32.post(runnableC00071);
                    } else {
                        new q3().postDelayed(runnableC00071, 300L);
                    }
                }
                if (view32 instanceof TenpaySecureEditText) {
                    TenpaySecureEditText tenpaySecureEditText = (TenpaySecureEditText) view32;
                    if (tenpaySecureEditText.getTag() instanceof MMKEditText) {
                        MMKEditText mMKEditText = (MMKEditText) tenpaySecureEditText.getTag();
                        if (!tenpaySecureEditText.isFocused()) {
                            mMKEditText.setVisibleClearIcon(false);
                            mMKEditText.callBackKindaTextEndEditing();
                            return;
                        } else {
                            if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                                mMKEditText.setVisibleClearIcon(true);
                                return;
                            }
                            return;
                        }
                    }
                    if (tenpaySecureEditText.getTag() instanceof KindaSecureEditTextImpl) {
                        if (!tenpaySecureEditText.isFocused()) {
                            ((KindaSecureEditTextImpl) tenpaySecureEditText.getTag()).setVisibleClearIcon(false);
                            return;
                        } else {
                            if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                                ((KindaSecureEditTextImpl) tenpaySecureEditText.getTag()).setVisibleClearIcon(true);
                                return;
                            }
                            return;
                        }
                    }
                    if (!tenpaySecureEditText.isFocused()) {
                        tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], tenpaySecureEditText.getCompoundDrawables()[1], null, tenpaySecureEditText.getCompoundDrawables()[3]);
                    } else if (BaseFrActivity.this.needToShowClearIcon(tenpaySecureEditText)) {
                        tenpaySecureEditText.setCompoundDrawables(tenpaySecureEditText.getCompoundDrawables()[0], tenpaySecureEditText.getCompoundDrawables()[1], tenpaySecureEditText.getClearBtnDrawable(), tenpaySecureEditText.getCompoundDrawables()[3]);
                    }
                }
            }
        });
        editText2.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.2
            final /* synthetic */ int val$editMode;
            final /* synthetic */ EditText val$hintTv;
            final /* synthetic */ boolean val$isShowSysKB;
            final /* synthetic */ View val$mKBLayout;
            final /* synthetic */ MyKeyboardWindow val$mKeyboard;
            final /* synthetic */ WeakReference val$weakFragment;

            public AnonymousClass2(View kBLayout2, boolean z162, WeakReference weakReference2, MyKeyboardWindow keyboard2, int i162, EditText editText2) {
                view = kBLayout2;
                z = z162;
                weakReference = weakReference2;
                myKeyboardWindow = keyboard2;
                i = i162;
                editText = editText2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) throws Resources.NotFoundException {
                if (!view.isShown() && !z) {
                    BaseFrActivity.this.showTenpayKB(view, weakReference);
                    myKeyboardWindow.setXMode(i);
                } else if (z) {
                    BaseFrActivity.this.hideTenpayKB(view, weakReference);
                    ((InputMethodManager) BaseFrActivity.this.getContext().getSystemService("input_method")).showSoftInput(editText, 0);
                }
            }
        });
        viewFindViewById.setOnClickListener(new View.OnClickListener() { // from class: com.tencent.kinda.framework.widget.base.BaseFrActivity.3
            final /* synthetic */ View val$mKBLayout;
            final /* synthetic */ WeakReference val$weakFragment;

            public AnonymousClass3(View kBLayout2, WeakReference weakReference2) {
                view = kBLayout2;
                weakReference = weakReference2;
            }

            @Override // android.view.View.OnClickListener
            public void onClick(View view2) throws Resources.NotFoundException {
                BaseFrActivity.this.hideTenpayKB(view, weakReference);
                if (BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard != null) {
                    BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard.scrollTo(0, 0);
                    BaseFrActivity.this.m_scrollViewBecouseOfKeyBoard = null;
                }
            }
        });
    }

    public View getKBLayout(MMFragment mMFragment) {
        if (mMFragment == null) {
            m2.j(TAG, "fragment == null", null);
            return getKBLayout();
        }
        return mMFragment.findViewById(R.id.o1v);
    }

    public MyKeyboardWindow getKeyboard(MMFragment mMFragment) {
        if (mMFragment == null) {
            m2.j(TAG, "fragment == null", null);
            return getKeyboard();
        }
        return (MyKeyboardWindow) mMFragment.findViewById(com.tenpay.R.id.tenpay_num_keyboard);
    }
}
