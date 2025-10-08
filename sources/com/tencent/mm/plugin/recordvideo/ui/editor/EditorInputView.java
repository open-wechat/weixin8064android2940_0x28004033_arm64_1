package com.tencent.mm.plugin.recordvideo.ui.editor;

import android.content.Context;
import android.content.res.TypedArray;
import android.graphics.Typeface;
import android.text.TextUtils;
import android.util.AttributeSet;
import android.util.DisplayMetrics;
import android.view.Display;
import android.view.View;
import android.view.ViewGroup;
import android.view.WindowManager;
import android.view.inputmethod.InputMethodManager;
import android.widget.EditText;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.tencent.mm.R;
import com.tencent.mm.plugin.recordvideo.ui.editor.view.FontSelectorView;
import com.tencent.mm.sdk.platformtools.m2;
import com.tencent.mm.ui.gk;
import com.tencent.mm.ui.lk;
import com.tencent.mm.ui.nk;
import com.tencent.mm.ui.oj;
import com.tencent.mm.ui.widget.InputPanelRelativeLayout;
import com.tencent.mm.ui.widget.MMTextView;
import com.tencent.mm.vfs.w6;
import di5.l;
import gl.d4;
import hj3.a1;
import hj3.b1;
import hj3.c1;
import hj3.d1;
import hj3.q0;
import hj3.r0;
import hj3.s0;
import hj3.t0;
import hj3.u0;
import hj3.v0;
import hj3.w0;
import hj3.x0;
import hj3.y0;
import hj3.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedList;
import jk3.m;
import jk3.n;
import jk3.p;
import jk3.q;
import kotlin.Metadata;
import kotlin.jvm.internal.o;
import ph5.z;

@Metadata(d1 = {"\u0000^\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\u0011\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0003%-5B!\u0012\u0006\u0010H\u001a\u00020G\u0012\b\u0010J\u001a\u0004\u0018\u00010I\u0012\u0006\u0010K\u001a\u00020\u000f\u00a2\u0006\u0004\bL\u0010MB\u001b\b\u0016\u0012\u0006\u0010H\u001a\u00020G\u0012\b\u0010J\u001a\u0004\u0018\u00010I\u00a2\u0006\u0004\bL\u0010NJ\u0010\u0010\u0006\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0003H\u0002J\u0010\u0010\t\u001a\u00020\u00052\b\u0010\b\u001a\u0004\u0018\u00010\u0007J\u0010\u0010\u000b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u0003H\u0016J\u001e\u0010\u000e\u001a\u00020\u00052\u0014\u0010\r\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0005\u0018\u00010\fH\u0016J\u000e\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0010\u001a\u00020\u000fR\"\u0010\u0019\u001a\u00020\u00128\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u0013\u0010\u0014\u001a\u0004\b\u0015\u0010\u0016\"\u0004\b\u0017\u0010\u0018R$\u0010\u001f\u001a\u00020\u000f2\u0006\u0010\u001a\u001a\u00020\u000f8\u0002@BX\u0082\u000e\u00a2\u0006\f\n\u0004\b\u001b\u0010\u001c\"\u0004\b\u001d\u0010\u001eR\"\u0010$\u001a\u00020\u000f8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b \u0010\u001c\u001a\u0004\b!\u0010\"\"\u0004\b#\u0010\u001eR$\u0010,\u001a\u0004\u0018\u00010%8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b&\u0010'\u001a\u0004\b(\u0010)\"\u0004\b*\u0010+R$\u00104\u001a\u0004\u0018\u00010-8\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b.\u0010/\u001a\u0004\b0\u00101\"\u0004\b2\u00103R$\u0010<\u001a\u0004\u0018\u0001058\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b6\u00107\u001a\u0004\b8\u00109\"\u0004\b:\u0010;R\"\u0010B\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\b\u001c\u0010=\u001a\u0004\b>\u0010?\"\u0004\b@\u0010AR\"\u0010F\u001a\u00020\u00038\u0006@\u0006X\u0086\u000e\u00a2\u0006\u0012\n\u0004\bC\u0010=\u001a\u0004\bD\u0010?\"\u0004\bE\u0010A\u00a8\u0006O"}, d2 = {"Lcom/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView;", "Lcom/tencent/mm/ui/widget/InputPanelRelativeLayout;", "", "", "visible", "Loh5/f0;", "setImeVisibility", "", "typeface", "setTypeFace", "show", "setShow", "Lkotlin/Function1;", "callback", "setOnVisibleChangeCallback", "", d4.COL_ID, "setConfirmBtnBg", "Landroid/view/View;", "n", "Landroid/view/View;", "getConfirm", "()Landroid/view/View;", "setConfirm", "(Landroid/view/View;)V", "confirm", "value", "y", "I", "setSelectedIndex", "(I)V", "selectedIndex", "D", "getMode", "()I", "setMode", "mode", "Lhj3/a1;", "F", "Lhj3/a1;", "getTextCallback", "()Lhj3/a1;", "setTextCallback", "(Lhj3/a1;)V", "textCallback", "Lhj3/b1;", "G", "Lhj3/b1;", "getTipCallback", "()Lhj3/b1;", "setTipCallback", "(Lhj3/b1;)V", "tipCallback", "Lhj3/c1;", "H", "Lhj3/c1;", "getPanelActionCallback", "()Lhj3/c1;", "setPanelActionCallback", "(Lhj3/c1;)V", "panelActionCallback", "Z", "getHasBackground", "()Z", "setHasBackground", "(Z)V", "hasBackground", "J", "getEnableClickOutsideConfirm", "setEnableClickOutsideConfirm", "enableClickOutsideConfirm", "Landroid/content/Context;", "context", "Landroid/util/AttributeSet;", "attrs", "defStyleAttr", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "(Landroid/content/Context;Landroid/util/AttributeSet;)V", "plugin-recordvideo_release"}, k = 1, mv = {1, 9, 0})
/* loaded from: classes12.dex */
public final class EditorInputView extends InputPanelRelativeLayout {
    public static final int[] N;
    public static final int P;
    public int A;
    public final int B;
    public String C;

    /* renamed from: D, reason: from kotlin metadata */
    public int mode;
    public l E;

    /* renamed from: F, reason: from kotlin metadata */
    public a1 textCallback;

    /* renamed from: G, reason: from kotlin metadata */
    public b1 tipCallback;

    /* renamed from: H, reason: from kotlin metadata */
    public c1 panelActionCallback;

    /* renamed from: I, reason: from kotlin metadata */
    public boolean hasBackground;

    /* renamed from: J, reason: from kotlin metadata */
    public boolean enableClickOutsideConfirm;
    public int K;
    public boolean L;
    public final Runnable M;

    /* renamed from: g */
    public final String f146750g;

    /* renamed from: h */
    public final int f146751h;

    /* renamed from: i */
    public final int f146752i;

    /* renamed from: m */
    public final View f146753m;

    /* renamed from: n, reason: from kotlin metadata */
    public View confirm;

    /* renamed from: o */
    public final PhotoEditText f146755o;

    /* renamed from: p */
    public final ViewGroup f146756p;

    /* renamed from: q */
    public final View f146757q;

    /* renamed from: r */
    public final ImageView f146758r;

    /* renamed from: s */
    public final FontSelectorView f146759s;

    /* renamed from: t */
    public final q f146760t;

    /* renamed from: u */
    public final View f146761u;

    /* renamed from: v */
    public final View f146762v;

    /* renamed from: w */
    public final EditText f146763w;

    /* renamed from: x */
    public final MMTextView f146764x;

    /* renamed from: y, reason: from kotlin metadata */
    public int selectedIndex;

    /* renamed from: z */
    public int f146766z;

    static {
        int[] iArr = {-1, -16777216, -707825, -352965, -17592, -7220480, -16535286, -15683841, -15172610, -7054596, -8421505};
        N = iArr;
        P = iArr[0];
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public EditorInputView(Context context, AttributeSet attributeSet, int i16) {
        View viewFindViewById;
        super(context, attributeSet, i16);
        o.g(context, "context");
        this.f146750g = "MicroMsg.EditorInputView";
        this.f146751h = 108;
        this.f146752i = 7;
        this.C = "";
        this.enableClickOutsideConfirm = true;
        TypedArray typedArrayObtainStyledAttributes = context.obtainStyledAttributes(attributeSet, sh3.a.f356475b);
        o.f(typedArrayObtainStyledAttributes, "obtainStyledAttributes(...)");
        boolean z16 = typedArrayObtainStyledAttributes.getBoolean(0, false);
        typedArrayObtainStyledAttributes.recycle();
        int i17 = nk.b(context).y;
        this.B = i17;
        View.inflate(context, R.layout.a5j, this);
        setBackgroundColor(getResources().getColor(R.color.a7p));
        View viewFindViewById2 = findViewById(R.id.bes);
        o.f(viewFindViewById2, "findViewById(...)");
        PhotoEditText photoEditText = (PhotoEditText) viewFindViewById2;
        this.f146755o = photoEditText;
        View viewFindViewById3 = findViewById(R.id.nn8);
        o.f(viewFindViewById3, "findViewById(...)");
        this.f146756p = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.nn7);
        o.f(viewFindViewById4, "findViewById(...)");
        this.f146757q = viewFindViewById4;
        if (z16) {
            viewFindViewById = findViewById(R.id.beq);
            o.d(viewFindViewById);
        } else {
            viewFindViewById = findViewById(R.id.bep);
            o.d(viewFindViewById);
        }
        this.f146753m = viewFindViewById;
        if (z16) {
            viewFindViewById.setBackground(gk.e(context, R.raw.icons_filled_close2, -1));
        }
        if (viewFindViewById instanceof TextView) {
            Object systemService = context.getSystemService("window");
            o.e(systemService, "null cannot be cast to non-null type android.view.WindowManager");
            DisplayMetrics displayMetrics = new DisplayMetrics();
            Display defaultDisplay = ((WindowManager) systemService).getDefaultDisplay();
            if (defaultDisplay != null) {
                defaultDisplay.getMetrics(displayMetrics);
            }
            ((TextView) viewFindViewById).setTextSize(1, (displayMetrics.density * 17.0f) / context.getResources().getDisplayMetrics().density);
        }
        kk3.b bVar = kk3.b.f290901a;
        bVar.b(viewFindViewById);
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(0);
        Collections.reverse(arrayList);
        View view = viewFindViewById;
        ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "<init>", "(Landroid/content/Context;Landroid/util/AttributeSet;I)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        View viewFindViewById5 = findViewById(R.id.ber);
        o.f(viewFindViewById5, "findViewById(...)");
        this.confirm = viewFindViewById5;
        if (viewFindViewById5 instanceof TextView) {
            float fA = bVar.a(context, 17.0f);
            View view2 = this.confirm;
            o.e(view2, "null cannot be cast to non-null type android.widget.TextView");
            ((TextView) view2).setTextSize(1, fA);
        }
        bVar.b(this.confirm);
        if (oj.u(context, false)) {
            viewFindViewById4.setPadding(viewFindViewById4.getPaddingLeft(), oj.p(context) + lk.e(context, R.dimen.c9), viewFindViewById4.getPaddingRight(), viewFindViewById4.getPaddingBottom());
        }
        View viewFindViewById6 = findViewById(R.id.nn5);
        o.f(viewFindViewById6, "findViewById(...)");
        ImageView imageView = (ImageView) viewFindViewById6;
        this.f146758r = imageView;
        View viewFindViewById7 = findViewById(R.id.nn6);
        o.f(viewFindViewById7, "findViewById(...)");
        this.f146761u = viewFindViewById7;
        View viewFindViewById8 = findViewById(R.id.d6t);
        o.f(viewFindViewById8, "findViewById(...)");
        q qVar = new q((RecyclerView) viewFindViewById8);
        this.f146760t = qVar;
        View viewFindViewById9 = findViewById(R.id.nna);
        o.f(viewFindViewById9, "findViewById(...)");
        this.f146762v = viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.o_n);
        o.f(viewFindViewById10, "findViewById(...)");
        EditText editText = (EditText) viewFindViewById10;
        this.f146763w = editText;
        View viewFindViewById11 = findViewById(R.id.o_l);
        o.f(viewFindViewById11, "findViewById(...)");
        this.f146764x = (MMTextView) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.gbg);
        o.f(viewFindViewById12, "findViewById(...)");
        this.f146759s = (FontSelectorView) viewFindViewById12;
        photoEditText.setOnFocusChangeListener(new s0(this));
        viewFindViewById9.setTranslationY(-i17);
        editText.setOnFocusChangeListener(new t0(this));
        editText.addTextChangedListener(new u0(this));
        photoEditText.setOnEditorActionListener(new v0(this));
        viewFindViewById.setOnClickListener(new w0(this));
        this.confirm.setOnClickListener(new x0(this));
        setOnClickListener(new y0(this));
        imageView.setOnClickListener(new z0(this));
        qVar.f280672e = new q0(this);
        int[] iArr = N;
        for (int i18 = 0; i18 < 11; i18++) {
            int i19 = iArr[i18];
            ArrayList arrayList2 = qVar.f280670c;
            n nVar = new n();
            nVar.f280666a = i19;
            arrayList2.add(nVar);
        }
        q qVar2 = this.f146760t;
        qVar2.f280669b = 0;
        ((n) qVar2.f280670c.get(0)).getClass();
        m mVar = qVar2.f280671d;
        if (mVar != null) {
            mVar.w(qVar2.f280669b);
        }
        q qVar3 = this.f146760t;
        m mVar2 = new m(qVar3.f280670c);
        qVar3.f280671d = mVar2;
        mVar2.w(qVar3.f280669b);
        RecyclerView recyclerView = qVar3.f280668a;
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(recyclerView.getContext());
        linearLayoutManager.Q(0);
        recyclerView.setLayoutManager(linearLayoutManager);
        recyclerView.N(new qi3.d(10));
        recyclerView.setAdapter(qVar3.f280671d);
        m mVar3 = qVar3.f280671d;
        if (mVar3 != null) {
            mVar3.f280664h = new p(qVar3);
        }
        recyclerView.setClickable(false);
        recyclerView.setLongClickable(false);
        PhotoEditText photoEditText2 = this.f146755o;
        photoEditText2.setTypeface(photoEditText2.getTypeface(), 1);
        this.f146759s.setFontSelectCallback(new r0(this));
        f(true);
        this.M = new d1(this);
    }

    public final void setImeVisibility(boolean z16) {
        Runnable runnable = this.M;
        if (z16) {
            post(runnable);
            return;
        }
        removeCallbacks(runnable);
        InputMethodManager inputMethodManager = (InputMethodManager) getContext().getSystemService("input_method");
        if (inputMethodManager != null) {
            inputMethodManager.hideSoftInputFromWindow(getWindowToken(), 0);
        }
    }

    public final void setSelectedIndex(int i16) {
        this.selectedIndex = i16;
        if (i16 < 0) {
            this.selectedIndex = 0;
        }
    }

    @Override // com.tencent.mm.ui.widget.InputPanelRelativeLayout, y45.v
    public void C2(boolean z16, int i16) {
        super.C2(z16, i16);
        int iC = nk.c(getContext());
        int bottom = (z16 || this.K == 0) ? i16 + iC : iC;
        int bottom2 = getBottom();
        int i17 = this.B;
        if ((1 <= bottom2 && bottom2 < i17) && (bottom = bottom - (i17 - getBottom())) <= 0) {
            bottom = 0;
        }
        m2.j(this.f146750g, "onInputPanelChange, show:" + z16 + ", height:" + i16 + ", navBarHeight:" + iC + ", insectBottom:" + bottom + ", lastBottom:0, bottom:" + getBottom() + ", realDisplayHeight:" + i17, null);
        int i18 = this.mode;
        if (i18 == 0 || i18 == 2) {
            this.K = bottom;
            if (this.L && z16) {
                this.L = false;
            }
        } else {
            this.f146762v.setTranslationY((i17 - bottom) - r1.getMeasuredHeight());
            View view = this.f146762v;
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(0);
            Collections.reverse(arrayList);
            ie0.a.d(view, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "animationWithTipPanel", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            view.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(view, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "animationWithTipPanel", "(F)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        setPadding(getPaddingLeft(), getPaddingTop(), getPaddingRight(), bottom);
    }

    public final void c() {
        a1 a1Var = this.textCallback;
        if (a1Var != null) {
            a1Var.onCancel();
        }
        b1 b1Var = this.tipCallback;
        if (b1Var != null) {
            ((ki3.o) b1Var).f290154a.f290173e.setShow(false);
        }
        this.f146755o.clearFocus();
        this.f146763w.clearFocus();
    }

    public final void d(float f16, float f17) {
        int i16 = (int) f17;
        this.f146756p.setPadding(i16, 0, i16, 0);
    }

    public final void e(CharSequence charSequence, int i16, int i17) {
        int i18 = this.mode;
        if (i18 != 0) {
            if (i18 == 1) {
                EditText editText = this.f146763w;
                editText.setText(charSequence);
                if (charSequence != null) {
                    editText.setSelection(charSequence.length());
                }
                editText.setTextColor(i16);
                editText.postInvalidate();
                return;
            }
            if (i18 != 2) {
                return;
            }
        }
        PhotoEditText photoEditText = this.f146755o;
        photoEditText.setText(charSequence);
        if (charSequence != null) {
            photoEditText.setSelection(charSequence.length());
        }
        boolean z16 = i17 != 0;
        this.hasBackground = z16;
        if (z16) {
            i16 = i17 | 419430400;
        }
        setSelectedIndex(z.R(N, i16));
        int i19 = this.selectedIndex;
        q qVar = this.f146760t;
        qVar.f280669b = i19;
        ((n) qVar.f280670c.get(i19)).getClass();
        m mVar = qVar.f280671d;
        if (mVar != null) {
            mVar.w(qVar.f280669b);
        }
        this.f146758r.setActivated(this.hasBackground);
        g();
    }

    public final void f(boolean z16) {
        View viewFindViewById = findViewById(R.id.d8e);
        int i16 = z16 ? 0 : 8;
        ArrayList arrayList = new ArrayList();
        ThreadLocal threadLocal = je0.c.f279565a;
        arrayList.add(Integer.valueOf(i16));
        Collections.reverse(arrayList);
        ie0.a.d(viewFindViewById, arrayList.toArray(), "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "showFontSelect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        viewFindViewById.setVisibility(((Integer) arrayList.get(0)).intValue());
        ie0.a.f(viewFindViewById, "com/tencent/mm/plugin/recordvideo/ui/editor/EditorInputView", "showFontSelect", "(Z)V", "android/view/View_EXEC_", "setVisibility", "(I)V");
    }

    public final void g() {
        boolean z16 = this.hasBackground;
        int[] iArr = N;
        if (z16) {
            int i16 = this.selectedIndex;
            this.A = iArr[i16] & (-419430401);
            this.f146766z = i16 == 0 ? iArr[1] : iArr[0];
        } else {
            this.f146766z = iArr[this.selectedIndex] & (-1);
            this.A = 0;
        }
        int i17 = this.f146766z;
        PhotoEditText photoEditText = this.f146755o;
        photoEditText.setTextColor(i17);
        photoEditText.setTextBackground(this.A);
        photoEditText.postInvalidate();
    }

    public final View getConfirm() {
        return this.confirm;
    }

    public final boolean getEnableClickOutsideConfirm() {
        return this.enableClickOutsideConfirm;
    }

    public final boolean getHasBackground() {
        return this.hasBackground;
    }

    public final int getMode() {
        return this.mode;
    }

    public final c1 getPanelActionCallback() {
        return this.panelActionCallback;
    }

    public final a1 getTextCallback() {
        return this.textCallback;
    }

    public final b1 getTipCallback() {
        return this.tipCallback;
    }

    @Override // android.view.ViewGroup, android.view.View
    public void onAttachedToWindow() {
        super.onAttachedToWindow();
        m2.j(this.f146750g, "onAttachToWindow", null);
        if (this.f197878f) {
            return;
        }
        this.f197876d.g();
        this.f197878f = true;
    }

    @Override // com.tencent.mm.ui.widget.InputPanelRelativeLayout, android.view.ViewGroup, android.view.View
    public void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        m2.j(this.f146750g, "onDetachToWindow", null);
        this.f197876d.c();
        ((LinkedList) this.f197877e).clear();
        this.f197878f = false;
    }

    public final void setConfirm(View view) {
        o.g(view, "<set-?>");
        this.confirm = view;
    }

    public final void setConfirmBtnBg(int i16) {
        this.confirm.setBackground(getContext().getResources().getDrawable(i16));
    }

    public final void setEnableClickOutsideConfirm(boolean z16) {
        this.enableClickOutsideConfirm = z16;
    }

    public final void setHasBackground(boolean z16) {
        this.hasBackground = z16;
    }

    public final void setMode(int i16) {
        this.mode = i16;
    }

    public void setOnVisibleChangeCallback(l lVar) {
        this.E = lVar;
    }

    public final void setPanelActionCallback(c1 c1Var) {
        this.panelActionCallback = c1Var;
    }

    /* JADX WARN: Removed duplicated region for block: B:42:0x00ab  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
        To view partially-correct code enable 'Show inconsistent code' option in preferences
    */
    public void setShow(boolean r25) {
        /*
            Method dump skipped, instructions count: 486
            To view this dump change 'Code comments level' option to 'DEBUG'
        */
        throw new UnsupportedOperationException("Method not decompiled: com.tencent.mm.plugin.recordvideo.ui.editor.EditorInputView.setShow(boolean):void");
    }

    public final void setTextCallback(a1 a1Var) {
        this.textCallback = a1Var;
    }

    public final void setTipCallback(b1 b1Var) {
        this.tipCallback = b1Var;
    }

    public final void setTypeFace(String str) {
        this.f146759s.setSelectFont(str);
        if (TextUtils.isEmpty(str)) {
            return;
        }
        o.d(str);
        this.C = str;
        boolean zK = w6.k(str);
        PhotoEditText photoEditText = this.f146755o;
        if (zK) {
            photoEditText.setTypeface(Typeface.createFromFile(this.C));
        } else {
            photoEditText.setTypeface(Typeface.DEFAULT);
        }
    }

    /* JADX WARN: 'this' call moved to the top of the method (can break code semantics) */
    public EditorInputView(Context context, AttributeSet attributeSet) {
        this(context, attributeSet, 0);
        o.g(context, "context");
    }
}
