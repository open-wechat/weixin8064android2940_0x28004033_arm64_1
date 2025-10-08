package com.tencent.kinda.framework.widget.tools;

import android.content.Context;
import android.view.View;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.FrameLayout;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import com.tencent.kinda.framework.R;
import com.tencent.kinda.framework.widget.base.BaseFrActivity;
import com.tencent.kinda.framework.widget.base.BaseFragment;
import com.tencent.kinda.framework.widget.base.MMKEditText;
import com.tencent.mm.framework.app.UIPageFragmentActivity;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.wallet_core.keyboard.WcPayKeyboard;
import com.tencent.mm.wallet_core.ui.r1;
import com.tenpay.android.wechat.TenpaySecureEditText;

/* loaded from: classes10.dex */
public class KindaWcKeyboardHelpr {
    private static String TAG = "MicroMsg.KindaWcKeyboardHelper";

    /* renamed from: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr$1 */
    public class AnonymousClass1 implements View.OnFocusChangeListener {
        private boolean firstTime = true;
        final /* synthetic */ EditText val$editText;
        final /* synthetic */ BaseFragment val$finalFragment;
        final /* synthetic */ BaseFragment val$finalFragment1;
        final /* synthetic */ WcPayKeyboard val$finalKeyboard;
        final /* synthetic */ BaseFrActivity.IWalletTenpayKBStateCallBackListener val$keyboardListener;
        final /* synthetic */ MMKEditText val$kindaEditText;

        /* renamed from: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr$1$1 */
        public class RunnableC00111 implements Runnable {
            final /* synthetic */ View val$v;

            public RunnableC00111(View view) {
                view = view;
            }

            @Override // java.lang.Runnable
            public void run() {
                if ((!wcPayKeyboard.isShown() || wcPayKeyboard.r()) && view.isShown()) {
                    wcPayKeyboard.u();
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    iWalletTenpayKBStateCallBackListener.onCallBackKinda(true, 0.0f, baseFragment);
                    AnonymousClass1.this.firstTime = false;
                }
                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                wcPayKeyboard.setInputEditText(editText);
                ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
            }
        }

        /* renamed from: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr$1$2 */
        public class AnonymousClass2 implements Runnable {
            public AnonymousClass2() {
            }

            @Override // java.lang.Runnable
            public void run() {
                BaseFragment baseFragment = uIPageFragmentActivity.topShowFragment();
                if (baseFragment != null) {
                    baseFragment.hideWcPayKeyboard();
                }
                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, 0.0f, baseFragment);
            }
        }

        public AnonymousClass1(WcPayKeyboard wcPayKeyboard, BaseFrActivity.IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener, BaseFragment baseFragment, EditText editText, BaseFragment baseFragment2, MMKEditText mMKEditText) {
            wcPayKeyboard = wcPayKeyboard;
            iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener;
            baseFragment = baseFragment;
            editText = editText;
            baseFragment = baseFragment2;
            mMKEditText = mMKEditText;
        }

        @Override // android.view.View.OnFocusChangeListener
        public void onFocusChange(View view, boolean z16) {
            BaseFragment baseFragment = uIPageFragmentActivity.topShowFragment();
            if (baseFragment != null) {
                if (z16) {
                    ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                    baseFragment.getWcpayKeyboardAnimationHandler().removeCallbacksAndMessages(null);
                    baseFragment.getWcpayKeyboardAnimationHandler().postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr.1.1
                        final /* synthetic */ View val$v;

                        public RunnableC00111(View view2) {
                            view = view2;
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            if ((!wcPayKeyboard.isShown() || wcPayKeyboard.r()) && view.isShown()) {
                                wcPayKeyboard.u();
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                iWalletTenpayKBStateCallBackListener.onCallBackKinda(true, 0.0f, baseFragment);
                                AnonymousClass1.this.firstTime = false;
                            }
                            AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                            wcPayKeyboard.setInputEditText(editText);
                            ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                        }
                    }, 200L);
                } else {
                    baseFragment.getWcpayKeyboardAnimationHandler().removeCallbacksAndMessages(null);
                    baseFragment.getWcpayKeyboardAnimationHandler().postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr.1.2
                        public AnonymousClass2() {
                        }

                        @Override // java.lang.Runnable
                        public void run() {
                            BaseFragment baseFragment2 = uIPageFragmentActivity.topShowFragment();
                            if (baseFragment2 != null) {
                                baseFragment2.hideWcPayKeyboard();
                            }
                            AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                            iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, 0.0f, baseFragment);
                        }
                    }, 200L);
                }
            }
            mMKEditText.invokeInitialOnFocusChangeListener(view2, z16);
        }
    }

    public static WcPayKeyboard bind(UIPageFragmentActivity uIPageFragmentActivity, MMKEditText mMKEditText, String str, BaseFrActivity.IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener) {
        Fragment fragmentFindFragment;
        TenpaySecureEditText editText = mMKEditText.getEditText();
        try {
            fragmentFindFragment = FragmentManager.findFragment(editText);
        } catch (IllegalStateException e16) {
            m2.e(TAG, "error", null);
            m2.n(TAG, e16, "", new Object[0]);
        }
        BaseFragment current = fragmentFindFragment instanceof BaseFragment ? (BaseFragment) fragmentFindFragment : null;
        if (current == null) {
            current = uIPageFragmentActivity.f64156g.getCurrent();
        }
        BaseFragment baseFragment = current;
        WcPayKeyboard wcPayKeyboard = (WcPayKeyboard) baseFragment.findViewById(R.id.wc_pay_keyboard);
        if (wcPayKeyboard != null) {
            m2.j(TAG, "has exist keyboard", null);
        } else {
            wcPayKeyboard = str.equals("") ? new WcPayKeyboard((Context) uIPageFragmentActivity, false) : new WcPayKeyboard(uIPageFragmentActivity);
            wcPayKeyboard.setId(R.id.wc_pay_keyboard);
            FrameLayout frameLayout = (FrameLayout) baseFragment.findViewById(R.id.container_layout);
            if (frameLayout == null) {
                m2.s(TAG, "can not find content layout", null);
                return null;
            }
            FrameLayout.LayoutParams layoutParams = new FrameLayout.LayoutParams(-1, -2);
            layoutParams.gravity = 80;
            frameLayout.addView(wcPayKeyboard, layoutParams);
            wcPayKeyboard.setVisibility(8);
        }
        WcPayKeyboard wcPayKeyboard2 = wcPayKeyboard;
        if (!x8.K0(str)) {
            wcPayKeyboard2.setActionText(str);
        }
        r1.x0(editText);
        editText.setOnFocusChangeListener(new View.OnFocusChangeListener() { // from class: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr.1
            private boolean firstTime = true;
            final /* synthetic */ EditText val$editText;
            final /* synthetic */ BaseFragment val$finalFragment;
            final /* synthetic */ BaseFragment val$finalFragment1;
            final /* synthetic */ WcPayKeyboard val$finalKeyboard;
            final /* synthetic */ BaseFrActivity.IWalletTenpayKBStateCallBackListener val$keyboardListener;
            final /* synthetic */ MMKEditText val$kindaEditText;

            /* renamed from: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr$1$1 */
            public class RunnableC00111 implements Runnable {
                final /* synthetic */ View val$v;

                public RunnableC00111(View view2) {
                    view = view2;
                }

                @Override // java.lang.Runnable
                public void run() {
                    if ((!wcPayKeyboard.isShown() || wcPayKeyboard.r()) && view.isShown()) {
                        wcPayKeyboard.u();
                        AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                        iWalletTenpayKBStateCallBackListener.onCallBackKinda(true, 0.0f, baseFragment);
                        AnonymousClass1.this.firstTime = false;
                    }
                    AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                    wcPayKeyboard.setInputEditText(editText);
                    ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                }
            }

            /* renamed from: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr$1$2 */
            public class AnonymousClass2 implements Runnable {
                public AnonymousClass2() {
                }

                @Override // java.lang.Runnable
                public void run() {
                    BaseFragment baseFragment2 = uIPageFragmentActivity.topShowFragment();
                    if (baseFragment2 != null) {
                        baseFragment2.hideWcPayKeyboard();
                    }
                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                    iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, 0.0f, baseFragment);
                }
            }

            public AnonymousClass1(WcPayKeyboard wcPayKeyboard22, BaseFrActivity.IWalletTenpayKBStateCallBackListener iWalletTenpayKBStateCallBackListener2, BaseFragment baseFragment2, EditText editText2, BaseFragment baseFragment22, MMKEditText mMKEditText2) {
                wcPayKeyboard = wcPayKeyboard22;
                iWalletTenpayKBStateCallBackListener = iWalletTenpayKBStateCallBackListener2;
                baseFragment = baseFragment22;
                editText = editText2;
                baseFragment = baseFragment22;
                mMKEditText = mMKEditText2;
            }

            @Override // android.view.View.OnFocusChangeListener
            public void onFocusChange(View view2, boolean z16) {
                BaseFragment baseFragment2 = uIPageFragmentActivity.topShowFragment();
                if (baseFragment2 != null) {
                    if (z16) {
                        ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view2.getWindowToken(), 0);
                        baseFragment2.getWcpayKeyboardAnimationHandler().removeCallbacksAndMessages(null);
                        baseFragment2.getWcpayKeyboardAnimationHandler().postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr.1.1
                            final /* synthetic */ View val$v;

                            public RunnableC00111(View view22) {
                                view = view22;
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                if ((!wcPayKeyboard.isShown() || wcPayKeyboard.r()) && view.isShown()) {
                                    wcPayKeyboard.u();
                                    AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                    iWalletTenpayKBStateCallBackListener.onCallBackKinda(true, 0.0f, baseFragment);
                                    AnonymousClass1.this.firstTime = false;
                                }
                                AnonymousClass1 anonymousClass12 = AnonymousClass1.this;
                                wcPayKeyboard.setInputEditText(editText);
                                ((InputMethodManager) uIPageFragmentActivity.getSystemService("input_method")).hideSoftInputFromWindow(view.getWindowToken(), 0);
                            }
                        }, 200L);
                    } else {
                        baseFragment2.getWcpayKeyboardAnimationHandler().removeCallbacksAndMessages(null);
                        baseFragment2.getWcpayKeyboardAnimationHandler().postDelayed(new Runnable() { // from class: com.tencent.kinda.framework.widget.tools.KindaWcKeyboardHelpr.1.2
                            public AnonymousClass2() {
                            }

                            @Override // java.lang.Runnable
                            public void run() {
                                BaseFragment baseFragment22 = uIPageFragmentActivity.topShowFragment();
                                if (baseFragment22 != null) {
                                    baseFragment22.hideWcPayKeyboard();
                                }
                                AnonymousClass1 anonymousClass1 = AnonymousClass1.this;
                                iWalletTenpayKBStateCallBackListener.onCallBackKinda(false, 0.0f, baseFragment);
                            }
                        }, 200L);
                    }
                }
                mMKEditText.invokeInitialOnFocusChangeListener(view22, z16);
            }
        });
        return wcPayKeyboard22;
    }
}
