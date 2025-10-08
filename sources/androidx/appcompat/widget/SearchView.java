package androidx.appcompat.widget;

import android.app.PendingIntent;
import android.app.SearchableInfo;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.res.Configuration;
import android.content.res.Resources;
import android.database.Cursor;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Parcel;
import android.os.Parcelable;
import android.text.Editable;
import android.text.SpannableStringBuilder;
import android.text.TextUtils;
import android.text.style.ImageSpan;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.view.inputmethod.EditorInfo;
import android.view.inputmethod.InputConnection;
import android.view.inputmethod.InputMethodManager;
import android.widget.ImageView;
import androidx.customview.view.AbsSavedState;
import com.tencent.mm.R;
import com.tencent.thumbplayer.core.common.TPMediaCodecProfileLevel;
import java.lang.reflect.InvocationTargetException;
import java.lang.reflect.Method;
import java.util.ArrayList;
import java.util.Collections;
import java.util.WeakHashMap;

/* loaded from: classes12.dex */
public class SearchView extends LinearLayoutCompat implements k0.c {

    /* renamed from: y1, reason: collision with root package name */
    public static final c2 f5290y1 = new c2();
    public final ImageView A;
    public final ImageView B;
    public final ImageView C;
    public final View D;
    public i2 E;
    public final Rect F;
    public final Rect G;
    public final int[] H;
    public final int[] I;

    /* renamed from: J, reason: collision with root package name */
    public final ImageView f5291J;
    public final Drawable K;
    public final int L;
    public final int M;
    public final Intent N;
    public final Intent P;
    public final CharSequence Q;
    public View.OnFocusChangeListener R;
    public View.OnClickListener S;
    public boolean T;
    public boolean U;
    public k4.c V;
    public boolean W;

    /* renamed from: l1, reason: collision with root package name */
    public int f5292l1;

    /* renamed from: p0, reason: collision with root package name */
    public CharSequence f5293p0;

    /* renamed from: p1, reason: collision with root package name */
    public boolean f5294p1;

    /* renamed from: q1, reason: collision with root package name */
    public CharSequence f5295q1;

    /* renamed from: r1, reason: collision with root package name */
    public boolean f5296r1;

    /* renamed from: s1, reason: collision with root package name */
    public int f5297s1;

    /* renamed from: t1, reason: collision with root package name */
    public SearchableInfo f5298t1;

    /* renamed from: u1, reason: collision with root package name */
    public Bundle f5299u1;

    /* renamed from: v, reason: collision with root package name */
    public final SearchAutoComplete f5300v;

    /* renamed from: v1, reason: collision with root package name */
    public final Runnable f5301v1;

    /* renamed from: w, reason: collision with root package name */
    public final View f5302w;

    /* renamed from: w1, reason: collision with root package name */
    public final Runnable f5303w1;

    /* renamed from: x, reason: collision with root package name */
    public final View f5304x;

    /* renamed from: x0, reason: collision with root package name */
    public boolean f5305x0;

    /* renamed from: x1, reason: collision with root package name */
    public final WeakHashMap f5306x1;

    /* renamed from: y, reason: collision with root package name */
    public final View f5307y;

    /* renamed from: y0, reason: collision with root package name */
    public boolean f5308y0;

    /* renamed from: z, reason: collision with root package name */
    public final ImageView f5309z;

    /* loaded from: classes10.dex */
    public static class SavedState extends AbsSavedState {
        public static final Parcelable.Creator<SavedState> CREATOR = new g2();

        /* renamed from: f, reason: collision with root package name */
        public boolean f5310f;

        public SavedState(Parcel parcel, ClassLoader classLoader) {
            super(parcel, classLoader);
            this.f5310f = ((Boolean) parcel.readValue(null)).booleanValue();
        }

        public String toString() {
            return "SearchView.SavedState{" + Integer.toHexString(System.identityHashCode(this)) + " isIconified=" + this.f5310f + "}";
        }

        @Override // androidx.customview.view.AbsSavedState, android.os.Parcelable
        public void writeToParcel(Parcel parcel, int i16) {
            parcel.writeParcelable(this.f6787d, i16);
            parcel.writeValue(Boolean.valueOf(this.f5310f));
        }
    }

    public static class SearchAutoComplete extends AppCompatAutoCompleteTextView {

        /* renamed from: g, reason: collision with root package name */
        public int f5311g;

        /* renamed from: h, reason: collision with root package name */
        public SearchView f5312h;

        /* renamed from: i, reason: collision with root package name */
        public boolean f5313i;

        /* renamed from: m, reason: collision with root package name */
        public final Runnable f5314m;

        public SearchAutoComplete(Context context, AttributeSet attributeSet) {
            this(context, attributeSet, R.attr.f34944ap);
        }

        private int getSearchViewTextMinWidthDp() {
            Configuration configuration = getResources().getConfiguration();
            int i16 = configuration.screenWidthDp;
            int i17 = configuration.screenHeightDp;
            if (i16 >= 960 && i17 >= 720 && configuration.orientation == 2) {
                return 256;
            }
            if (i16 < 600) {
                return (i16 < 640 || i17 < 480) ? 160 : 192;
            }
            return 192;
        }

        @Override // android.widget.AutoCompleteTextView
        public boolean enoughToFilter() {
            return this.f5311g <= 0 || super.enoughToFilter();
        }

        @Override // androidx.appcompat.widget.AppCompatAutoCompleteTextView, android.widget.TextView, android.view.View
        public InputConnection onCreateInputConnection(EditorInfo editorInfo) {
            InputConnection inputConnectionOnCreateInputConnection = super.onCreateInputConnection(editorInfo);
            if (this.f5313i) {
                Runnable runnable = this.f5314m;
                removeCallbacks(runnable);
                post(runnable);
            }
            return inputConnectionOnCreateInputConnection;
        }

        @Override // android.view.View
        public void onFinishInflate() {
            super.onFinishInflate();
            setMinWidth((int) TypedValue.applyDimension(1, getSearchViewTextMinWidthDp(), getResources().getDisplayMetrics()));
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onFocusChanged(boolean z16, int i16, Rect rect) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            super.onFocusChanged(z16, i16, rect);
            SearchView searchView = this.f5312h;
            searchView.y(searchView.U);
            searchView.post(searchView.f5301v1);
            SearchAutoComplete searchAutoComplete = searchView.f5300v;
            if (searchAutoComplete.hasFocus()) {
                c2 c2Var = SearchView.f5290y1;
                Method method = c2Var.f5396a;
                if (method != null) {
                    try {
                        method.invoke(searchAutoComplete, new Object[0]);
                    } catch (Exception unused) {
                    }
                }
                Method method2 = c2Var.f5397b;
                if (method2 != null) {
                    try {
                        method2.invoke(searchAutoComplete, new Object[0]);
                    } catch (Exception unused2) {
                    }
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public boolean onKeyPreIme(int i16, KeyEvent keyEvent) {
            if (i16 == 4) {
                if (keyEvent.getAction() == 0 && keyEvent.getRepeatCount() == 0) {
                    KeyEvent.DispatcherState keyDispatcherState = getKeyDispatcherState();
                    if (keyDispatcherState != null) {
                        keyDispatcherState.startTracking(keyEvent, this);
                    }
                    return true;
                }
                if (keyEvent.getAction() == 1) {
                    KeyEvent.DispatcherState keyDispatcherState2 = getKeyDispatcherState();
                    if (keyDispatcherState2 != null) {
                        keyDispatcherState2.handleUpEvent(keyEvent);
                    }
                    if (keyEvent.isTracking() && !keyEvent.isCanceled()) {
                        this.f5312h.clearFocus();
                        setImeVisibility(false);
                        return true;
                    }
                }
            }
            return super.onKeyPreIme(i16, keyEvent);
        }

        @Override // android.widget.AutoCompleteTextView, android.widget.TextView, android.view.View
        public void onWindowFocusChanged(boolean z16) throws IllegalAccessException, IllegalArgumentException, InvocationTargetException {
            Method method;
            super.onWindowFocusChanged(z16);
            if (z16 && this.f5312h.hasFocus() && getVisibility() == 0) {
                this.f5313i = true;
                Context context = getContext();
                c2 c2Var = SearchView.f5290y1;
                if (!(context.getResources().getConfiguration().orientation == 2) || (method = SearchView.f5290y1.f5398c) == null) {
                    return;
                }
                try {
                    method.invoke(this, Boolean.TRUE);
                } catch (Exception unused) {
                }
            }
        }

        @Override // android.widget.AutoCompleteTextView
        public void performCompletion() {
        }

        @Override // android.widget.AutoCompleteTextView
        public void replaceText(CharSequence charSequence) {
        }

        public void setImeVisibility(boolean z16) {
            InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
            Runnable runnable = this.f5314m;
            if (!z16) {
                this.f5313i = false;
                removeCallbacks(runnable);
                inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
            } else {
                if (!inputMethodManager.isActive(this)) {
                    this.f5313i = true;
                    return;
                }
                this.f5313i = false;
                removeCallbacks(runnable);
                inputMethodManager.showSoftInput(this, 0);
            }
        }

        public void setSearchView(SearchView searchView) {
            this.f5312h = searchView;
        }

        @Override // android.widget.AutoCompleteTextView
        public void setThreshold(int i16) {
            super.setThreshold(i16);
            this.f5311g = i16;
        }

        public SearchAutoComplete(Context context, AttributeSet attributeSet, int i16) {
            super(context, attributeSet, i16);
            this.f5314m = new h2(this);
            this.f5311g = getThreshold();
        }
    }

    public SearchView(Context context) {
        this(context, null);
    }

    private int getPreferredHeight() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f36808l7);
    }

    private int getPreferredWidth() {
        return getContext().getResources().getDimensionPixelSize(R.dimen.f36809l8);
    }

    private void setQuery(CharSequence charSequence) {
        SearchAutoComplete searchAutoComplete = this.f5300v;
        searchAutoComplete.setText(charSequence);
        searchAutoComplete.setSelection(TextUtils.isEmpty(charSequence) ? 0 : charSequence.length());
    }

    @Override // k0.c
    public void a() {
        SearchAutoComplete searchAutoComplete = this.f5300v;
        searchAutoComplete.setText("");
        searchAutoComplete.setSelection(searchAutoComplete.length());
        this.f5295q1 = "";
        clearFocus();
        y(true);
        searchAutoComplete.setImeOptions(this.f5297s1);
        this.f5296r1 = false;
    }

    @Override // k0.c
    public void c() {
        if (this.f5296r1) {
            return;
        }
        this.f5296r1 = true;
        SearchAutoComplete searchAutoComplete = this.f5300v;
        int imeOptions = searchAutoComplete.getImeOptions();
        this.f5297s1 = imeOptions;
        searchAutoComplete.setImeOptions(imeOptions | TPMediaCodecProfileLevel.HEVCHighTierLevel62);
        searchAutoComplete.setText("");
        setIconified(false);
    }

    @Override // android.view.ViewGroup, android.view.View
    public void clearFocus() {
        this.f5308y0 = true;
        super.clearFocus();
        SearchAutoComplete searchAutoComplete = this.f5300v;
        searchAutoComplete.clearFocus();
        searchAutoComplete.setImeVisibility(false);
        this.f5308y0 = false;
    }

    public int getImeOptions() {
        return this.f5300v.getImeOptions();
    }

    public int getInputType() {
        return this.f5300v.getInputType();
    }

    public int getMaxWidth() {
        return this.f5292l1;
    }

    public CharSequence getQuery() {
        return this.f5300v.getText();
    }

    public CharSequence getQueryHint() {
        CharSequence charSequence = this.f5293p0;
        if (charSequence != null) {
            return charSequence;
        }
        SearchableInfo searchableInfo = this.f5298t1;
        return (searchableInfo == null || searchableInfo.getHintId() == 0) ? this.Q : getContext().getText(this.f5298t1.getHintId());
    }

    public int getSuggestionCommitIconResId() {
        return this.M;
    }

    public int getSuggestionRowLayout() {
        return this.L;
    }

    public k4.c getSuggestionsAdapter() {
        return this.V;
    }

    public final Intent k(String str, Uri uri, String str2, String str3, int i16, String str4) {
        Intent intent = new Intent(str);
        intent.addFlags(268435456);
        if (uri != null) {
            intent.setData(uri);
        }
        intent.putExtra("user_query", this.f5295q1);
        if (str3 != null) {
            intent.putExtra("query", str3);
        }
        if (str2 != null) {
            intent.putExtra("intent_extra_data_key", str2);
        }
        Bundle bundle = this.f5299u1;
        if (bundle != null) {
            intent.putExtra("app_data", bundle);
        }
        if (i16 != 0) {
            intent.putExtra("action_key", i16);
            intent.putExtra("action_msg", str4);
        }
        intent.setComponent(this.f5298t1.getSearchActivity());
        return intent;
    }

    public final Intent l(Intent intent, SearchableInfo searchableInfo) throws Resources.NotFoundException {
        ComponentName searchActivity = searchableInfo.getSearchActivity();
        Intent intent2 = new Intent("android.intent.action.SEARCH");
        intent2.setComponent(searchActivity);
        PendingIntent activity = PendingIntent.getActivity(getContext(), 0, intent2, 1073741824);
        Bundle bundle = new Bundle();
        Bundle bundle2 = this.f5299u1;
        if (bundle2 != null) {
            bundle.putParcelable("app_data", bundle2);
        }
        Intent intent3 = new Intent(intent);
        Resources resources = getResources();
        String string = searchableInfo.getVoiceLanguageModeId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageModeId()) : "free_form";
        String string2 = searchableInfo.getVoicePromptTextId() != 0 ? resources.getString(searchableInfo.getVoicePromptTextId()) : null;
        String string3 = searchableInfo.getVoiceLanguageId() != 0 ? resources.getString(searchableInfo.getVoiceLanguageId()) : null;
        int voiceMaxResults = searchableInfo.getVoiceMaxResults() != 0 ? searchableInfo.getVoiceMaxResults() : 1;
        intent3.putExtra("android.speech.extra.LANGUAGE_MODEL", string);
        intent3.putExtra("android.speech.extra.PROMPT", string2);
        intent3.putExtra("android.speech.extra.LANGUAGE", string3);
        intent3.putExtra("android.speech.extra.MAX_RESULTS", voiceMaxResults);
        intent3.putExtra("calling_package", searchActivity != null ? searchActivity.flattenToShortString() : null);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT", activity);
        intent3.putExtra("android.speech.extra.RESULTS_PENDINGINTENT_BUNDLE", bundle);
        return intent3;
    }

    public void m(int i16, String str, String str2) {
        Intent intentK = k("android.intent.action.SEARCH", null, null, str2, i16, str);
        Context context = getContext();
        ArrayList arrayList = new ArrayList();
        arrayList.add(intentK);
        Collections.reverse(arrayList);
        ie0.a.d(context, arrayList.toArray(), "androidx/appcompat/widget/SearchView", "launchQuerySearch", "(ILjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
        context.startActivity((Intent) arrayList.get(0));
        ie0.a.f(context, "androidx/appcompat/widget/SearchView", "launchQuerySearch", "(ILjava/lang/String;Ljava/lang/String;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
    }

    public void n() {
        SearchAutoComplete searchAutoComplete = this.f5300v;
        if (!TextUtils.isEmpty(searchAutoComplete.getText())) {
            searchAutoComplete.setText("");
            searchAutoComplete.requestFocus();
            searchAutoComplete.setImeVisibility(true);
        } else if (this.T) {
            clearFocus();
            y(true);
        }
    }

    public boolean o(int i16, int i17, String str) {
        String strK;
        Cursor cursor = this.V.f286092f;
        if (cursor != null && cursor.moveToPosition(i16)) {
            Intent intentK = null;
            try {
                try {
                    int i18 = k2.E;
                    String strK2 = k2.k(cursor, cursor.getColumnIndex("suggest_intent_action"));
                    if (strK2 == null) {
                        strK2 = this.f5298t1.getSuggestIntentAction();
                    }
                    if (strK2 == null) {
                        strK2 = "android.intent.action.SEARCH";
                    }
                    String str2 = strK2;
                    String strK3 = k2.k(cursor, cursor.getColumnIndex("suggest_intent_data"));
                    if (strK3 == null) {
                        strK3 = this.f5298t1.getSuggestIntentData();
                    }
                    if (strK3 != null && (strK = k2.k(cursor, cursor.getColumnIndex("suggest_intent_data_id"))) != null) {
                        strK3 = strK3 + "/" + Uri.encode(strK);
                    }
                    intentK = k(str2, strK3 == null ? null : Uri.parse(strK3), k2.k(cursor, cursor.getColumnIndex("suggest_intent_extra_data")), k2.k(cursor, cursor.getColumnIndex("suggest_intent_query")), 0, null);
                } catch (RuntimeException unused) {
                    cursor.getPosition();
                }
            } catch (RuntimeException unused2) {
            }
            if (intentK != null) {
                try {
                    Context context = getContext();
                    ArrayList arrayList = new ArrayList();
                    arrayList.add(intentK);
                    Collections.reverse(arrayList);
                    ie0.a.d(context, arrayList.toArray(), "androidx/appcompat/widget/SearchView", "launchIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                    context.startActivity((Intent) arrayList.get(0));
                    ie0.a.f(context, "androidx/appcompat/widget/SearchView", "launchIntent", "(Landroid/content/Intent;)V", "Undefined", "startActivity", "(Landroid/content/Intent;)V");
                } catch (RuntimeException unused3) {
                    intentK.toString();
                }
            }
        }
        SearchAutoComplete searchAutoComplete = this.f5300v;
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
        return true;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        removeCallbacks(this.f5301v1);
        post(this.f5303w1);
        super.onDetachedFromWindow();
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.ViewGroup, android.view.View
    public void onLayout(boolean z16, int i16, int i17, int i18, int i19) {
        super.onLayout(z16, i16, i17, i18, i19);
        if (z16) {
            SearchAutoComplete searchAutoComplete = this.f5300v;
            int[] iArr = this.H;
            searchAutoComplete.getLocationInWindow(iArr);
            int[] iArr2 = this.I;
            getLocationInWindow(iArr2);
            int i26 = iArr[1] - iArr2[1];
            int i27 = iArr[0] - iArr2[0];
            int width = searchAutoComplete.getWidth() + i27;
            int height = searchAutoComplete.getHeight() + i26;
            Rect rect = this.F;
            rect.set(i27, i26, width, height);
            int i28 = rect.left;
            int i29 = rect.right;
            int i36 = i19 - i17;
            Rect rect2 = this.G;
            rect2.set(i28, 0, i29, i36);
            i2 i2Var = this.E;
            if (i2Var == null) {
                i2 i2Var2 = new i2(rect2, rect, searchAutoComplete);
                this.E = i2Var2;
                setTouchDelegate(i2Var2);
            } else {
                i2Var.f5467b.set(rect2);
                Rect rect3 = i2Var.f5469d;
                rect3.set(rect2);
                int i37 = -i2Var.f5470e;
                rect3.inset(i37, i37);
                i2Var.f5468c.set(rect);
            }
        }
    }

    @Override // androidx.appcompat.widget.LinearLayoutCompat, android.view.View
    public void onMeasure(int i16, int i17) {
        int i18;
        if (this.U) {
            super.onMeasure(i16, i17);
            return;
        }
        int mode = View.MeasureSpec.getMode(i16);
        int size = View.MeasureSpec.getSize(i16);
        if (mode == Integer.MIN_VALUE) {
            int i19 = this.f5292l1;
            size = i19 > 0 ? Math.min(i19, size) : Math.min(getPreferredWidth(), size);
        } else if (mode == 0) {
            size = this.f5292l1;
            if (size <= 0) {
                size = getPreferredWidth();
            }
        } else if (mode == 1073741824 && (i18 = this.f5292l1) > 0) {
            size = Math.min(i18, size);
        }
        int mode2 = View.MeasureSpec.getMode(i17);
        int size2 = View.MeasureSpec.getSize(i17);
        if (mode2 == Integer.MIN_VALUE) {
            size2 = Math.min(getPreferredHeight(), size2);
        } else if (mode2 == 0) {
            size2 = getPreferredHeight();
        }
        super.onMeasure(View.MeasureSpec.makeMeasureSpec(size, 1073741824), View.MeasureSpec.makeMeasureSpec(size2, 1073741824));
    }

    @Override // android.view.View
    public void onRestoreInstanceState(Parcelable parcelable) {
        if (!(parcelable instanceof SavedState)) {
            super.onRestoreInstanceState(parcelable);
            return;
        }
        SavedState savedState = (SavedState) parcelable;
        super.onRestoreInstanceState(savedState.f6787d);
        y(savedState.f5310f);
        requestLayout();
    }

    @Override // android.view.View
    public Parcelable onSaveInstanceState() {
        SavedState savedState = new SavedState(super.onSaveInstanceState());
        savedState.f5310f = this.U;
        return savedState;
    }

    @Override // android.view.View
    public void onWindowFocusChanged(boolean z16) {
        super.onWindowFocusChanged(z16);
        post(this.f5301v1);
    }

    public boolean p(int i16) {
        Editable text = this.f5300v.getText();
        Cursor cursor = this.V.f286092f;
        if (cursor == null) {
            return true;
        }
        if (!cursor.moveToPosition(i16)) {
            setQuery(text);
            return true;
        }
        CharSequence charSequenceD = this.V.d(cursor);
        if (charSequenceD != null) {
            setQuery(charSequenceD);
            return true;
        }
        setQuery(text);
        return true;
    }

    public void q(CharSequence charSequence) {
        setQuery(charSequence);
    }

    @Override // android.view.ViewGroup, android.view.View
    public boolean requestFocus(int i16, Rect rect) {
        if (this.f5308y0 || !isFocusable()) {
            return false;
        }
        if (this.U) {
            return super.requestFocus(i16, rect);
        }
        boolean zRequestFocus = this.f5300v.requestFocus(i16, rect);
        if (zRequestFocus) {
            y(false);
        }
        return zRequestFocus;
    }

    public void s() {
        SearchAutoComplete searchAutoComplete = this.f5300v;
        Editable text = searchAutoComplete.getText();
        if (text == null || TextUtils.getTrimmedLength(text) <= 0) {
            return;
        }
        if (this.f5298t1 != null) {
            m(0, null, text.toString());
        }
        searchAutoComplete.setImeVisibility(false);
        searchAutoComplete.dismissDropDown();
    }

    public void setAppSearchData(Bundle bundle) {
        this.f5299u1 = bundle;
    }

    public void setIconified(boolean z16) {
        if (z16) {
            n();
            return;
        }
        y(false);
        SearchAutoComplete searchAutoComplete = this.f5300v;
        searchAutoComplete.requestFocus();
        searchAutoComplete.setImeVisibility(true);
        View.OnClickListener onClickListener = this.S;
        if (onClickListener != null) {
            onClickListener.onClick(this);
        }
    }

    public void setIconifiedByDefault(boolean z16) {
        if (this.T == z16) {
            return;
        }
        this.T = z16;
        y(z16);
        v();
    }

    public void setImeOptions(int i16) {
        this.f5300v.setImeOptions(i16);
    }

    public void setInputType(int i16) {
        this.f5300v.setInputType(i16);
    }

    public void setMaxWidth(int i16) {
        this.f5292l1 = i16;
        requestLayout();
    }

    public void setOnCloseListener(d2 d2Var) {
    }

    public void setOnQueryTextFocusChangeListener(View.OnFocusChangeListener onFocusChangeListener) {
        this.R = onFocusChangeListener;
    }

    public void setOnQueryTextListener(e2 e2Var) {
    }

    public void setOnSearchClickListener(View.OnClickListener onClickListener) {
        this.S = onClickListener;
    }

    public void setOnSuggestionListener(f2 f2Var) {
    }

    public void setQueryHint(CharSequence charSequence) {
        this.f5293p0 = charSequence;
        v();
    }

    public void setQueryRefinementEnabled(boolean z16) {
        this.f5305x0 = z16;
        k4.c cVar = this.V;
        if (cVar instanceof k2) {
            ((k2) cVar).f5492w = z16 ? 2 : 1;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:34:0x0098  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setSearchableInfo(android.app.SearchableInfo r8) {
        /*
            r7 = this;
            r7.f5298t1 = r8
            androidx.appcompat.widget.SearchView$SearchAutoComplete r0 = r7.f5300v
            r1 = 1
            r2 = 65536(0x10000, float:9.1835E-41)
            r3 = 0
            if (r8 == 0) goto L68
            int r8 = r8.getSuggestThreshold()
            r0.setThreshold(r8)
            android.app.SearchableInfo r8 = r7.f5298t1
            int r8 = r8.getImeOptions()
            r0.setImeOptions(r8)
            android.app.SearchableInfo r8 = r7.f5298t1
            int r8 = r8.getInputType()
            r4 = r8 & 15
            if (r4 != r1) goto L34
            r4 = -65537(0xfffffffffffeffff, float:NaN)
            r8 = r8 & r4
            android.app.SearchableInfo r4 = r7.f5298t1
            java.lang.String r4 = r4.getSuggestAuthority()
            if (r4 == 0) goto L34
            r8 = r8 | r2
            r4 = 524288(0x80000, float:7.34684E-40)
            r8 = r8 | r4
        L34:
            r0.setInputType(r8)
            k4.c r8 = r7.V
            if (r8 == 0) goto L3e
            r8.c(r3)
        L3e:
            android.app.SearchableInfo r8 = r7.f5298t1
            java.lang.String r8 = r8.getSuggestAuthority()
            if (r8 == 0) goto L65
            androidx.appcompat.widget.k2 r8 = new androidx.appcompat.widget.k2
            android.content.Context r4 = r7.getContext()
            android.app.SearchableInfo r5 = r7.f5298t1
            java.util.WeakHashMap r6 = r7.f5306x1
            r8.<init>(r4, r7, r5, r6)
            r7.V = r8
            r0.setAdapter(r8)
            k4.c r8 = r7.V
            androidx.appcompat.widget.k2 r8 = (androidx.appcompat.widget.k2) r8
            boolean r4 = r7.f5305x0
            if (r4 == 0) goto L62
            r4 = 2
            goto L63
        L62:
            r4 = r1
        L63:
            r8.f5492w = r4
        L65:
            r7.v()
        L68:
            android.app.SearchableInfo r8 = r7.f5298t1
            if (r8 == 0) goto L98
            boolean r8 = r8.getVoiceSearchEnabled()
            if (r8 == 0) goto L98
            android.app.SearchableInfo r8 = r7.f5298t1
            boolean r8 = r8.getVoiceSearchLaunchWebSearch()
            if (r8 == 0) goto L7d
            android.content.Intent r3 = r7.N
            goto L87
        L7d:
            android.app.SearchableInfo r8 = r7.f5298t1
            boolean r8 = r8.getVoiceSearchLaunchRecognizer()
            if (r8 == 0) goto L87
            android.content.Intent r3 = r7.P
        L87:
            if (r3 == 0) goto L98
            android.content.Context r8 = r7.getContext()
            android.content.pm.PackageManager r8 = r8.getPackageManager()
            android.content.pm.ResolveInfo r8 = r8.resolveActivity(r3, r2)
            if (r8 == 0) goto L98
            goto L99
        L98:
            r1 = 0
        L99:
            r7.f5294p1 = r1
            if (r1 == 0) goto La2
            java.lang.String r8 = "nm"
            r0.setPrivateImeOptions(r8)
        La2:
            boolean r8 = r7.U
            r7.y(r8)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.setSearchableInfo(android.app.SearchableInfo):void");
    }

    public void setSubmitButtonEnabled(boolean z16) {
        this.W = z16;
        y(this.U);
    }

    public void setSuggestionsAdapter(k4.c cVar) {
        this.V = cVar;
        this.f5300v.setAdapter(cVar);
    }

    public final void t() {
        boolean z16 = true;
        boolean z17 = !TextUtils.isEmpty(this.f5300v.getText());
        if (!z17 && (!this.T || this.f5296r1)) {
            z16 = false;
        }
        int i16 = z16 ? 0 : 8;
        ImageView imageView = this.B;
        imageView.setVisibility(i16);
        Drawable drawable = imageView.getDrawable();
        if (drawable != null) {
            drawable.setState(z17 ? ViewGroup.ENABLED_STATE_SET : ViewGroup.EMPTY_STATE_SET);
        }
    }

    public void u() {
        int[] iArr = this.f5300v.hasFocus() ? ViewGroup.FOCUSED_STATE_SET : ViewGroup.EMPTY_STATE_SET;
        Drawable background = this.f5304x.getBackground();
        if (background != null) {
            background.setState(iArr);
        }
        Drawable background2 = this.f5307y.getBackground();
        if (background2 != null) {
            background2.setState(iArr);
        }
        invalidate();
    }

    public final void v() {
        Drawable drawable;
        CharSequence queryHint = getQueryHint();
        if (queryHint == null) {
            queryHint = "";
        }
        boolean z16 = this.T;
        SearchAutoComplete searchAutoComplete = this.f5300v;
        if (z16 && (drawable = this.K) != null) {
            int textSize = (int) (searchAutoComplete.getTextSize() * 1.25d);
            drawable.setBounds(0, 0, textSize, textSize);
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder("   ");
            spannableStringBuilder.setSpan(new ImageSpan(drawable), 1, 2, 33);
            spannableStringBuilder.append(queryHint);
            queryHint = spannableStringBuilder;
        }
        searchAutoComplete.setHint(queryHint);
    }

    public final void w() {
        int i16 = (((this.W || this.f5294p1) && !this.U) && (this.A.getVisibility() == 0 || this.C.getVisibility() == 0)) ? 0 : 8;
        View view = this.f5307y;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/appcompat/widget/SearchView", "updateSubmitArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/appcompat/widget/SearchView", "updateSubmitArea", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0021  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public final void x(boolean r3) {
        /*
            r2 = this;
            boolean r0 = r2.W
            if (r0 == 0) goto L21
            r1 = 0
            if (r0 != 0) goto Lb
            boolean r0 = r2.f5294p1
            if (r0 == 0) goto L11
        Lb:
            boolean r0 = r2.U
            if (r0 != 0) goto L11
            r0 = 1
            goto L12
        L11:
            r0 = r1
        L12:
            if (r0 == 0) goto L21
            boolean r0 = r2.hasFocus()
            if (r0 == 0) goto L21
            if (r3 != 0) goto L23
            boolean r3 = r2.f5294p1
            if (r3 != 0) goto L21
            goto L23
        L21:
            r1 = 8
        L23:
            android.widget.ImageView r3 = r2.A
            r3.setVisibility(r1)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.appcompat.widget.SearchView.x(boolean):void");
    }

    public final void y(boolean z16) {
        this.U = z16;
        int i16 = 8;
        int i17 = z16 ? 0 : 8;
        boolean z17 = !TextUtils.isEmpty(this.f5300v.getText());
        this.f5309z.setVisibility(i17);
        x(z17);
        View view = this.f5302w;
        int i18 = z16 ? 8 : 0;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i18));
        Collections.reverse(arrayList);
        ie0.a.d(view, arrayList.toArray(), "androidx/appcompat/widget/SearchView", "updateViewsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        view.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "androidx/appcompat/widget/SearchView", "updateViewsVisibility", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        ImageView imageView = this.f5291J;
        imageView.setVisibility((imageView.getDrawable() == null || this.T) ? 8 : 0);
        t();
        boolean z18 = !z17;
        if (this.f5294p1 && !this.U && z18) {
            this.A.setVisibility(8);
            i16 = 0;
        }
        this.C.setVisibility(i16);
        w();
    }

    public SearchView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, R.attr.f35228ie);
    }

    public SearchView(Context context, AttributeSet attributeSet, int i16) {
        super(context, attributeSet, i16);
        this.F = new Rect();
        this.G = new Rect();
        this.H = new int[2];
        this.I = new int[2];
        this.f5301v1 = new t1(this);
        this.f5303w1 = new u1(this);
        this.f5306x1 = new WeakHashMap();
        x1 x1Var = new x1(this);
        y1 y1Var = new y1(this);
        z1 z1Var = new z1(this);
        a2 a2Var = new a2(this);
        b2 b2Var = new b2(this);
        s1 s1Var = new s1(this);
        q2 q2Var = new q2(context, context.obtainStyledAttributes(attributeSet, g0.a.f234476v, i16, 0));
        LayoutInflater.from(context).inflate(q2Var.i(9, R.layout.f43998b3), (ViewGroup) this, true);
        SearchAutoComplete searchAutoComplete = (SearchAutoComplete) findViewById(R.id.mfj);
        this.f5300v = searchAutoComplete;
        searchAutoComplete.setSearchView(this);
        this.f5302w = findViewById(R.id.mdz);
        View viewFindViewById = findViewById(R.id.mf8);
        this.f5304x = viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.f43368nr1);
        this.f5307y = viewFindViewById2;
        ImageView imageView = (ImageView) findViewById(R.id.mdh);
        this.f5309z = imageView;
        ImageView imageView2 = (ImageView) findViewById(R.id.f43026me3);
        this.A = imageView2;
        ImageView imageView3 = (ImageView) findViewById(R.id.mdm);
        this.B = imageView3;
        ImageView imageView4 = (ImageView) findViewById(R.id.mfp);
        this.C = imageView4;
        ImageView imageView5 = (ImageView) findViewById(R.id.mev);
        this.f5291J = imageView5;
        Drawable drawableE = q2Var.e(10);
        WeakHashMap weakHashMap = g4.o1.f235921a;
        g4.x0.q(viewFindViewById, drawableE);
        g4.x0.q(viewFindViewById2, q2Var.e(14));
        imageView.setImageDrawable(q2Var.e(13));
        imageView2.setImageDrawable(q2Var.e(7));
        imageView3.setImageDrawable(q2Var.e(4));
        imageView4.setImageDrawable(q2Var.e(16));
        imageView5.setImageDrawable(q2Var.e(13));
        this.K = q2Var.e(12);
        a3.a(imageView, getResources().getString(R.string.f45761bp));
        this.L = q2Var.i(15, R.layout.f43997b2);
        this.M = q2Var.i(5, 0);
        imageView.setOnClickListener(x1Var);
        imageView3.setOnClickListener(x1Var);
        imageView2.setOnClickListener(x1Var);
        imageView4.setOnClickListener(x1Var);
        searchAutoComplete.setOnClickListener(x1Var);
        searchAutoComplete.addTextChangedListener(s1Var);
        searchAutoComplete.setOnEditorActionListener(z1Var);
        searchAutoComplete.setOnItemClickListener(a2Var);
        searchAutoComplete.setOnItemSelectedListener(b2Var);
        searchAutoComplete.setOnKeyListener(y1Var);
        searchAutoComplete.setOnFocusChangeListener(new v1(this));
        setIconifiedByDefault(q2Var.a(8, true));
        int iD = q2Var.d(1, -1);
        if (iD != -1) {
            setMaxWidth(iD);
        }
        this.Q = q2Var.j(6);
        this.f5293p0 = q2Var.j(11);
        int iH = q2Var.h(3, -1);
        if (iH != -1) {
            setImeOptions(iH);
        }
        int iH2 = q2Var.h(2, -1);
        if (iH2 != -1) {
            setInputType(iH2);
        }
        setFocusable(q2Var.a(0, true));
        q2Var.m();
        Intent intent = new Intent("android.speech.action.WEB_SEARCH");
        this.N = intent;
        intent.addFlags(268435456);
        intent.putExtra("android.speech.extra.LANGUAGE_MODEL", "web_search");
        Intent intent2 = new Intent("android.speech.action.RECOGNIZE_SPEECH");
        this.P = intent2;
        intent2.addFlags(268435456);
        View viewFindViewById3 = findViewById(searchAutoComplete.getDropDownAnchor());
        this.D = viewFindViewById3;
        if (viewFindViewById3 != null) {
            viewFindViewById3.addOnLayoutChangeListener(new w1(this));
        }
        y(this.T);
        v();
    }
}
