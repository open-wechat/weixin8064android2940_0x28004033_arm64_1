package com.tencent.mm.plugin.emoji.ui;

import android.content.Context;
import android.content.Intent;
import android.graphics.Bitmap;
import android.graphics.Rect;
import android.graphics.drawable.ColorDrawable;
import android.os.Bundle;
import android.util.Size;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.LinearLayout;
import androidx.transition.ChangeBounds;
import com.tencent.mm.R;
import com.tencent.mm.autogen.mmdata.rpt.EmojiEditImageReportStruct;
import com.tencent.mm.autogen.mmdata.rpt.EmoticonCustomCreateResultStruct;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorClipView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorEditableText;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorPreviewLayout;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextColorView;
import com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextDecorationsContainer;
import com.tencent.mm.ui.MMActivity;
import com.tencent.mm.ui.MMFragment;
import com.tencent.mm.ui.widget.imageview.WeImageView;
import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import java.util.UUID;
import kotlin.Metadata;

@tw4.a(3)
@Metadata(d1 = {"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u0017\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\u00a2\u0006\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2 = {"Lcom/tencent/mm/plugin/emoji/ui/EmojiEditorActivity;", "Lcom/tencent/mm/ui/MMActivity;", "Lcom/tencent/mm/ui/tools/w3;", "<init>", "()V", "plugin-emoji_release"}, k = 1, mv = {1, 9, 0})
@p55.d(0)
/* loaded from: classes10.dex */
public class EmojiEditorActivity extends MMActivity implements com.tencent.mm.ui.tools.w3 {
    public static final /* synthetic */ int C = 0;
    public final EmojiEditImageReportStruct A;
    public com.tencent.mm.ui.widget.dialog.r3 B;

    /* renamed from: e, reason: collision with root package name */
    public boolean f92375e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f92376f;

    /* renamed from: i, reason: collision with root package name */
    public com.tencent.mm.ui.tools.z3 f92379i;

    /* renamed from: m, reason: collision with root package name */
    public ViewGroup f92380m;

    /* renamed from: n, reason: collision with root package name */
    public ViewGroup f92381n;

    /* renamed from: o, reason: collision with root package name */
    public ViewGroup f92382o;

    /* renamed from: p, reason: collision with root package name */
    public ViewGroup f92383p;

    /* renamed from: q, reason: collision with root package name */
    public EmojiEditorTextDecorationsContainer f92384q;

    /* renamed from: s, reason: collision with root package name */
    public ViewGroup f92386s;

    /* renamed from: t, reason: collision with root package name */
    public EmojiEditorClipView f92387t;

    /* renamed from: u, reason: collision with root package name */
    public EmojiEditorPreviewLayout f92388u;

    /* renamed from: v, reason: collision with root package name */
    public vt1.d f92389v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f92390w;

    /* renamed from: x, reason: collision with root package name */
    public final String f92391x;

    /* renamed from: y, reason: collision with root package name */
    public long f92392y;

    /* renamed from: z, reason: collision with root package name */
    public int f92393z;

    /* renamed from: g, reason: collision with root package name */
    public final kotlinx.coroutines.x0 f92377g = kotlinx.coroutines.y0.b();

    /* renamed from: h, reason: collision with root package name */
    public rt1.a f92378h = rt1.a.f349408d;

    /* renamed from: r, reason: collision with root package name */
    public final ut1.c0 f92385r = new ut1.c0();

    public EmojiEditorActivity() {
        String string = UUID.randomUUID().toString();
        kotlin.jvm.internal.o.f(string, "toString(...)");
        this.f92391x = string;
        this.f92392y = 1L;
        EmojiEditImageReportStruct emojiEditImageReportStruct = new EmojiEditImageReportStruct();
        emojiEditImageReportStruct.f53218d = 20L;
        emojiEditImageReportStruct.f53219e = 0L;
        emojiEditImageReportStruct.f53231q = 0L;
        this.A = emojiEditImageReportStruct;
    }

    public void K6(Intent intent) {
        kotlin.jvm.internal.o.g(intent, "intent");
    }

    public long L6() {
        if (this.f92376f) {
            return 4L;
        }
        return this.f92375e ? 3L : 1L;
    }

    public long M6() {
        return getIntent().hasExtra("finder_object_bytes") ? 2L : 1L;
    }

    public final void N6(Rect clipBounds) {
        kotlin.jvm.internal.o.g(clipBounds, "clipBounds");
        try {
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "generateEmoji: " + clipBounds, null);
            if (clipBounds.isEmpty()) {
                tw4.e1.i(this, R.string.bw5, R.string.bw6);
                return;
            }
            this.A.f53231q = 1L;
            File file = P6().f386022f;
            if (file == null) {
                return;
            }
            this.B = tw4.e1.P(this, getString(R.string.f46545yv), getString(R.string.f47049bw4), true, true, x0.f93024d);
            l65.c cVar = l65.h.f296176h;
            l65.h.f296177i.evictAll();
            Size size = (Size) ((kotlinx.coroutines.flow.g3) P6().f386020d).getValue();
            kotlin.jvm.internal.f0 f0Var = new kotlin.jvm.internal.f0();
            f0Var.f292775d = size.getWidth();
            kotlin.jvm.internal.f0 f0Var2 = new kotlin.jvm.internal.f0();
            f0Var2.f292775d = size.getHeight();
            if (clipBounds.width() > 300 || clipBounds.height() > 300) {
                if (clipBounds.width() > clipBounds.height()) {
                    int iB = fi5.d.b(size.getWidth() / (clipBounds.width() / 300));
                    f0Var.f292775d = iB;
                    f0Var2.f292775d = fi5.d.b(iB / (size.getWidth() / size.getHeight()));
                    l65.p.b(clipBounds, 300.0f / clipBounds.width());
                } else {
                    int iB2 = fi5.d.b(size.getHeight() / (clipBounds.height() / 300));
                    f0Var2.f292775d = iB2;
                    f0Var.f292775d = fi5.d.b(iB2 * (size.getWidth() / size.getHeight()));
                    l65.p.b(clipBounds, 300.0f / clipBounds.height());
                }
            }
            com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "generate text bitmap with bounds: " + clipBounds, null);
            EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f92384q;
            if (emojiEditorTextDecorationsContainer == null) {
                kotlin.jvm.internal.o.o("textDecorationsContainer");
                throw null;
            }
            Bitmap bitmapA = emojiEditorTextDecorationsContainer.a(clipBounds.width(), clipBounds.height());
            EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer2 = this.f92384q;
            if (emojiEditorTextDecorationsContainer2 == null) {
                kotlin.jvm.internal.o.o("textDecorationsContainer");
                throw null;
            }
            kotlinx.coroutines.l.d(this.f92377g, kotlinx.coroutines.p1.f293216c, null, new b1(this, file, clipBounds, f0Var, f0Var2, bitmapA, emojiEditorTextDecorationsContainer2.getTexts(), null), 2, null);
        } catch (Throwable th6) {
            com.tencent.mm.sdk.platformtools.m2.e("MicroMsg.EmojiEditorActivity", "something wrong while render " + th6, null);
            setResult(0);
            finish();
            this.f92392y = 1L;
        }
    }

    public final EmojiEditorPreviewLayout O6() {
        EmojiEditorPreviewLayout emojiEditorPreviewLayout = this.f92388u;
        if (emojiEditorPreviewLayout != null) {
            return emojiEditorPreviewLayout;
        }
        kotlin.jvm.internal.o.o("previewLayout");
        throw null;
    }

    public final vt1.d P6() {
        vt1.d dVar = this.f92389v;
        if (dVar != null) {
            return dVar;
        }
        kotlin.jvm.internal.o.o("renderViewController");
        throw null;
    }

    public void Q6() {
        this.f92389v = this.f92375e ? new vt1.s(this, O6()) : this.f92376f ? new vt1.b(this, O6()) : new vt1.c(this, O6());
    }

    public final void R6() {
        O6().setFitBounds(null);
        W6(rt1.a.f349410f);
        EmojiEditorClipView emojiEditorClipView = this.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorClipView", "restore states", null);
        emojiEditorClipView.f92079i.set(emojiEditorClipView.f92081n);
        emojiEditorClipView.f92078h.set(emojiEditorClipView.f92080m);
    }

    public void S6() {
        if (this.f92390w) {
            W6(rt1.a.f349410f);
        } else {
            setResult(0);
            finish();
        }
    }

    public final void T6() {
        super.onBackPressed();
    }

    public int U6() {
        return getIntent().hasExtra("finder_object_bytes") ? 1000055 : 1;
    }

    public void V6() {
        findViewById(R.id.l3w).setOnClickListener(new h1(this));
        findViewById(R.id.pys).setOnClickListener(new i1(this));
        findViewById(R.id.g6_).setOnClickListener(new j1(this));
        findViewById(R.id.ojo).setOnClickListener(new k1(this));
        findViewById(R.id.ojn).setOnClickListener(new l1(this));
        findViewById(R.id.ojm).setOnClickListener(new m1(this));
        findViewById(R.id.byi).setOnClickListener(new n1(this));
        findViewById(R.id.bye).setOnClickListener(new o1(this));
        WeImageView weImageView = (WeImageView) findViewById(R.id.byl);
        weImageView.setOnClickListener(new q1(this, weImageView));
        findViewById(R.id.byk).setOnClickListener(new p1(this, weImageView));
        findViewById(R.id.byg).setOnClickListener(new f1(this));
        findViewById(R.id.f39454ly).setOnClickListener(new g1(this));
    }

    public final void W6(rt1.a aVar) {
        rt1.a aVar2 = this.f92378h;
        rt1.a aVar3 = rt1.a.f349411g;
        if (aVar2 == aVar3 || aVar == aVar3) {
            ViewGroup viewGroup = this.f92380m;
            if (viewGroup == null) {
                kotlin.jvm.internal.o.o("rootView");
                throw null;
            }
            ChangeBounds changeBounds = new ChangeBounds();
            changeBounds.f8065f = 300L;
            n5.g1.a(viewGroup, changeBounds);
        }
        this.f92378h = aVar;
        ViewGroup viewGroup2 = this.f92381n;
        if (viewGroup2 == null) {
            kotlin.jvm.internal.o.o("trimControllerLayout");
            throw null;
        }
        viewGroup2.setVisibility(aVar == rt1.a.f349409e ? 0 : 8);
        ViewGroup viewGroup3 = this.f92382o;
        if (viewGroup3 == null) {
            kotlin.jvm.internal.o.o("previewControllerLayout");
            throw null;
        }
        viewGroup3.setVisibility(aVar == rt1.a.f349410f ? 0 : 8);
        ViewGroup viewGroup4 = this.f92383p;
        if (viewGroup4 == null) {
            kotlin.jvm.internal.o.o("textInputLayout");
            throw null;
        }
        viewGroup4.setVisibility(aVar == rt1.a.f349412h ? 0 : 8);
        ViewGroup viewGroup5 = this.f92386s;
        if (viewGroup5 != null) {
            viewGroup5.setVisibility(aVar != aVar3 ? 4 : 0);
        } else {
            kotlin.jvm.internal.o.o("clipControllerLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void finish() {
        getIntent().putExtra("MMActivity.OverrideExitAnimation", R.anim.f34736ed);
        getIntent().putExtra(MMFragment.FLAG_OVERRIDE_ENTER_ANIMATION, R.anim.f34573p);
        super.finish();
    }

    @Override // com.tencent.mm.ui.MMActivity
    public int getLayoutId() {
        return R.layout.a3c;
    }

    @Override // com.tencent.mm.ui.tools.w3
    public void n2(int i16, boolean z16) {
        com.tencent.mm.sdk.platformtools.m2.j("MicroMsg.EmojiEditorActivity", "onKeyboardHeightChanged, height: " + i16 + ", isResized: " + z16, null);
        ViewGroup viewGroup = this.f92383p;
        if (viewGroup != null) {
            viewGroup.setPadding(0, 0, 0, i16);
        } else {
            kotlin.jvm.internal.o.o("textInputLayout");
            throw null;
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onActivityResult(int i16, int i17, Intent intent) {
        super.onActivityResult(i16, i17, intent);
        if (i16 == 1 && i17 == -1) {
            setResult(-1, intent);
            finish();
        }
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.activity.ComponentActivity, android.app.Activity
    public void onBackPressed() {
        ut1.c0 c0Var;
        di5.l lVar;
        this.f92392y = 2L;
        int iOrdinal = this.f92378h.ordinal();
        if (iOrdinal != 0) {
            if (iOrdinal == 1) {
                S6();
                return;
            }
            if (iOrdinal != 2) {
                if (iOrdinal == 3) {
                    R6();
                    return;
                } else {
                    if (iOrdinal == 4 && (lVar = (c0Var = this.f92385r).f375579h) != null) {
                        lVar.invoke(c0Var.f375578g);
                        return;
                    }
                    return;
                }
            }
        }
        super.onBackPressed();
        this.f92392y = P6().f386022f != null ? 3L : 2L;
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, androidx.activity.ComponentActivity, androidx.core.app.ComponentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onCreate(Bundle bundle) {
        Button button;
        super.onCreate(bundle);
        setResult(0);
        this.f92375e = getIntent().getBooleanExtra("is_video", false);
        this.f92376f = getIntent().getBooleanExtra("is_gif", false);
        this.f92393z = getIntent().getIntExtra("query_source_type", 0);
        setMMTitle("");
        setBackBtn(new a2(this), R.raw.icons_outlined_close);
        new g4.b3(getWindow(), getWindow().getDecorView()).f235877a.a(1);
        setBackBtnVisible(false);
        androidx.appcompat.app.b supportActionBar = getSupportActionBar();
        if (supportActionBar != null) {
            supportActionBar.o();
        }
        hideActionbarLine();
        getWindow().setBackgroundDrawable(new ColorDrawable(-16777216));
        setActionbarColor(-16777216);
        getWindow().setStatusBarColor(-16777216);
        getWindow().setNavigationBarColor(-16777216);
        View viewFindViewById = findViewById(R.id.d8v);
        kotlin.jvm.internal.o.f(viewFindViewById, "findViewById(...)");
        this.f92380m = (ViewGroup) viewFindViewById;
        View viewFindViewById2 = findViewById(R.id.l3y);
        kotlin.jvm.internal.o.f(viewFindViewById2, "findViewById(...)");
        this.f92382o = (ViewGroup) viewFindViewById2;
        View viewFindViewById3 = findViewById(R.id.ojq);
        kotlin.jvm.internal.o.f(viewFindViewById3, "findViewById(...)");
        this.f92381n = (ViewGroup) viewFindViewById3;
        View viewFindViewById4 = findViewById(R.id.o4g);
        kotlin.jvm.internal.o.f(viewFindViewById4, "findViewById(...)");
        this.f92383p = (ViewGroup) viewFindViewById4;
        View viewFindViewById5 = findViewById(R.id.o49);
        kotlin.jvm.internal.o.f(viewFindViewById5, "findViewById(...)");
        this.f92384q = (EmojiEditorTextDecorationsContainer) viewFindViewById5;
        ut1.c0 c0Var = this.f92385r;
        ViewGroup viewGroup = this.f92383p;
        if (viewGroup == null) {
            kotlin.jvm.internal.o.o("textInputLayout");
            throw null;
        }
        c0Var.getClass();
        View viewFindViewById6 = viewGroup.findViewById(R.id.o4f);
        kotlin.jvm.internal.o.f(viewFindViewById6, "findViewById(...)");
        c0Var.f375572a = (EmojiEditorEditableText) viewFindViewById6;
        View viewFindViewById7 = viewGroup.findViewById(R.id.f43467o53);
        kotlin.jvm.internal.o.f(viewFindViewById7, "findViewById(...)");
        c0Var.f375574c = (ImageView) viewFindViewById7;
        View viewFindViewById8 = viewGroup.findViewById(R.id.f40481c64);
        kotlin.jvm.internal.o.f(viewFindViewById8, "findViewById(...)");
        c0Var.f375573b = (LinearLayout) viewFindViewById8;
        ImageView imageView = c0Var.f375574c;
        if (imageView == null) {
            kotlin.jvm.internal.o.o("switcherButton");
            throw null;
        }
        imageView.setOnClickListener(new ut1.y(c0Var));
        ut1.x xVar = c0Var.f375577f;
        EmojiEditorEditableText emojiEditorEditableText = c0Var.f375572a;
        if (emojiEditorEditableText == null) {
            kotlin.jvm.internal.o.o("editableText");
            throw null;
        }
        xVar.a(emojiEditorEditableText, c0Var.f375575d);
        viewGroup.findViewById(R.id.f39453lx).setOnClickListener(new ut1.z(c0Var));
        viewGroup.findViewById(R.id.f39452lw).setOnClickListener(new ut1.a0(c0Var));
        int[] iArr = ut1.c0.f375571i;
        int i16 = 0;
        int i17 = 0;
        while (i16 < 7) {
            int i18 = iArr[i16];
            int i19 = i17 + 1;
            if (i17 > 0) {
                LinearLayout linearLayout = c0Var.f375573b;
                if (linearLayout == null) {
                    kotlin.jvm.internal.o.o("colorSelector");
                    throw null;
                }
                LinearLayout linearLayout2 = c0Var.f375573b;
                if (linearLayout2 == null) {
                    kotlin.jvm.internal.o.o("colorSelector");
                    throw null;
                }
                linearLayout.addView(new View(linearLayout2.getContext()), new LinearLayout.LayoutParams(0, -2, 1.0f));
            }
            LinearLayout linearLayout3 = c0Var.f375573b;
            if (linearLayout3 == null) {
                kotlin.jvm.internal.o.o("colorSelector");
                throw null;
            }
            Context context = linearLayout3.getContext();
            kotlin.jvm.internal.o.f(context, "getContext(...)");
            EmojiEditorTextColorView emojiEditorTextColorView = new EmojiEditorTextColorView(context, null, 0, 6, null);
            emojiEditorTextColorView.setOnClickListener(new ut1.b0(c0Var, i18));
            emojiEditorTextColorView.setColor(i18);
            LinearLayout.LayoutParams layoutParams = new LinearLayout.LayoutParams(-2, -2);
            layoutParams.gravity = 16;
            emojiEditorTextColorView.setLayoutParams(layoutParams);
            LinearLayout linearLayout4 = c0Var.f375573b;
            if (linearLayout4 == null) {
                kotlin.jvm.internal.o.o("colorSelector");
                throw null;
            }
            linearLayout4.addView(emojiEditorTextColorView);
            i16++;
            i17 = i19;
        }
        c0Var.b();
        com.tencent.mm.ui.tools.z3 z3Var = new com.tencent.mm.ui.tools.z3(this);
        this.f92379i = z3Var;
        z3Var.f197543b = this;
        View viewFindViewById9 = findViewById(R.id.byf);
        kotlin.jvm.internal.o.f(viewFindViewById9, "findViewById(...)");
        this.f92386s = (ViewGroup) viewFindViewById9;
        View viewFindViewById10 = findViewById(R.id.byn);
        kotlin.jvm.internal.o.f(viewFindViewById10, "findViewById(...)");
        EmojiEditorClipView emojiEditorClipView = (EmojiEditorClipView) viewFindViewById10;
        this.f92387t = emojiEditorClipView;
        emojiEditorClipView.setOnSurfaceBoundsChanged(new u1(this));
        View viewFindViewById11 = findViewById(R.id.l48);
        kotlin.jvm.internal.o.f(viewFindViewById11, "findViewById(...)");
        this.f92388u = (EmojiEditorPreviewLayout) viewFindViewById11;
        View viewFindViewById12 = findViewById(R.id.l3t);
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        emojiEditorTextDecorationsContainer.setGetRenderingBounds(new v1(this));
        emojiEditorTextDecorationsContainer.setOnUpdateText(new w1(this));
        emojiEditorTextDecorationsContainer.setOnTextDragStart(new x1(this, viewFindViewById12));
        emojiEditorTextDecorationsContainer.setOnTextDragEnd(new y1(this, viewFindViewById12));
        this.f92385r.f375579h = new z1(this);
        V6();
        if (!this.f92375e) {
            View viewFindViewById13 = findViewById(R.id.ojo);
            ArrayList arrayList = new ArrayList();
            ThreadLocal threadLocal = je0.c.f279565a;
            arrayList.add(8);
            Collections.reverse(arrayList);
            ie0.a.d(viewFindViewById13, arrayList.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById13.setVisibility(((Integer) arrayList.get(0)).intValue());
            ie0.a.f(viewFindViewById13, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f92376f) {
            View viewFindViewById14 = findViewById(R.id.byi);
            ArrayList arrayList2 = new ArrayList();
            ThreadLocal threadLocal2 = je0.c.f279565a;
            arrayList2.add(8);
            Collections.reverse(arrayList2);
            ie0.a.d(viewFindViewById14, arrayList2.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById14.setVisibility(((Integer) arrayList2.get(0)).intValue());
            ie0.a.f(viewFindViewById14, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            View viewFindViewById15 = findViewById(R.id.f39454ly);
            ArrayList arrayList3 = new ArrayList();
            arrayList3.add(8);
            Collections.reverse(arrayList3);
            ie0.a.d(viewFindViewById15, arrayList3.toArray(), "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
            viewFindViewById15.setVisibility(((Integer) arrayList3.get(0)).intValue());
            ie0.a.f(viewFindViewById15, "com/tencent/mm/plugin/emoji/ui/EmojiEditorActivity", "setupViews", "()V", "android/view/View_EXEC_", "setVisibility", "(I)V");
        }
        if (this.f92393z == 46 && (button = (Button) findViewById(R.id.g6_)) != null) {
            button.setText(getString(R.string.f46473ww));
        }
        Q6();
        kotlinx.coroutines.l.d(this.f92377g, null, null, new t1(this, null), 3, null);
    }

    @Override // com.tencent.mm.ui.MMActivity, com.tencent.mm.ui.MMFragmentActivity, com.tencent.mm.ui.component.UIComponentActivity, androidx.appcompat.app.AppCompatActivity, androidx.fragment.app.FragmentActivity, com.tencent.mm.hellhoundlib.activities.HellActivity, android.app.Activity
    public void onDestroy() {
        super.onDestroy();
        long j16 = P6().f386019c;
        EmojiEditImageReportStruct emojiEditImageReportStruct = this.A;
        emojiEditImageReportStruct.f53221g = j16;
        emojiEditImageReportStruct.f53222h = ((Size) ((kotlinx.coroutines.flow.g3) P6().f386020d).getValue()).getWidth();
        emojiEditImageReportStruct.f53223i = ((Size) ((kotlinx.coroutines.flow.g3) P6().f386020d).getValue()).getHeight();
        if (this.f92384q == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        emojiEditImageReportStruct.f53225k = r1.getTextViews().size();
        emojiEditImageReportStruct.f53220f = this.f92375e ? 2L : this.f92376f ? 3L : 1L;
        int iIntValue = ((Number) P6().f386021e.getUpper()).intValue();
        kotlin.jvm.internal.o.f(P6().f386021e.getLower(), "getLower(...)");
        emojiEditImageReportStruct.f53230p = iIntValue - ((Number) r5).intValue();
        EmojiEditorClipView emojiEditorClipView = this.f92387t;
        if (emojiEditorClipView == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        Rect rectA = emojiEditorClipView.a();
        emojiEditImageReportStruct.f53227m = rectA.width();
        emojiEditImageReportStruct.f53228n = rectA.height();
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer = this.f92384q;
        if (emojiEditorTextDecorationsContainer == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        ji5.k kVarL = ji5.p.l(0, emojiEditorTextDecorationsContainer.getChildCount());
        EmojiEditorTextDecorationsContainer emojiEditorTextDecorationsContainer2 = this.f92384q;
        if (emojiEditorTextDecorationsContainer2 == null) {
            kotlin.jvm.internal.o.o("textDecorationsContainer");
            throw null;
        }
        ArrayList arrayList = new ArrayList(ph5.d0.q(kVarL, 10));
        ph5.x0 it = kVarL.iterator();
        while (((ji5.j) it).f280347f) {
            arrayList.add(emojiEditorTextDecorationsContainer2.getChildAt(it.b()));
        }
        List listG = ph5.j0.G(arrayList, EmojiEditorEditableText.class);
        ArrayList arrayList2 = new ArrayList(ph5.d0.q(listG, 10));
        Iterator it5 = ((ArrayList) listG).iterator();
        while (it5.hasNext()) {
            Object tag = ((EmojiEditorEditableText) it5.next()).getTag();
            kotlin.jvm.internal.o.e(tag, "null cannot be cast to non-null type com.tencent.mm.plugin.emoji.editor.widgets.EmojiEditorTextInputViewController.TextDecoration");
            arrayList2.add((ut1.t) tag);
        }
        emojiEditImageReportStruct.f53234t = emojiEditImageReportStruct.b("TextWidgetContentList", ph5.n0.e0(arrayList2, "#", null, null, 0, null, c1.f92519d, 30, null), true);
        emojiEditImageReportStruct.f53238x = emojiEditImageReportStruct.b("TextWidgetContentColourList", ph5.n0.e0(arrayList2, "#", null, null, 0, null, d1.f92525d, 30, null), true);
        EmojiEditorClipView emojiEditorClipView2 = this.f92387t;
        if (emojiEditorClipView2 == null) {
            kotlin.jvm.internal.o.o("clipView");
            throw null;
        }
        emojiEditImageReportStruct.f53239y = emojiEditImageReportStruct.b("IsCroppedUsingPredefinedRatio", emojiEditorClipView2.f92075e ? "1.0" : "", true);
        String str = this.f92391x;
        emojiEditImageReportStruct.f53240z = emojiEditImageReportStruct.b("EditStickerSessionID", str, true);
        emojiEditImageReportStruct.A = emojiEditImageReportStruct.b("TextWidgetContentStyleList", ph5.n0.e0(arrayList2, "#", null, null, 0, null, e1.f92531d, 30, null), true);
        emojiEditImageReportStruct.f53218d = this.f92393z == 46 ? 21L : 20L;
        emojiEditImageReportStruct.k();
        EmoticonCustomCreateResultStruct emoticonCustomCreateResultStruct = new EmoticonCustomCreateResultStruct();
        emoticonCustomCreateResultStruct.f53274d = emoticonCustomCreateResultStruct.b("EditStickerSessionID", str, true);
        emoticonCustomCreateResultStruct.f53275e = this.f92392y;
        emoticonCustomCreateResultStruct.f53276f = M6();
        emoticonCustomCreateResultStruct.f53277g = L6();
        emoticonCustomCreateResultStruct.f53278h = this.f92393z != 46 ? 20L : 21L;
        emoticonCustomCreateResultStruct.k();
        P6().b();
        kotlinx.coroutines.y0.e(this.f92377g, null, 1, null);
        com.tencent.mm.ui.tools.z3 z3Var = this.f92379i;
        if (z3Var == null) {
            kotlin.jvm.internal.o.o("keyboardHeightProvider");
            throw null;
        }
        z3Var.d();
        l65.c cVar = l65.h.f296176h;
        l65.h.f296177i.evictAll();
    }
}
