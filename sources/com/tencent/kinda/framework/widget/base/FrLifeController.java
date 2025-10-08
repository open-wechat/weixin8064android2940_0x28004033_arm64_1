package com.tencent.kinda.framework.widget.base;

import android.content.Intent;
import android.graphics.Bitmap;
import android.os.Bundle;
import android.provider.Settings;
import android.view.View;
import android.view.ViewGroup;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentManager;
import androidx.fragment.app.i2;
import androidx.fragment.app.p1;
import bv4.n0;
import com.tencent.kinda.framework.R;
import com.tencent.kinda.framework.app.MainFragment;
import com.tencent.kinda.framework.widget.tools.ConstantsKinda;
import com.tencent.kinda.gen.AndroidWindowAdjustMode;
import com.tencent.kinda.gen.DynamicColor;
import com.tencent.kinda.gen.ITransmitKvData;
import com.tencent.kinda.gen.IUIPage;
import com.tencent.kinda.gen.IUIPagePlatformFuncDelegate;
import com.tencent.kinda.gen.ReportEvent;
import com.tencent.kinda.gen.ViewReportStruct;
import com.tencent.kinda.gen.VoidBoolI32Callback;
import com.tencent.kinda.gen.VoidCallback;
import com.tencent.liteapp.storage.WxaLiteAppInfo;
import com.tencent.mm.feature.lite.i;
import com.tencent.mm.plugin.appbrand.launching.oc;
import com.tencent.mm.plugin.appbrand.service.b5;
import com.tencent.mm.plugin.lite.LiteAppCenter;
import com.tencent.mm.plugin.lite.r;
import com.tencent.mm.plugin.lite.s;
import com.tencent.mm.sdk.platformtools.c4;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.sdk.platformtools.x;
import com.tencent.mm.sdk.platformtools.x8;
import com.tencent.mm.vfs.q7;
import com.tencent.mm.vfs.w6;
import com.tencent.mm.wallet_core.ui.r1;
import h21.e3;
import h21.f3;
import i40.f0;
import i40.g0;
import iw1.c0;
import iw1.e0;
import j11.w0;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Stack;
import java.util.regex.Pattern;
import kc.d;
import nt0.kc;
import oq4.l;
import org.json.JSONException;
import org.json.JSONObject;
import oy1.e;
import r35.g;

/* loaded from: classes12.dex */
public class FrLifeController {
    public static final String HandleControlInfoAction = "handleControlInfo";
    public static final String PageNotifyAction = "pageNotify";
    public static final String TAG = "MicroMsg.FragmentController";
    private BaseFrActivity activity;
    private Stack<BaseFragment> mFragmentBackStack;
    private int fragmentCount = 0;
    private int webviewCount = 0;
    private int tinyappCount = 0;
    private int liteAppCount = 0;
    private boolean needTinyCallback = true;
    private MainFragment webViewFragment = null;
    private MainFragment tinyAppFragment = null;
    private MainFragment liteAppFragment = null;

    /* renamed from: com.tencent.kinda.framework.widget.base.FrLifeController$1 */
    public class AnonymousClass1 implements p1 {
        public AnonymousClass1() {
        }

        @Override // androidx.fragment.app.p1
        public void onBackStackChanged() {
            FragmentManager supportFragmentManager = FrLifeController.this.activity.getSupportFragmentManager();
            m2.j(FrLifeController.TAG, "onBackstackChanged: %s, fragments: %s", Integer.valueOf(supportFragmentManager.getBackStackEntryCount()), supportFragmentManager.getFragments());
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.FrLifeController$2 */
    public class AnonymousClass2 implements IFrLife {
        final /* synthetic */ BaseFragment val$fragment;

        public AnonymousClass2(BaseFragment baseFragment) {
            baseFragment = baseFragment;
        }

        @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
        public void onDestroyView() {
            m2.j(FrLifeController.TAG, "onDestroyView " + baseFragment, null);
            if (FrLifeController.this.mFragmentBackStack.search(baseFragment) > 0) {
                if (FrLifeController.this.getFragMent(-1) == baseFragment) {
                    FrLifeController.this.setAccessibilityState(true, -2);
                } else {
                    FrLifeController.this.setAccessibilityState(true, -1);
                }
            }
            BaseFragment coveredFragment = baseFragment.getCoveredFragment();
            if (coveredFragment == null || !coveredFragment.equals(FrLifeController.this.getFragMent(-1))) {
                return;
            }
            m2.j(FrLifeController.TAG, "From onDestroyView, active covered fragment: " + coveredFragment, null);
            coveredFragment.willActive();
        }

        @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
        public void onPause() {
        }

        @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
        public void onResume() {
        }

        @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
        public void onViewCreate(Bundle bundle) {
            m2.j(FrLifeController.TAG, "onViewCreate " + baseFragment, null);
            if (!baseFragment.isActive()) {
                m2.j(FrLifeController.TAG, "From onResume, Active create view fragment: " + baseFragment, null);
                baseFragment.willActive();
            }
            BaseFragment fragMent = FrLifeController.this.getFragMent(-2);
            if (fragMent != null && (baseFragment instanceof MainFragment) && fragMent.isActive()) {
                m2.j(FrLifeController.TAG, "From onCreateView, DeActive covered fragment: " + baseFragment, null);
                fragMent.willDeActive();
                baseFragment.recordCoveredFragment(fragMent);
            }
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.FrLifeController$3 */
    public class AnonymousClass3 implements IUIPagePlatformFuncDelegate {
        final /* synthetic */ Bundle val$bundle;

        public AnonymousClass3(Bundle bundle) {
            bundle = bundle;
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void addReportInfo(ViewReportStruct viewReportStruct) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void beginIgnoringInteractionEvents() {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void closeUI(boolean z16) throws JSONException {
            m2.j(FrLifeController.TAG, "liteapp page closeUI", null);
            List listSb = ((i) ((g0) n0.c(g0.class))).sb(bundle.getString("appId"));
            m2.j(FrLifeController.TAG, "liteapp page closeUI appid=%s uuids=%s", bundle.getString("appId"), listSb);
            Iterator it = ((ArrayList) listSb).iterator();
            while (it.hasNext()) {
                Long l16 = (Long) it.next();
                Intent intent = new Intent();
                JSONObject jSONObject = new JSONObject();
                try {
                    jSONObject.put("animated", z16);
                    intent.putExtra(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject.toString());
                    m2.j(FrLifeController.TAG, "liteapp page closeUI closeWindow", null);
                    g0 g0Var = (g0) n0.c(g0.class);
                    long jLongValue = l16.longValue();
                    ((i) g0Var).getClass();
                    LiteAppCenter.closeWindow(jLongValue, intent);
                } catch (JSONException e16) {
                    throw new RuntimeException(e16);
                }
            }
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void endEditing() {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void endIgnoringInteractionEvents() {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public String getTitle() {
            return null;
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void refreshNavigationBar() {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setBackgroundColor(DynamicColor dynamicColor) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setKeyBoardShowCallbackImpl(VoidBoolI32Callback voidBoolI32Callback) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setTitle(String str) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setTopLeftBackBtnCallbackImpl(VoidCallback voidCallback) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setTopRightBtnImage(String str) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setTopRightBtnTitle(String str, String str2) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setTopRightCallbackImpl(VoidCallback voidCallback) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void setWindowSoftInputAdjustMode(AndroidWindowAdjustMode androidWindowAdjustMode) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void startLoading(String str, boolean z16) {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void stopLoading() {
        }

        @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
        public void triggerReport(ReportEvent reportEvent, String str) {
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.FrLifeController$4 */
    /* loaded from: classes10.dex */
    public class AnonymousClass4 implements r {
        final /* synthetic */ IUIPage val$page;

        public AnonymousClass4(IUIPage iUIPage) {
            iUIPage = iUIPage;
        }

        @Override // com.tencent.mm.plugin.lite.r
        public boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
            if ((!str.equals(FrLifeController.HandleControlInfoAction) && !str.equals(FrLifeController.PageNotifyAction)) || !(obj instanceof JSONObject) || iUIPage == null) {
                return true;
            }
            ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
            d.f288290a.b((JSONObject) obj, iTransmitKvDataCreate);
            iUIPage.notify(iTransmitKvDataCreate);
            return true;
        }
    }

    /* renamed from: com.tencent.kinda.framework.widget.base.FrLifeController$5 */
    public class AnonymousClass5 implements f0 {
        public AnonymousClass5() {
        }

        @Override // i40.f0
        public /* bridge */ /* synthetic */ void cancel() {
        }

        @Override // i40.f0
        public void fail() {
            FrLifeController.this.liteAppFragment.onDestroy();
            FrLifeController.this.liteAppFragment = null;
        }

        @Override // i40.f0
        public /* bridge */ /* synthetic */ boolean listenOnCreate() {
            return false;
        }

        @Override // i40.f0
        public /* bridge */ /* synthetic */ void onCreate(long j16) {
        }

        @Override // i40.f0
        public void success() {
        }
    }

    public interface IFrLife {
        void onDestroyView();

        void onPause();

        void onResume();

        void onViewCreate(Bundle bundle);
    }

    public FrLifeController(BaseFrActivity baseFrActivity) {
        this.activity = baseFrActivity;
        FragmentManager.enableDebugLogging(true);
        this.activity.getSupportFragmentManager().addOnBackStackChangedListener(new p1() { // from class: com.tencent.kinda.framework.widget.base.FrLifeController.1
            public AnonymousClass1() {
            }

            @Override // androidx.fragment.app.p1
            public void onBackStackChanged() {
                FragmentManager supportFragmentManager = FrLifeController.this.activity.getSupportFragmentManager();
                m2.j(FrLifeController.TAG, "onBackstackChanged: %s, fragments: %s", Integer.valueOf(supportFragmentManager.getBackStackEntryCount()), supportFragmentManager.getFragments());
            }
        });
        this.mFragmentBackStack = new Stack<>();
    }

    private void checkSwipeBackLayout() {
        if (this.activity.isSupportNavigationSwipeBack()) {
            int size = this.mFragmentBackStack.size();
            m2.j(TAG, "checkSwipeBackLayout %s %s", Integer.valueOf(size), Integer.valueOf(this.activity.getFragmentManager().getBackStackEntryCount()));
            if (size > 1) {
                this.activity.getSwipeBackLayout().setEnableGesture(false);
            } else {
                this.activity.getSwipeBackLayout().setEnableGesture(true);
            }
        }
    }

    public BaseFragment getFragMent(int i16) {
        Stack<BaseFragment> stack = this.mFragmentBackStack;
        if (stack != null && stack.size() != 0) {
            if (i16 < 0) {
                int size = this.mFragmentBackStack.size() + i16;
                if (size < 0 || size >= this.mFragmentBackStack.size()) {
                    return null;
                }
                Stack<BaseFragment> stack2 = this.mFragmentBackStack;
                return stack2.get(stack2.size() + i16);
            }
            if (i16 < this.mFragmentBackStack.size()) {
                return this.mFragmentBackStack.get(i16);
            }
        }
        return null;
    }

    public void setAccessibilityState(boolean z16, int i16) {
        BaseFragment fragMent = getFragMent(i16);
        if (fragMent == null) {
            m2.j(TAG, "fragment is null", null);
            return;
        }
        if (fragMent.getView() == null) {
            m2.j(TAG, "fragment " + fragMent + " getView() is null", null);
            return;
        }
        ViewGroup viewGroup = (ViewGroup) fragMent.getView().findViewById(R.id.kinda_main_container);
        if (viewGroup == null) {
            m2.e(TAG, "fragment " + fragMent + " container is null", null);
            return;
        }
        if (!z16 || fragMent.needBlockAccessibility()) {
            viewGroup.setImportantForAccessibility(4);
        } else {
            viewGroup.setImportantForAccessibility(1);
        }
        fragMent.needBlockAccessibility();
    }

    private void showAllFragment() {
        if (this.mFragmentBackStack != null) {
            StringBuilder sb6 = new StringBuilder("\n");
            for (int size = this.mFragmentBackStack.size(); size > 0; size--) {
                BaseFragment baseFragment = this.mFragmentBackStack.get(size - 1);
                sb6.append(String.format("%s(hide:%s %s %s %s)\n", baseFragment.getReportUrl(), Boolean.valueOf(baseFragment.isHidden()), Boolean.valueOf(baseFragment.isFragmentVisible()), Boolean.valueOf(baseFragment.isVisible()), baseFragment.toString()));
            }
            m2.j(TAG, "fragment stack: %s", sb6.toString());
        }
    }

    private void watchLife(BaseFragment baseFragment) {
        if (baseFragment != null) {
            baseFragment.watchLife(new IFrLife() { // from class: com.tencent.kinda.framework.widget.base.FrLifeController.2
                final /* synthetic */ BaseFragment val$fragment;

                public AnonymousClass2(BaseFragment baseFragment2) {
                    baseFragment = baseFragment2;
                }

                @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
                public void onDestroyView() {
                    m2.j(FrLifeController.TAG, "onDestroyView " + baseFragment, null);
                    if (FrLifeController.this.mFragmentBackStack.search(baseFragment) > 0) {
                        if (FrLifeController.this.getFragMent(-1) == baseFragment) {
                            FrLifeController.this.setAccessibilityState(true, -2);
                        } else {
                            FrLifeController.this.setAccessibilityState(true, -1);
                        }
                    }
                    BaseFragment coveredFragment = baseFragment.getCoveredFragment();
                    if (coveredFragment == null || !coveredFragment.equals(FrLifeController.this.getFragMent(-1))) {
                        return;
                    }
                    m2.j(FrLifeController.TAG, "From onDestroyView, active covered fragment: " + coveredFragment, null);
                    coveredFragment.willActive();
                }

                @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
                public void onPause() {
                }

                @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
                public void onResume() {
                }

                @Override // com.tencent.kinda.framework.widget.base.FrLifeController.IFrLife
                public void onViewCreate(Bundle bundle) {
                    m2.j(FrLifeController.TAG, "onViewCreate " + baseFragment, null);
                    if (!baseFragment.isActive()) {
                        m2.j(FrLifeController.TAG, "From onResume, Active create view fragment: " + baseFragment, null);
                        baseFragment.willActive();
                    }
                    BaseFragment fragMent = FrLifeController.this.getFragMent(-2);
                    if (fragMent != null && (baseFragment instanceof MainFragment) && fragMent.isActive()) {
                        m2.j(FrLifeController.TAG, "From onCreateView, DeActive covered fragment: " + baseFragment, null);
                        fragMent.willDeActive();
                        baseFragment.recordCoveredFragment(fragMent);
                    }
                }
            });
            return;
        }
        Throwable th6 = new Throwable("Watch a null fragment!!");
        boolean z16 = x8.f182599a;
        m2.e(TAG, c4.c(th6), null);
    }

    public boolean addFragment(BaseFragment baseFragment) {
        Stack<BaseFragment> stack = this.mFragmentBackStack;
        if (stack != null && stack.size() > 0) {
            BaseFragment baseFragmentLastElement = this.mFragmentBackStack.lastElement();
            baseFragment.inVisibleOnRecentlyFromLast = baseFragmentLastElement.inVisibleOnRecentlyFromLast || baseFragmentLastElement.inVisibleOnRecently();
        }
        this.fragmentCount++;
        i2 i2VarBeginTransaction = this.activity.getSupportFragmentManager().beginTransaction();
        if (baseFragment instanceof MainFragment) {
            int i16 = baseFragment.enterAnimStyle;
            if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_SLIDE) {
                i2VarBeginTransaction.l(com.tencent.mm.R.anim.ea, com.tencent.mm.R.anim.e6, 0, 0);
            } else if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_POP) {
                i2VarBeginTransaction.l(com.tencent.mm.R.anim.e0, 0, 0, 0);
            }
        }
        i2VarBeginTransaction.h(R.id.fragment_content, baseFragment, null, 1);
        watchLife(baseFragment);
        this.mFragmentBackStack.add(baseFragment);
        i2VarBeginTransaction.e();
        m2.j(TAG, "fragment [" + baseFragment + "] has add! current fragmentCount: " + this.fragmentCount, null);
        showAllFragment();
        if (this.fragmentCount > 1) {
            setAccessibilityState(false, -2);
        }
        return true;
    }

    public void fixOnResume(BaseFragment baseFragment) {
        int iSearch;
        int size;
        if (baseFragment != null && (iSearch = this.mFragmentBackStack.search(baseFragment)) > 0 && iSearch <= this.mFragmentBackStack.size() && (this.mFragmentBackStack.size() - iSearch) - 1 >= 0) {
            for (size = (this.mFragmentBackStack.size() - iSearch) - 1; size >= 0; size--) {
                BaseFragment baseFragment2 = this.mFragmentBackStack.get(size);
                if (baseFragment2 != null && !baseFragment2.isHidden()) {
                    m2.j(TAG, "fixOnResume:%s", baseFragment2);
                    baseFragment2.onFragmentOnResume();
                }
            }
        }
    }

    public BaseFragment getCurrent() {
        return BaseFrActivity.topShowFragmentOf(getFragmentList());
    }

    public List<Fragment> getFragmentList() {
        return this.mFragmentBackStack == null ? new ArrayList() : new ArrayList(this.mFragmentBackStack);
    }

    public int getFragmentListSize() {
        m2.j(TAG, "getFragmentListSize: %d", Integer.valueOf(this.fragmentCount));
        return this.fragmentCount;
    }

    public boolean hasOpenH5OrTinyApp() {
        m2.j(TAG, "hasOpenH5OrTinyApp, webviewCount: %d, tinyappCount: %d", Integer.valueOf(this.webviewCount), Integer.valueOf(this.tinyappCount));
        return this.webviewCount > 0 || this.tinyappCount > 0 || this.liteAppCount > 0;
    }

    public void onActivityDestroy() {
        this.mFragmentBackStack.clear();
    }

    public boolean popFragment(BaseFragment baseFragment) {
        m2.j(TAG, "popFragment, fragmentCount: %d, isStateSaved: %b", Integer.valueOf(this.fragmentCount), Boolean.valueOf(this.activity.getSupportFragmentManager().isStateSaved()));
        if (this.fragmentCount > 1 && !this.activity.getSupportFragmentManager().isStateSaved()) {
            if (baseFragment == null) {
                baseFragment = BaseFrActivity.topShowFragmentOf(getFragmentList());
            }
            removeModal(baseFragment);
            m2.j(TAG, "popFragment to remove, fragmentCount: %d", Integer.valueOf(this.fragmentCount));
            showAllFragment();
            return this.fragmentCount > 0;
        }
        m2.j(TAG, "NO popFragment before return, fragmentCount: %d", Integer.valueOf(this.fragmentCount));
        showAllFragment();
        if (this.fragmentCount == 1) {
            if (baseFragment == null) {
                baseFragment = BaseFrActivity.topShowFragmentOf(getFragmentList());
            }
            if (baseFragment != null) {
                int i16 = baseFragment.enterAnimStyle;
                if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_SLIDE) {
                    this.activity.getIntent().putExtra(ConstantsKinda.INTENT_EXIT_ANIMATION, com.tencent.mm.R.anim.ed);
                } else if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_POP) {
                    this.activity.getIntent().putExtra(ConstantsKinda.INTENT_EXIT_ANIMATION, com.tencent.mm.R.anim.e1);
                }
            }
        }
        return false;
    }

    public boolean processCallback(int i16) {
        MainFragment mainFragment;
        MainFragment mainFragment2;
        MainFragment mainFragment3;
        if (i16 == 2 && this.webviewCount > 0 && (mainFragment3 = this.webViewFragment) != null) {
            mainFragment3.onDestroy();
            this.webViewFragment = null;
            this.webviewCount--;
            return true;
        }
        if (i16 == 3 && this.tinyappCount > 0 && (mainFragment2 = this.tinyAppFragment) != null && this.needTinyCallback) {
            mainFragment2.onDestroy();
            this.tinyAppFragment = null;
            this.tinyappCount--;
            return true;
        }
        if (i16 != 11 || this.liteAppCount <= 0 || (mainFragment = this.liteAppFragment) == null) {
            return false;
        }
        mainFragment.onDestroy();
        this.liteAppFragment = null;
        this.liteAppCount--;
        return true;
    }

    public boolean removeModal(BaseFragment baseFragment) {
        if (this.fragmentCount > 0) {
            if (baseFragment.isActive()) {
                baseFragment.willDeActive();
            }
            this.fragmentCount--;
            baseFragment.setWillBeRemoved(true);
            i2 i2VarBeginTransaction = this.activity.getSupportFragmentManager().beginTransaction();
            if (baseFragment instanceof MainFragment) {
                int i16 = baseFragment.enterAnimStyle;
                if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_SLIDE) {
                    i2VarBeginTransaction.l(com.tencent.mm.R.anim.ea, com.tencent.mm.R.anim.ed, 0, 0);
                } else if (i16 == ConstantsKinda.ENTER_ANIMATE_STYLE_POP) {
                    i2VarBeginTransaction.l(0, com.tencent.mm.R.anim.e1, 0, 0);
                }
            }
            i2VarBeginTransaction.j(baseFragment);
            i2VarBeginTransaction.e();
            this.mFragmentBackStack.remove(baseFragment);
            setAccessibilityState(true, -1);
        }
        m2.j(TAG, "removeModal [%s] before return, fragmentCount: %d", baseFragment, Integer.valueOf(this.fragmentCount));
        return this.fragmentCount > 0;
    }

    public void setTinyCallbackTag(boolean z16) {
        this.needTinyCallback = z16;
    }

    public void startLiteAppUIPage(Bundle bundle, MainFragment mainFragment) {
        bundle.putInt("requestCode", 11);
        this.liteAppFragment = mainFragment;
        this.liteAppCount++;
        s sVar = new s();
        IUIPage page = mainFragment.getPage();
        page.setPlatformFuncDelegate(new IUIPagePlatformFuncDelegate() { // from class: com.tencent.kinda.framework.widget.base.FrLifeController.3
            final /* synthetic */ Bundle val$bundle;

            public AnonymousClass3(Bundle bundle2) {
                bundle = bundle2;
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void addReportInfo(ViewReportStruct viewReportStruct) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void beginIgnoringInteractionEvents() {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void closeUI(boolean z16) throws JSONException {
                m2.j(FrLifeController.TAG, "liteapp page closeUI", null);
                List listSb = ((i) ((g0) n0.c(g0.class))).sb(bundle.getString("appId"));
                m2.j(FrLifeController.TAG, "liteapp page closeUI appid=%s uuids=%s", bundle.getString("appId"), listSb);
                Iterator it = ((ArrayList) listSb).iterator();
                while (it.hasNext()) {
                    Long l16 = (Long) it.next();
                    Intent intent = new Intent();
                    JSONObject jSONObject = new JSONObject();
                    try {
                        jSONObject.put("animated", z16);
                        intent.putExtra(WxaLiteAppInfo.KEY_EXTRA_DATA, jSONObject.toString());
                        m2.j(FrLifeController.TAG, "liteapp page closeUI closeWindow", null);
                        g0 g0Var = (g0) n0.c(g0.class);
                        long jLongValue = l16.longValue();
                        ((i) g0Var).getClass();
                        LiteAppCenter.closeWindow(jLongValue, intent);
                    } catch (JSONException e16) {
                        throw new RuntimeException(e16);
                    }
                }
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void endEditing() {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void endIgnoringInteractionEvents() {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public String getTitle() {
                return null;
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void refreshNavigationBar() {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setBackgroundColor(DynamicColor dynamicColor) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setKeyBoardShowCallbackImpl(VoidBoolI32Callback voidBoolI32Callback) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setTitle(String str) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setTopLeftBackBtnCallbackImpl(VoidCallback voidCallback) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setTopRightBtnImage(String str) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setTopRightBtnTitle(String str, String str2) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setTopRightCallbackImpl(VoidCallback voidCallback) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void setWindowSoftInputAdjustMode(AndroidWindowAdjustMode androidWindowAdjustMode) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void startLoading(String str, boolean z16) {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void stopLoading() {
            }

            @Override // com.tencent.kinda.gen.IUIPagePlatformFuncDelegate
            public void triggerReport(ReportEvent reportEvent, String str) {
            }
        });
        sVar.f135536d = new r() { // from class: com.tencent.kinda.framework.widget.base.FrLifeController.4
            final /* synthetic */ IUIPage val$page;

            public AnonymousClass4(IUIPage page2) {
                iUIPage = page2;
            }

            @Override // com.tencent.mm.plugin.lite.r
            public boolean onDispatch(long j16, String str, Object obj, int i16) throws JSONException {
                if ((!str.equals(FrLifeController.HandleControlInfoAction) && !str.equals(FrLifeController.PageNotifyAction)) || !(obj instanceof JSONObject) || iUIPage == null) {
                    return true;
                }
                ITransmitKvData iTransmitKvDataCreate = ITransmitKvData.create();
                d.f288290a.b((JSONObject) obj, iTransmitKvDataCreate);
                iUIPage.notify(iTransmitKvDataCreate);
                return true;
            }
        };
        ((i) ((g0) n0.c(g0.class))).Zd(this.activity, bundle2, true, false, sVar, new f0() { // from class: com.tencent.kinda.framework.widget.base.FrLifeController.5
            public AnonymousClass5() {
            }

            @Override // i40.f0
            public /* bridge */ /* synthetic */ void cancel() {
            }

            @Override // i40.f0
            public void fail() {
                FrLifeController.this.liteAppFragment.onDestroy();
                FrLifeController.this.liteAppFragment = null;
            }

            @Override // i40.f0
            public /* bridge */ /* synthetic */ boolean listenOnCreate() {
                return false;
            }

            @Override // i40.f0
            public /* bridge */ /* synthetic */ void onCreate(long j16) {
            }

            @Override // i40.f0
            public void success() {
            }
        });
    }

    public void startTinyAppUIPage(Bundle bundle, MainFragment mainFragment) {
        String string = bundle.getString(ConstantsKinda.INTENT_TINYAPP_USERNAME, "");
        String string2 = bundle.getString(ConstantsKinda.INTENT_TINYAPP_PATH, "");
        String string3 = bundle.getString(ConstantsKinda.INTENT_TINYAPP_VERSION, "");
        int i16 = bundle.getInt(ConstantsKinda.INTENT_TINYAPP_TYPE, 0);
        int i17 = bundle.getInt(ConstantsKinda.INTENT_TINYAPP_SCENE, 0);
        boolean z16 = bundle.getBoolean(ConstantsKinda.INTENT_TINYAPP_TRANSPARENT, false);
        mainFragment.isTinyApp = true;
        mainFragment.tinyAppUserName = string;
        mainFragment.initPagePlatformDelegate();
        w0 w0Var = new w0();
        w0Var.f275950a = string;
        boolean z17 = x8.f182599a;
        w0Var.f275960f = string2 != null ? string2 : "";
        if (z16) {
            m2.j(TAG, "use transparent mode", null);
            w0Var.H = f3.TRANSPARENT;
            e3 e3Var = e3.DISABLED;
            w0Var.R = e3Var;
            w0Var.S = e3Var;
            if (((oc) ((b5) n0.c(b5.class))).ma()) {
                m2.j(TAG, "current device has issue on transparent mode.", null);
                try {
                    View decorView = this.activity.getWindow().getDecorView();
                    Bitmap bitmapD = g.d(decorView, decorView.getWidth(), decorView.getHeight(), false, Bitmap.Config.RGB_565);
                    if (bitmapD != null) {
                        m2.j(TAG, "snap show ok, try save.", null);
                        String str = q7.b("wallet_temp") + "/image/tiny_app_transparent_mode_snapshot";
                        if (w6.k(str)) {
                            w6.h(str);
                        }
                        x.z0(bitmapD, 100, Bitmap.CompressFormat.JPEG, str, true);
                        m2.j(TAG, "snap shot path:".concat(str), null);
                        w0Var.I = str;
                    }
                } catch (Throwable th6) {
                    m2.n(TAG, th6, "getSnapShot err", new Object[0]);
                }
            }
        }
        if (i17 == 0) {
            w0Var.f275967k = 1034;
        } else {
            w0Var.f275967k = i17;
        }
        if (i16 == 0) {
            w0Var.f275954c = 0;
        } else {
            w0Var.f275954c = 2;
        }
        int iO = x8.O(string3, 0);
        if (iO > 0) {
            w0Var.f275956d = iO;
        }
        w0Var.f275973q = 3;
        ((oc) ((b5) n0.c(b5.class))).Ia(this.activity, w0Var);
        this.tinyAppFragment = mainFragment;
        this.tinyappCount++;
        if (this.fragmentCount != 0) {
            this.needTinyCallback = true;
        } else {
            m2.j(TAG, "only tinyApp,dont need TinyCallback", null);
            this.needTinyCallback = false;
        }
    }

    public void startWebViewUIPage(Bundle bundle, MainFragment mainFragment) {
        String string = bundle.getString(ConstantsKinda.INTENT_WEBVIEW_URL, "");
        String str = kc.a() + "_fromKinda";
        mainFragment.isWebUI = true;
        mainFragment.webRawUrl = string;
        mainFragment.webFromKindaId = str;
        mainFragment.initPagePlatformDelegate();
        m2.j(TAG, "jumpToH5\uff0c fromKindaId is %s", str);
        BaseFrActivity baseFrActivity = this.activity;
        Pattern pattern = r1.f200865a;
        Intent intent = new Intent();
        intent.putExtra("rawUrl", string);
        intent.putExtra("showShare", true);
        intent.putExtra("allow_mix_content_mode", false);
        if (!x8.K0(str)) {
            intent.putExtra("kFromKindaId", str);
        }
        boolean zNa = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_kinda_web_new_task, false);
        boolean zNa2 = ((e) ((e0) n0.c(e0.class))).Na(c0.clicfg_kinda_web_default_new_task, false);
        boolean z16 = !x8.K0(string) && string.contains("userroll/readtemplate");
        boolean z17 = !x8.K0(string) && string.contains("lingqiantong/lqtweb/trade");
        boolean zC = eo.e0.c();
        m2.j("MicroMsg.WalletBaseUtil ", "[jumpToH5FromKinda] closeSwitch\uff1a%s , closeDefaultSwitch: %s, isHuawei: %s", Boolean.valueOf(zNa), Boolean.valueOf(zNa2), Boolean.valueOf(zC));
        m2.j("MicroMsg.WalletBaseUtil ", "[jumpToH5FromKinda] isPayBill: %s, isLQTBill: %s, url\uff1a%s", Boolean.valueOf(z16), Boolean.valueOf(z17), string);
        if (!zNa) {
            try {
                boolean z18 = Settings.Global.getInt(baseFrActivity.getContentResolver(), "always_finish_activities") != 0;
                m2.j("MicroMsg.WalletBaseUtil ", "[jumpToH5FromKinda] settingSwitch: %s", Boolean.valueOf(z18));
                if (z18) {
                    m2.j("MicroMsg.WalletBaseUtil ", "[jumpToH5FromKinda] do add new task flag.", null);
                    intent.addFlags(268435456);
                }
            } catch (Throwable th6) {
                m2.n("MicroMsg.WalletBaseUtil ", th6, "[jumpToH5FromKinda] check SettingSwitch fail", new Object[0]);
                if (zC && !zNa2 && (z16 || z17)) {
                    m2.j("MicroMsg.WalletBaseUtil ", "[jumpToH5FromKinda] default case\uff1ado add new task flag.", null);
                    intent.addFlags(268435456);
                }
            }
        }
        l.n(baseFrActivity, "webview", "com.tencent.mm.plugin.webview.ui.tools.WebViewUI", intent, 2);
        this.webViewFragment = mainFragment;
        this.webviewCount++;
    }
}
