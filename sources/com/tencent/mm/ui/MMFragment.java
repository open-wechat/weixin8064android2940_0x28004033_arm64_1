package com.tencent.mm.ui;

import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import android.view.GestureDetector;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.InputMethodManager;
import androidx.appcompat.app.AppCompatActivity;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import com.tencent.mm.R;
import com.tencent.mm.ui.widget.SwipeBackLayout;
import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Locale;

/* loaded from: classes12.dex */
public abstract class MMFragment extends FragmentActivitySupport implements o15.b, View.OnAttachStateChangeListener {
    protected static final int DEFAULT_TOAST_TIME = 3000;
    public static final String FLAG_OVERRIDE_ENTER_ANIMATION = "MMActivity.OverrideEnterAnimation";
    public static final String FLAG_OVERRIDE_EXIT_ANIMATION = "MMActivity.OverrideExitAnimation";
    private static final String TAG = "MicroMsg.MMFragment";
    private static final String TAG2 = "MicroMsg.INIT";
    private boolean bounceEnable;
    String className;
    protected y9 mController;
    private boolean mCurVisible;
    private o15.b mListener;
    protected AppCompatActivity mParent;
    private MMFragment mParentFragment;
    private boolean mParentVisible;
    private SwipeBackLayout mSwipeBackLayout;

    public MMFragment() {
        this.mController = new kc(this);
        this.bounceEnable = true;
        this.mParentVisible = false;
        this.mCurVisible = false;
    }

    public static Locale initLanguage(Context context) {
        return y9.R(context);
    }

    public final void N(boolean z16, boolean z17) {
        if (z16 == this.mCurVisible) {
            return;
        }
        MMFragment mMFragment = this.mParentFragment;
        boolean zIsFragmentVisible = mMFragment == null ? this.mParentVisible : mMFragment.isFragmentVisible();
        boolean zIsVisible = super.isVisible();
        boolean userVisibleHint = getUserVisibleHint();
        boolean z18 = zIsFragmentVisible && zIsVisible && userVisibleHint && !z17;
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "[filterAndNotifyVisibility] visible = %s parent = %s, super = %s, hint = %s name:%s", Boolean.valueOf(z18), Boolean.valueOf(zIsFragmentVisible), Boolean.valueOf(zIsVisible), Boolean.valueOf(userVisibleHint), getClass().getName());
        if (z18 != this.mCurVisible) {
            this.mCurVisible = z18;
            onVisibilityChanged(z18);
        }
    }

    public void activateBroadcast(boolean z16) {
        this.mController.e(z16);
    }

    public void addDialog(Dialog dialog) {
        y9 y9Var = this.mController;
        if (dialog == null) {
            y9Var.getClass();
            return;
        }
        if (y9Var.E == null) {
            y9Var.E = new ArrayList();
        }
        y9Var.E.add(dialog);
    }

    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.i(i16, i17, "", false, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void addSearchMenu(boolean z16, com.tencent.mm.ui.tools.k7 k7Var) {
        this.mController.j(z16, k7Var);
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, null, xa.NORMAL);
    }

    public boolean callBackMenu() {
        return this.mController.k();
    }

    public void dealContentView(View view) {
    }

    public void enableBackMenu(boolean z16) {
        y9 y9Var = this.mController;
        wa waVar = y9Var.B;
        if (waVar == null || waVar.f197813f == z16) {
            return;
        }
        waVar.f197813f = z16;
        y9Var.N0();
    }

    public void enableOptionMenu(boolean z16) {
        this.mController.p(true, -1, z16);
    }

    public wa findMenuInfo(int i16) {
        return this.mController.F(i16);
    }

    public void finish() {
        if (this.isCurrentActivity) {
            if (thisActivity() != null) {
                thisActivity().finish();
            }
        } else if (thisActivity() != null) {
            thisActivity().getSupportFragmentManager().popBackStack();
        }
        int intExtra = thisActivity().getIntent().getIntExtra(FLAG_OVERRIDE_ENTER_ANIMATION, -1);
        int intExtra2 = thisActivity().getIntent().getIntExtra("MMActivity.OverrideExitAnimation", -1);
        if (intExtra != -1) {
            getContext().overridePendingTransition(intExtra, intExtra2);
        }
    }

    public void fullScreenNoTitleBar(boolean z16) {
        this.mController.t(z16);
    }

    public void fullScreenWithTitleBar(boolean z16) {
        y9 y9Var = this.mController;
        if (z16) {
            y9Var.f199259s.getWindow().setFlags(1024, 1024);
        } else {
            y9Var.f199259s.getWindow().clearFlags(1024);
        }
    }

    public View getBodyView() {
        return this.mController.f199225b;
    }

    public p55.j getBounceView() {
        return this.mController.f199263u;
    }

    public final View getContentView() {
        return this.mController.w();
    }

    public y9 getController() {
        return this.mController;
    }

    public int getCustomBounceId() {
        return -1;
    }

    public int getForceOrientation() {
        return this.mController.A();
    }

    public ot4.b getIdentityString() {
        return new ot4.b("");
    }

    public boolean getLandscapeMode() {
        return this.mController.f199265w;
    }

    public abstract int getLayoutId();

    public View getLayoutView() {
        return null;
    }

    public Resources getMMResources() {
        return thisActivity().getResources();
    }

    public String getMMString(int i16) {
        return thisActivity().getString(i16);
    }

    public CharSequence getMMTitle() {
        return this.mController.E();
    }

    public int getStreamMaxVolume(int i16) {
        return this.mController.f199237h.getStreamMaxVolume(i16);
    }

    public int getStreamVolume(int i16) {
        return this.mController.f199237h.getStreamVolume(i16);
    }

    public SwipeBackLayout getSwipeBackLayout() {
        return this.mSwipeBackLayout;
    }

    public int getTitleLocation() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return 0;
        }
        return bVar.l();
    }

    public void hideTitleView() {
        this.mController.K();
    }

    public boolean hideVKB() {
        return this.mController.L();
    }

    public boolean interceptSupportInvalidateOptionsMenu() {
        if (!this.mController.T()) {
            return false;
        }
        this.mController.N0();
        return true;
    }

    public boolean isActionbarMenuUseOriginalSys() {
        return false;
    }

    public boolean isFragmentVisible() {
        return this.mCurVisible;
    }

    public boolean isLayoutInDecorView() {
        return false;
    }

    public boolean isScreenEnable() {
        return this.mController.f199239i;
    }

    public boolean isSupportCustomActionBar() {
        return isSupportNavigationSwipeBack();
    }

    public final boolean isSupportNavigationSwipeBack() {
        if (tw4.f.e() && p002do.a.a()) {
            return supportNavigationSwipeBack();
        }
        return false;
    }

    public boolean isTitleShowing() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return false;
        }
        return bVar.q();
    }

    public int keyboardState() {
        return this.mController.f199244k0;
    }

    public boolean needShowIdcError() {
        return true;
    }

    public boolean noActionBar() {
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void onAttach(Context context) {
        super.onAttach(context);
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onAttach", null);
        Fragment parentFragment = getParentFragment();
        if (parentFragment != null && (parentFragment instanceof MMFragment)) {
            MMFragment mMFragment = (MMFragment) parentFragment;
            this.mParentFragment = mMFragment;
            mMFragment.setOnVisibilityChangedListener(this);
        }
        N(true, false);
    }

    public void onCancelDrag() {
    }

    @Override // com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.mController.f0(thisActivity().getBaseContext(), (AppCompatActivity) thisActivity());
        this.mController.F0(thisActivity().getResources().getColor(R.color.b));
        y9 y9Var = this.mController;
        boolean z16 = this.bounceEnable;
        y9Var.f199264v = z16;
        p55.j jVar = y9Var.f199263u;
        if (jVar != null) {
            jVar.setBounceEnabled(z16);
        }
    }

    public void onCreateBeforeSetContentView() {
    }

    @Override // androidx.fragment.app.Fragment
    public void onCreateOptionsMenu(Menu menu, MenuInflater menuInflater) {
        if (this.mController.h0(menu)) {
            return;
        }
        super.onCreateOptionsMenu(menu, menuInflater);
    }

    @Override // androidx.fragment.app.Fragment
    public View onCreateView(LayoutInflater layoutInflater, ViewGroup viewGroup, Bundle bundle) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "onCreateView", null);
        setHasOptionsMenu(true);
        View contentView = getContentView();
        if (!isSupportNavigationSwipeBack()) {
            return contentView;
        }
        View contentView2 = getContentView();
        ViewGroup viewGroup2 = (ViewGroup) contentView2.getParent();
        if (viewGroup2 != null) {
            this.mSwipeBackLayout = (SwipeBackLayout) LayoutInflater.from(thisActivity()).inflate(R.layout.cxh, viewGroup2, false);
            viewGroup2.removeView(contentView2);
            viewGroup2.addView(this.mSwipeBackLayout);
        } else {
            this.mSwipeBackLayout = (SwipeBackLayout) LayoutInflater.from(thisActivity()).inflate(R.layout.cxh, (ViewGroup) null);
        }
        this.mSwipeBackLayout.addView(contentView2);
        this.mSwipeBackLayout.setContentView(contentView2);
        this.mSwipeBackLayout.d(true);
        this.mSwipeBackLayout.setAutoResetToNoTranslucent(false);
        this.mSwipeBackLayout.setSwipeGestureDelegate(new lc(this));
        return this.mSwipeBackLayout;
    }

    @Override // com.tencent.mm.ui.FragmentActivitySupport, com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroy() {
        super.onDestroy();
        y9 y9Var = this.mController;
        FragmentActivity activity = getActivity();
        y9Var.f199238h0.dead();
        y9Var.I();
        mt4.a.b(activity);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onDestroyView() {
        super.onDestroyView();
        getView().removeOnAttachStateChangeListener(this);
    }

    @Override // androidx.fragment.app.Fragment
    public void onDetach() {
        MMFragment mMFragment = this.mParentFragment;
        if (mMFragment != null) {
            mMFragment.setOnVisibilityChangedListener(null);
        }
        super.onDetach();
        N(false, false);
        this.mParentFragment = null;
    }

    public void onDragBegin() {
    }

    @Override // o15.b
    public void onFragmentVisibilityChanged(boolean z16) {
        N(z16, false);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onHiddenChanged(boolean z16) {
        super.onHiddenChanged(z16);
        N(!z16, z16);
    }

    public boolean onKeyDown(int i16, KeyEvent keyEvent) {
        if (this.mController.i0(i16, keyEvent)) {
            return true;
        }
        if (keyEvent.getKeyCode() == 4 && keyEvent.getAction() == 0) {
            finish();
            return true;
        }
        if (i16 == 82 && keyEvent.getAction() == 1) {
            return onKeyUp(i16, keyEvent);
        }
        return false;
    }

    public boolean onKeyUp(int i16, KeyEvent keyEvent) {
        boolean z16;
        y9 y9Var = this.mController;
        y9Var.getClass();
        if (i16 == 82 && keyEvent.getAction() == 1) {
            wa waVar = y9Var.f199246l0;
            if (waVar != null && waVar.f197813f) {
                y9Var.l(y9Var.f199248m0, waVar);
            }
            z16 = true;
        } else {
            z16 = false;
        }
        return z16;
    }

    public void onKeyboardStateChanged() {
    }

    @Override // androidx.fragment.app.Fragment
    public boolean onOptionsItemSelected(MenuItem menuItem) {
        return this.mController.k0(menuItem);
    }

    public void onParentVisibilityChanged(boolean z16) {
        this.mParentVisible = z16;
        N(z16, false);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onPause() {
        System.currentTimeMillis();
        mj.a(2, this.className);
        super.onPause();
        y9 y9Var = this.mController;
        y9Var.e(false);
        y9Var.f199238h0.dead();
        System.currentTimeMillis();
        onParentVisibilityChanged(false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onPrepareOptionsMenu(Menu menu) {
        this.mController.l0(menu);
        super.onPrepareOptionsMenu(menu);
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void onResume() {
        System.currentTimeMillis();
        mj.a(1, this.className);
        super.onResume();
        System.currentTimeMillis();
        this.mController.m0();
        System.currentTimeMillis();
        onParentVisibilityChanged(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStart() {
        y9 y9Var = this.mController;
        if (y9Var.A() == -1) {
            y9Var.f199265w = y9Var.f199261t.getSharedPreferences(com.tencent.mm.sdk.platformtools.a3.e(), 0).getBoolean("settings_landscape_mode", false);
            boolean booleanExtra = y9Var.f199259s.getIntent().getBooleanExtra("KEY_SUPPORT_ORIENTATION", false);
            if (y9Var.f199265w || booleanExtra) {
                y9Var.f199259s.setRequestedOrientation(-1);
            } else {
                y9Var.f199259s.setRequestedOrientation(1);
            }
        } else {
            y9Var.f199259s.setRequestedOrientation(y9Var.A());
        }
        super.onStart();
        onParentVisibilityChanged(true);
    }

    @Override // androidx.fragment.app.Fragment
    public void onStop() {
        super.onStop();
        onParentVisibilityChanged(false);
    }

    public void onSwipeBack() {
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewAttachedToWindow(View view) {
        N(true, false);
    }

    @Override // androidx.fragment.app.Fragment
    public void onViewCreated(View view, Bundle bundle) {
        getView().addOnAttachStateChangeListener(this);
    }

    @Override // android.view.View.OnAttachStateChangeListener
    public void onViewDetachedFromWindow(View view) {
        N(false, false);
    }

    public void onVisibilityChanged(boolean z16) {
        o15.b bVar = this.mListener;
        if (bVar != null) {
            bVar.onFragmentVisibilityChanged(z16);
        }
        Bundle arguments = getArguments();
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "[onVisibilityChanged] visible:%s name:%s id:%s", Boolean.valueOf(z16), getClass().getName(), Integer.valueOf((arguments == null || !arguments.containsKey(getClass().getName())) ? -1 : arguments.getInt(getClass().getName())));
    }

    public void removeAllOptionMenu() {
        y9 y9Var = this.mController;
        LinkedList linkedList = y9Var.C;
        if (linkedList.isEmpty()) {
            return;
        }
        linkedList.clear();
        y9Var.N0();
    }

    public boolean removeOptionMenu(int i16) {
        return this.mController.o0(i16);
    }

    public void setActivityController(y9 y9Var) {
        if (y9Var != null) {
            this.mController = y9Var;
        }
    }

    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.t0(onMenuItemClickListener, 0);
    }

    public void setBackGroundColorResource(int i16) {
        this.mController.v0(i16);
    }

    public final void setBodyView(int i16) {
        this.mController.w0(i16);
    }

    public void setBounceEnabled(boolean z16) {
        this.bounceEnable = z16;
        y9 y9Var = this.mController;
        y9Var.f199264v = z16;
        p55.j jVar = y9Var.f199263u;
        if (jVar != null) {
            jVar.setBounceEnabled(z16);
        }
    }

    public void setMMNormalView() {
        y9 y9Var = this.mController;
        if (y9Var.f199261t != null) {
            y9Var.O(y9Var.f199259s);
        }
    }

    public void setMMSubTitle(String str) {
        this.mController.B0(str);
    }

    public void setMMSubTitleColor(int i16) {
    }

    public void setMMTitle(String str) {
        this.mController.D0(str);
    }

    public void setOnVisibilityChangedListener(o15.b bVar) {
        this.mListener = bVar;
    }

    public void setParent(AppCompatActivity appCompatActivity) {
        this.mParent = appCompatActivity;
    }

    @Deprecated
    public void setRedDotVisibilty(int i16) {
    }

    public void setScreenEnable(boolean z16) {
        this.mController.G0(z16);
    }

    public void setTitleBarDoubleClickListener(Runnable runnable) {
        y9 y9Var = this.mController;
        androidx.appcompat.app.b bVar = y9Var.F;
        if (bVar == null || runnable == null) {
            return;
        }
        bVar.j().setOnClickListener(new ga(y9Var, runnable));
    }

    @Deprecated
    public void setTitleClickAction(GestureDetector.SimpleOnGestureListener simpleOnGestureListener) {
    }

    public void setTitleLogo(int i16, int i17) {
        this.mController.I0(i16, i17);
    }

    public void setTitleMuteIconVisibility(int i16) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        y9Var.f199255q = i16 == 0;
        y9Var.Y0();
    }

    public void setTitlePhoneIconVisibility(int i16) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        y9Var.f199257r = i16 == 0;
        y9Var.Y0();
    }

    public void setTitleVisibility(int i16) {
        this.mController.J0(i16);
    }

    @Deprecated
    public void setToTop(View.OnClickListener onClickListener) {
    }

    @Override // com.tencent.mm.hellhoundlib.fragments.HellAndroidXFragment, androidx.fragment.app.Fragment
    public void setUserVisibleHint(boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j(TAG, "[setUserVisibleHint] isVisibleToUser:%s name:%s", Boolean.valueOf(z16), getClass().getName());
        super.setUserVisibleHint(z16);
        N(z16, false);
    }

    public void showHomeBtn(boolean z16) {
        this.mController.K0(z16);
    }

    public void showOptionMenu(boolean z16) {
        this.mController.L0(true, -1, z16);
    }

    public void showTitleView() {
        androidx.appcompat.app.b bVar = this.mController.F;
        if (bVar == null) {
            return;
        }
        bVar.L();
    }

    public void showVKB() {
        y9.M0(this.mController.f199259s);
    }

    @Override // com.tencent.mm.ui.FragmentActivitySupport, androidx.fragment.app.Fragment
    public void startActivity(Intent intent) {
        startActivityReal(intent);
    }

    public void startActivityReal(Intent intent) {
        super.startActivity(intent);
    }

    public boolean supportNavigationSwipeBack() {
        return true;
    }

    @Override // com.tencent.mm.ui.FragmentActivitySupport
    public FragmentActivity thisActivity() {
        return this.mController.x() != null ? this.mController.x() : super.getActivity();
    }

    public Resources thisResources() {
        FragmentActivity activity = super.getActivity();
        return activity == null ? com.tencent.mm.sdk.platformtools.a3.f181960a.getResources() : activity.getResources();
    }

    public void updateDescription(String str) {
        this.mController.R0(str);
    }

    public void updateOptionMenu(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        updateOptionMenu(i16, i17, i18, false, onMenuItemClickListener);
    }

    public void updateOptionMenuIcon(int i16, int i17) {
        this.mController.T0(i16, i17);
    }

    public void updateOptionMenuListener(int i16, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        wa waVarF = this.mController.F(i16);
        if (waVarF != null) {
            waVarF.f197821n = onMenuItemClickListener;
            waVarF.f197822o = onLongClickListener;
        }
    }

    public void updateOptionMenuRedDot(int i16, boolean z16) {
        this.mController.U0(i16, z16);
    }

    public void updateOptionMenuText(int i16, String str) {
        this.mController.V0(i16, str);
    }

    @Override // androidx.fragment.app.Fragment
    public final Activity getContext() {
        return this.mController.x();
    }

    public String getMMString(int i16, Object... objArr) {
        return thisActivity().getString(i16, objArr);
    }

    public boolean hideVKB(View view) {
        return this.mController.N(view);
    }

    public void setBackBtn(MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i16) {
        this.mController.t0(onMenuItemClickListener, i16);
    }

    public void setMMSubTitle(int i16) {
        this.mController.A0(i16);
    }

    public void setMMTitle(int i16) {
        y9 y9Var = this.mController;
        y9Var.D0(y9Var.f199261t.getString(i16));
    }

    public void updateOptionMenu(int i16, int i17, int i18, boolean z16, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        y9 y9Var = this.mController;
        y9Var.V0(i16, y9Var.x().getString(i17));
        this.mController.T0(i16, i18);
        wa waVarF = this.mController.F(i16);
        if (waVarF != null) {
            waVarF.f197821n = onMenuItemClickListener;
            waVarF.f197822o = null;
        }
        this.mController.U0(i16, z16);
        y9 y9Var2 = this.mController;
        wa waVarF2 = y9Var2.F(i16);
        y9Var2.p0(waVarF2.f197808a);
        y9Var2.C.add(waVarF2);
        y9Var2.N0();
    }

    public void enableOptionMenu(int i16, boolean z16) {
        this.mController.p(false, i16, z16);
    }

    public void showOptionMenu(int i16, boolean z16) {
        this.mController.L0(false, i16, z16);
    }

    public static void showVKB(Activity activity) {
        View currentFocus;
        InputMethodManager inputMethodManager = (InputMethodManager) activity.getSystemService("input_method");
        if (inputMethodManager == null || (currentFocus = activity.getCurrentFocus()) == null || currentFocus.getWindowToken() == null) {
            return;
        }
        inputMethodManager.toggleSoftInput(0, 2);
    }

    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i18) {
        y9 y9Var = this.mController;
        y9Var.getClass();
        xa xaVar = xa.NORMAL;
        wa waVar = new wa();
        waVar.f197808a = i16;
        waVar.f197810c = i18;
        waVar.f197809b = i17;
        waVar.f197815h = "";
        waVar.f197821n = onMenuItemClickListener;
        waVar.f197822o = null;
        waVar.f197819l = xaVar;
        waVar.f197820m = false;
        if ((i17 == R.drawable.ap2 || i17 == R.raw.icons_outlined_more || i17 == R.raw.actionbar_icon_dark_more) && com.tencent.mm.sdk.platformtools.x8.K0("")) {
            waVar.f197815h = y9Var.f199261t.getString(R.string.w_);
        }
        y9Var.p0(waVar.f197808a);
        y9Var.C.add(waVar);
        y9Var.N0();
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }

    public MMFragment(boolean z16) {
        super(z16);
        this.mController = new kc(this);
        this.bounceEnable = true;
        this.mParentVisible = false;
        this.mCurVisible = false;
    }

    public void addTextOptionMenu(int i16, String str, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener, xa xaVar) {
        this.mController.i(i16, 0, str, false, onMenuItemClickListener, onLongClickListener, xaVar);
    }

    public void updateOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener, int i18) {
        this.mController.T0(i16, i17);
        wa waVarF = this.mController.F(i16);
        if (waVarF != null) {
            waVarF.f197821n = onMenuItemClickListener;
            waVarF.f197822o = null;
        }
        y9 y9Var = this.mController;
        wa waVarF2 = y9Var.F(i16);
        if (waVarF2 != null && (waVarF2.f197809b != i17 || waVarF2.f197810c != i18)) {
            waVarF2.f197809b = i17;
            waVarF2.f197810c = i18;
            waVarF2.f197811d = true;
            y9Var.N0();
        }
        y9 y9Var2 = this.mController;
        wa waVarF3 = y9Var2.F(i16);
        y9Var2.p0(waVarF3.f197808a);
        y9Var2.C.add(waVarF3);
        y9Var2.N0();
    }

    public void addIconOptionMenu(int i16, String str, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.g(i16, str, i17, onMenuItemClickListener);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.f(i16, i17, i18, onMenuItemClickListener);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, boolean z16, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        y9 y9Var = this.mController;
        y9Var.i(i16, i18, y9Var.f199261t.getString(i17), z16, onMenuItemClickListener, null, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, int i17, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        this.mController.i(i16, i17, "", false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, int i17, int i18, MenuItem.OnMenuItemClickListener onMenuItemClickListener, View.OnLongClickListener onLongClickListener) {
        y9 y9Var = this.mController;
        y9Var.i(i16, i18, y9Var.f199261t.getString(i17), false, onMenuItemClickListener, onLongClickListener, xa.NORMAL);
    }

    public void addIconOptionMenu(int i16, int i17, Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.h(i16, getString(i17), drawable, onMenuItemClickListener);
    }

    public void addIconOptionMenu(int i16, String str, Drawable drawable, MenuItem.OnMenuItemClickListener onMenuItemClickListener) {
        this.mController.h(i16, str, drawable, onMenuItemClickListener);
    }
}
